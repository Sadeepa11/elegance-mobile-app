package com.nexora.elegance.ui.support;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.nexora.elegance.databinding.FragmentSupportBinding;

/**
 * SupportFragment demonstrates:
 * 1. Criteria 7.1: Android Telecom Framework (Direct phone calls, SMS & Email)
 * 2. Criteria 7.2: Sensor Framework (Proximity Sensor, Accelerometer Shake Detection & Light Sensor)
 * 3. Criteria 8.1: Wireless & Connectivity status (Wi-Fi and Bluetooth detection)
 */
public class SupportFragment extends Fragment implements SensorEventListener {

    private FragmentSupportBinding binding;
    private SensorManager sensorManager;
    private Sensor proximitySensor;
    private Sensor accelerometer;
    private Sensor lightSensor;

    // Shake detection threshold
    private static final float SHAKE_THRESHOLD = 14.5f;
    private long lastShakeTime = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = FragmentSupportBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initSensors();
        setupTelecomActions();
        checkWirelessDiagnostics();
    }

    private void initSensors() {
        if (getContext() == null) return;
        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null) {
            proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        }
    }

    /**
     * Criteria 7.1: Telecom Framework (Call, SMS, Email)
     */
    private void setupTelecomActions() {
        final String supportPhone = "+94112233445";
        final String supportEmail = "support@elegance.com";

        // 1. Phone Call Action
        binding.callButton.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + supportPhone));
            startActivity(callIntent);
        });

        // 2. SMS Action
        binding.btnSendSms.setOnClickListener(v -> {
            Intent smsIntent = new Intent(Intent.ACTION_SENDTO);
            smsIntent.setData(Uri.parse("smsto:" + supportPhone));
            smsIntent.putExtra("sms_body", "Hello Elegance Support, I have an inquiry regarding my order.");
            try {
                startActivity(smsIntent);
            } catch (Exception e) {
                Toast.makeText(getContext(), "No SMS app found", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Email Action
        binding.btnSendEmail.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:" + supportEmail));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Customer Inquiry - Elegance App");
            emailIntent.putExtra(Intent.EXTRA_TEXT, "Hello Elegance Team,\n\nI need assistance with: ");
            try {
                startActivity(Intent.createChooser(emailIntent, "Send Email Support"));
            } catch (Exception e) {
                Toast.makeText(getContext(), "No email client installed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Criteria 8.1: Wireless (Wi-Fi & Bluetooth) Diagnostics
     */
    private void checkWirelessDiagnostics() {
        if (getContext() == null) return;

        // Wi-Fi check
        ConnectivityManager cm = (ConnectivityManager) requireContext().getSystemService(Context.CONNECTIVITY_SERVICE);
        boolean isWifi = false;
        if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            isWifi = (activeNetwork != null && activeNetwork.isConnected() && activeNetwork.getType() == ConnectivityManager.TYPE_WIFI);
        }
        binding.tvWifiStatus.setText("Wi-Fi Status: " + (isWifi ? "Connected (High-Speed Wireless)" : "Mobile Data / Offline"));

        // Bluetooth check
        try {
            BluetoothAdapter btAdapter = BluetoothAdapter.getDefaultAdapter();
            if (btAdapter != null) {
                String btStatus = btAdapter.isEnabled() ? "Enabled & Ready" : "Supported (Currently Disabled)";
                binding.tvBluetoothStatus.setText("Bluetooth: " + btStatus);
            } else {
                binding.tvBluetoothStatus.setText("Bluetooth: Not available on this hardware");
            }
        } catch (Exception e) {
            binding.tvBluetoothStatus.setText("Bluetooth: Permission restricted or simulated");
        }
    }

    /**
     * Criteria 7.2: Sensor Framework Event Handling
     */
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event == null || binding == null) return;

        // A. Proximity Sensor
        if (event.sensor.getType() == Sensor.TYPE_PROXIMITY) {
            float distance = event.values[0];
            if (proximitySensor != null && distance < proximitySensor.getMaximumRange()) {
                binding.sensorStatus.setText("Proximity: Object Near - VIBRATING");
                vibrate(300);
            } else {
                binding.sensorStatus.setText("Proximity: Object Far (Normal state)");
            }
        }

        // B. Accelerometer Shake Detection
        else if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            // Acceleration vector magnitude minus gravity (~9.8)
            float gForce = (float) Math.sqrt(x * x + y * y + z * z) - 9.8f;
            long now = System.currentTimeMillis();

            if (gForce > SHAKE_THRESHOLD && (now - lastShakeTime > 2000)) {
                lastShakeTime = now;
                vibrate(400);
                binding.accelerometerStatus.setText("Accelerometer: Shake Detected! Triggered.");
                if (getContext() != null) {
                    new AlertDialog.Builder(requireContext())
                            .setTitle("Shake Detected!")
                            .setMessage("Quick Shake Gesture detected. Would you like to connect directly with Elegance Live Support?")
                            .setPositiveButton("Connect", (d, w) -> {
                                Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:+94112233445"));
                                startActivity(callIntent);
                            })
                            .setNegativeButton("Dismiss", null)
                            .show();
                }
            }
        }

        // C. Light Sensor
        else if (event.sensor.getType() == Sensor.TYPE_LIGHT) {
            float lux = event.values[0];
            String condition = (lux < 10) ? "Dim Light (Dark Mode Recommended)" : (lux > 1000) ? "Bright Sunlight" : "Normal Room Light";
            binding.lightSensorStatus.setText("Light Sensor: " + (int)lux + " Lux - " + condition);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    private void vibrate(long ms) {
        if (getContext() == null) return;
        Vibrator vibrator = (Vibrator) requireActivity().getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE));
            } else {
                vibrator.vibrate(ms);
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (sensorManager != null) {
            if (proximitySensor != null) {
                sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
            }
            if (accelerometer != null) {
                sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI);
            }
            if (lightSensor != null) {
                sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
            }
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
