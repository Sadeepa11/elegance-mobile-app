package com.nexora.elegance.ui.profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.nexora.elegance.data.SessionManager;
import com.nexora.elegance.databinding.FragmentProfileBinding;
import com.nexora.elegance.ui.auth.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.bumptech.glide.Glide;
import com.nexora.elegance.R;
import android.net.Uri;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import android.widget.Toast;

/**
 * ProfileFragment displays high-level user information and provides access
 * to logout and profile settings.
 */
public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    private final ActivityResultLauncher<String> pickImageLauncher = registerForActivityResult(
        new ActivityResultContracts.GetContent(),
        uri -> {
            if (uri != null) {
                uploadImageAsBase64(uri);
            } else {
                if (isAdded()) {
                    Toast.makeText(getContext(), "No image selected", Toast.LENGTH_SHORT).show();
                }
            }
        }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Load user session details
        SessionManager sessionManager = new SessionManager(requireContext());
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        
        if (user != null) {
            binding.userEmail.setText(user.getEmail());
            
            // Fetch real-time updates from Firestore
            FirebaseFirestore.getInstance().collection("users").document(user.getUid())
                .addSnapshotListener((snapshot, e) -> {
                    if (e != null || snapshot == null || !snapshot.exists()) return;
                    
                    String name = snapshot.getString("name");
                    String imageUrl = snapshot.getString("profileImageUrl");
                    
                    if (name != null) binding.userName.setText(name);
                    if (imageUrl != null && !imageUrl.isEmpty() && isAdded()) {
                        Glide.with(this)
                            .load(imageUrl)
                            .placeholder(R.drawable.profile_user)
                            .into(binding.profileFragmentImage);
                    }
                });
        }

        // Open Analytics & Graphical Reports (Criteria 2.7)
        binding.btnAnalyticsReport.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), com.nexora.elegance.ui.analytics.AnalyticsActivity.class);
            startActivity(intent);
        });

        // View App-Private Internal Storage (Criteria 4.3 & 2.3)
        binding.btnViewActivityLog.setOnClickListener(v -> {
            if (getContext() == null) return;
            try {
                // Write a log entry if not present
                java.io.FileOutputStream fos = requireContext().openFileOutput("user_activity_log.txt", Context.MODE_APPEND);
                String entry = "[" + new java.util.Date() + "] User session verified in Internal Storage.\n";
                fos.write(entry.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                fos.close();

                // Read internal storage file
                java.io.FileInputStream fis = requireContext().openFileInput("user_activity_log.txt");
                java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(fis, java.nio.charset.StandardCharsets.UTF_8));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append("\n");
                }
                fis.close();

                new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                        .setTitle("App-Private Internal Storage")
                        .setMessage("Path: /data/data/com.nexora.elegance/files/user_activity_log.txt\n\n" + sb.toString())
                        .setPositiveButton("Close", null)
                        .show();
            } catch (Exception e) {
                Toast.makeText(getContext(), "Internal storage read error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // Handle Logout with Confirmation Dialog (Criteria 2.3: AlertDialog)
        binding.logoutButton.setOnClickListener(v -> {
            if (getContext() == null) return;
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Logout Confirmation")
                    .setMessage("Are you sure you want to log out of your Elegance account?")
                    .setPositiveButton("Logout", (dialog, which) -> {
                        sessionManager.logout();
                        Intent intent = new Intent(getActivity(), LoginActivity.class);
                        startActivity(intent);
                        if (getActivity() != null) {
                            getActivity().finish();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
 
        // Handle Profile Image Click
        binding.profileFragmentImage.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Opening Image Picker...", Toast.LENGTH_SHORT).show();
            pickImageLauncher.launch("image/*");
        });
    }
 
    private void uploadImageAsBase64(Uri uri) {
        try {
            InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            
            // Resize if too large (Firestore has a limit on document size)
            Bitmap resizedBitmap = getResizedBitmap(bitmap, 500);
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);
            byte[] byteArray = outputStream.toByteArray();
            String base64Image = "data:image/jpeg;base64," + Base64.encodeToString(byteArray, Base64.DEFAULT);
            
            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            if (user != null) {
                FirebaseFirestore.getInstance().collection("users").document(user.getUid())
                    .update("profileImageUrl", base64Image)
                    .addOnSuccessListener(aVoid -> {
                        if (isAdded()) {
                            Toast.makeText(getContext(), "Profile updated!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        if (isAdded()) {
                            Toast.makeText(getContext(), "Update failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Failed to process image", Toast.LENGTH_SHORT).show();
        }
    }
 
    private Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();
 
        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
