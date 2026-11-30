# 🎓 Elegance Mobile App — Architecture, Code & Android Theory Viva Master Guide
### (සම්පූර්ණ කේත විග්‍රහය, මෘදුකාංග ගෘහ නිර්මාණ ශිල්පය, සහ ඇන්ඩ්‍රොයිඩ් න්‍යායාත්මක Viva විභාග අත්පොත)

---

## 📖 පටුන (Table of Contents)
1. [ව්‍යාපෘති දළ විශ්ලේෂණය (Project Overview & Tech Stack)](#1-ව්‍යාපෘති-දළ-විශ්ලේෂණය-project-overview--tech-stack)
2. [ඇන්ඩ්‍රොයිඩ් මෙහෙයුම් පද්ධති න්‍යාය (Android OS Architecture & Fundamentals)](#2-ඇන්ඩ්‍රොයිඩ්-මෙහෙයුම්-පද්ධති-න්‍යාය-android-os-architecture--fundamentals)
3. [ව්‍යාපෘතියේ මෘදුකාංග ගෘහ නිර්මාණ ශිල්පය (Software Architecture & Design Patterns)](#3-ව්‍යාපෘතියේ-මෘදුකාංග-ගෘහ-නිර්මාණ-ශිල්පය-software-architecture--design-patterns)
4. [ඇන්ඩ්‍රොයිඩ් ජීවන චක්‍රය (Activity & Fragment Lifecycle Deep Dive)](#4-ඇන්ඩ්‍රොයිඩ්-ජීවන-චක්‍රය-activity--fragment-lifecycle-deep-dive)
5. [ප්‍රධාන මොඩියුල, කේත විග්‍රහය සහ න්‍යාය (Module-by-Module Code, Theory & Examples)](#5-ප්‍රධාන-මොඩියුල-කේත-විග්‍රහය-සහ-න්‍යාය)
   * 5.1 [Authentication & Session Management](#51-authentication--session-management)
   * 5.2 [Dual Storage: SQLite Offline Caching & Cloud Firestore](#52-dual-storage-sqlite-offline-caching--cloud-firestore)
   * 5.3 [Google Maps, Location & Polyline Decoding Algorithm](#53-google-maps-location--polyline-decoding-algorithm)
   * 5.4 [PayHere Mobile Payment Gateway Integration](#54-payhere-mobile-payment-gateway-integration)
   * 5.5 [Hardware Sensors (Proximity & Vibrator)](#55-hardware-sensors-proximity--vibrator)
   * 5.6 [Native PDF Slip Generation (Canvas & PdfDocument)](#56-native-pdf-slip-generation-canvas--pdfdocument)
   * 5.7 [Background Processing (Jetpack WorkManager & FCM Push Notifications)](#57-background-processing-jetpack-workmanager--fcm-push-notifications)
   * 5.8 [UI Layer: ViewBinding, RecyclerView & ViewHolder Pattern](#58-ui-layer-viewbinding-recyclerview--viewholder-pattern)
6. [Viva විභාගයේදී අසන ප්‍රධාන Android න්‍යායාත්මක ප්‍රශ්නෝත්තර (Core Android Theory Q&A)](#6-viva-විභාගයේදී-අසන-ප්‍රධාන-android-න්‍යායාත්මක-ප්‍රශ්නෝත්තර-core-android-theory-qa)
7. [Viva විභාගයේදී අසන ව්‍යාපෘතියට අදාළ ප්‍රශ්නෝත්තර (Project-Specific Viva Q&A)](#7-viva-විභාගයේදී-අසන-ව්‍යාපෘතියට-අදාළ-ප්‍රශ්නෝත්තර-project-specific-viva-qa)
8. [Viva එකට විශ්වාසයෙන් මුහුණ දෙන ආකාරය (Viva Presentation Strategy & Elevator Pitch)](#8-viva-එකට-විශ්වාසයෙන්-මුහුණ-දෙන-ආකාරය-viva-presentation-strategy--elevator-pitch)

---

# 1. ව්‍යාපෘති දළ විශ්ලේෂණය (Project Overview & Tech Stack)

### 📌 ඇප් එක පිළිබඳ හැඳින්වීම (Introduction)
**Elegance Mobile App** යනු නවීන විලාසිතා සහ ඇඳුම් පැළඳුම් අන්තර්ජාලය ඔස්සේ මිලදී ගැනීමට (E-Commerce Shopping) සකස් කරන ලද පූර්ණ Native Android යෙදුමකි (Java Native). 
මෙහි සාමාන්‍ය පාරිභෝගිකයෙකුට (Buyer) භාණ්ඩ සෙවීම, විවිධ Colors සහ Sizes තෝරා ගැනීම, Shopping Cart එකට දැමීම, Google Maps හරහා ළඟම ඇති Elegance ශාඛාව සොයාගැනීම, PayHere මඟින් මුදල් ගෙවීම සහ තමන්ගේ ඇණවුම් සඳහා PDF බිල්පත් බාගත කිරීම සිදු කළ හැක. එමෙන්ම Seller/Admin වරයෙකුට අලුත් භාණ්ඩ පද්ධතියට එක් කිරීමේ හැකියාවද ඇත.

### 🛠️ තාක්ෂණික එකතුව (Technical Stack):
* **Language:** Java 8
* **Target SDK:** Android 34 (Android 14) / **Min SDK:** Android 24 (Android 7.0 Nougat)
* **Architecture:** MVC (Model-View-Controller) + Component-based Architecture
* **Cloud & Backend:** Firebase Authentication, Cloud Firestore (Real-time NoSQL), Firebase Cloud Messaging (FCM)
* **Local Persistence:** SQLite Database (`SQLiteOpenHelper`) & `SharedPreferences`
* **Networking & REST API:** Retrofit 2 + Gson Converter + OkHttp3 Logging Interceptor (Google Directions API සඳහා)
* **Payment Processing:** PayHere Android SDK
* **Hardware Integration:** Google FusedLocationProvider, Proximity Sensor (`SensorManager`), Device Vibrator
* **Background Tasks:** Android Jetpack `WorkManager` (`BackgroundSyncWorker`)
* **Graphics & Reports:** Native Android `PdfDocument` & `Canvas` API
* **Image Loading & UX:** Glide, ViewPager2, PhotoView (Pinch-to-zoom)

---

# 2. ඇන්ඩ්‍රොයිඩ් මෙහෙයුම් පද්ධති න්‍යාය (Android OS Architecture & Fundamentals)

> **Viva Tip:** පරීක්ෂකයන් බොහෝවිට "ඇන්ඩ්‍රොයිඩ් ඇප් එකක් ඇතුළත ක්‍රියාත්මක වෙන්නේ කොහොමද?" කියා මුලින්ම අසයි. මෙන්න ඊට පිළිතුර:

### 🏛️ 1. Android OS Architecture Layers (ස්ථර 5)
ඇන්ඩ්‍රොයිඩ් මෙහෙයුම් පද්ධතිය ප්‍රධාන ස්ථර පහකින් (5 Layers) සමන්විත වේ:

```
+-------------------------------------------------------+
| 1. System & User Apps (Elegance, Dial, Camera, etc.)  |
+-------------------------------------------------------+
| 2. Java API Framework (Activity, Window, Content Mgr) |
+-------------------------------------------------------+
| 3. Android Runtime (ART) & Native C/C++ Libraries     |
|    (ART / Dalvik VM, SQLite, OpenGL, WebKit)          |
+-------------------------------------------------------+
| 4. Hardware Abstraction Layer (HAL)                   |
|    (Camera HAL, Sensor HAL, Bluetooth HAL)            |
+-------------------------------------------------------+
| 5. Linux Kernel (Device Drivers, Power, Process, Mem) |
+-------------------------------------------------------+
```

1. **Linux Kernel:** දෘඩාංග (Hardware) පාලනය කරයි. Camera drivers, Wi-Fi drivers, Memory management සහ Process management මෙහි සිදු වේ.
2. **Hardware Abstraction Layer (HAL):** ඉහළ ස්ථරවලට දෘඩාංග වල විශේෂතා නොදන්වා, සම්මත interfaces (උදා: Camera interface, Sensor interface) සපයයි.
3. **Android Runtime (ART) & Native Libraries:**
   * **Native C/C++ Libraries:** වේගවත් ක්‍රියාකාරීත්වය සඳහා C/C++ වලින් ලියන ලද ලයිබ්‍රරි (උදා: දත්ත ගබඩා කිරීමට SQLite, රූප ඇඳීමට OpenGL/Skia).
   * **ART (Android Runtime):** ජාවා කේතය (Bytecode) යන්ත්‍රයට තේරෙන Machine code බවට පත්කර ක්‍රියාත්මක කරයි. (පැරණි Dalvik වෙනුවට Android 5.0 සිට ART හඳුන්වා දෙන ලදී).
4. **Java API Framework:** අපගේ ජාවා කේතයට Android පද්ධතිය සමඟ ගනුදෙනු කිරීමට දෙන Class එකතුවයි (උදා: `ActivityManager`, `NotificationManager`, `SensorManager`).
5. **System & User Apps:** පරිශීලකයා දකින යෙදුම් (අපගේ **Elegance App**, Settings, Dialer, ආදිය).

---

### 🧩 2. Core 4 Building Blocks of Android (මූලික කුළුණු 4)
ඕනෑම Android යෙදුමක් ගොඩනැගෙන්නේ මෙම ප්‍රධාන කොටස් හතර (Core Components 4) මතය:

| Component එක | විස්තරය (Theory) | Elegance App එකේ උදාහරණය |
| :--- | :--- | :--- |
| **1. Activity** | පරිශීලකයාට පෙනෙන තනි තිරයකි (Single screen with a User Interface). | `MainActivity`, `LoginActivity`, `ProductDetailsActivity` |
| **2. Service** | පරිශීලක අතුරුමුහුණතක් (UI) රහිතව පසුබිමේ (Background) දිගු වේලාවක් ක්‍රියාත්මක වන කොටසකි. | `MyFirebaseMessagingService` (Push notification අහන්න) |
| **3. Broadcast Receiver** | පද්ධතියෙන් හෝ වෙනත් ඇප් වලින් නිකුත් කරන සංඥා (System Announcements / Intents) භාරගන්නා කොටසකි. | `NotificationReceiver`, `NotificationActionReceiver` |
| **4. Content Provider** | එක් ඇප් එකක දත්ත තවත් ඇප් එකක් සමඟ ආරක්ෂිතව බෙදාගැනීමට (Share data) භාවිතා කරයි. | `FileProvider` (`ProfileUpdateActivity` හි කැමරා ඡායාරූප ලබා ගැනීමට) |

---

# 3. ව්‍යාපෘතියේ මෘදුකාංග ගෘහ නිර්මාණ ශිල්පය (Software Architecture & Design Patterns)

### 📐 1. MVC (Model-View-Controller) Architecture
Elegance App එක නිර්මාණය කර ඇත්තේ **MVC Architecture Pattern** එකට අනුවයි:

```
        User Interaction (Clicks, Inputs)
   +------------------------------------------+
   |                                          |
   v                                          |
+-------------+      Updates UI         +-------------+
|    VIEW     | <---------------------- | CONTROLLER  |
| (XML &      |                         | (Activity & |
| ViewBinding)|                         |  Fragment)  |
+-------------+                         +-------------+
                                         |           ^
                   Fetches / Updates Data|           | Data Callbacks
                                         v           |
                                        +-------------+
                                        |    MODEL    |
                                        | (POJO &     |
                                        | Data Repos) |
                                        +-------------+
```

* **Model (දත්ත ස්ථරය):**
  * `com.nexora.elegance.models` හි ඇති Java POJO පන්ති (`Product`, `UserModel`, `Order`, `CartItem`, `Category`, `Review`).
  * `com.nexora.elegance.data` හි ඇති `DatabaseHelper` (SQLite) සහ `SessionManager` (`SharedPreferences`).
  * මෙහි UI logic අඩංගු නොවේ; දත්ත සහ දත්තවලට අදාළ නීති පමණක් පවතී.
* **View (පෙනුම):**
  * `app/src/main/res/layout` හි ඇති XML ගොනු (උදා: `activity_main.xml`, `item_product.xml`).
  * Views සමඟ ආරක්ෂිතව ගනුදෙනු කිරීමට **ViewBinding** භාවිතා කරයි.
* **Controller (පාලනය):**
  * Activities (`MainActivity`, `ProductDetailsActivity`, `CheckoutActivity`) සහ Fragments (`HomeFragment`, `CartFragment`, `SupportFragment`).
  * View වෙතින් පරිශීලක ක්‍රියා (Button clicks) භාරගෙන, Model වෙතින් දත්ත ලබාගෙන, නැවත View එක update කරයි.

---

### 🎨 2. Design Patterns used in the Project (භාවිතා වූ නිර්මාණ රටා)

1. **Singleton Pattern (ඒකීය රටාව):**
   * *න්‍යාය (Theory):* මුළු ඇප් එකටම යම් පන්තියක එකම එක් Instance එකක් (Single Object) පමණක් පවත්වා ගැනීම.
   * *ප්‍රයෝජනය:* මතකය (RAM) ඉතිරි කිරීම සහ network connections අනවශ්‍ය ලෙස නැවත නැවත සෑදීම වැළැක්වීම.
   * *කේතය (Code in [`RetrofitClient.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/api/RetrofitClient.java)):*
     ```java
     public class RetrofitClient {
         private static Retrofit retrofit = null;
         public static Retrofit getClient() {
             if (retrofit == null) { // මුල් වරට පමණක් සාදයි
                 retrofit = new Retrofit.Builder()
                         .baseUrl("https://maps.googleapis.com/maps/api/")
                         .addConverterFactory(GsonConverterFactory.create())
                         .build();
             }
             return retrofit; // සෑමවිටම එම එකම instance එක නැවත ලබාදේ
         }
     }
     ```

2. **ViewHolder Pattern (දසුන් රඳවන රටාව):**
   * *න්‍යාය (Theory):* `RecyclerView` එකක ලැයිස්තු scroll කරන විට එක් එක් row එක සඳහා නැවත නැවත `findViewById()` කැඳවීම ඉතා බර වැඩකි (Costly operation).
   * *ප්‍රයෝජනය:* Views මතකයේ Cache කර තබාගෙන View එක Recycle (නැවත භාවිත) කරයි. සිනිඳු සුමට Scrolling (Smooth 60fps) ලබාදේ.
   * *යොදාගත් තැන්:* `ProductAdapter`, `CartAdapter`, `OrderAdapter`, `CategoryAdapter`.

3. **Observer / Listener Pattern (නිරීක්ෂක රටාව):**
   * *න්‍යාය (Theory):* දත්ත වෙනස් වූ සැණින් ඒ පිළිබඳව බලා සිටින (Listening) පාර්ශවයන්ට ස්වයංක්‍රීයව දැනුම් දීම.
   * *යොදාගත් තැන්:*
     * Cloud Firestore හි `addSnapshotListener()` (Cloud එකේ stock හෝ order status වෙනස් වූ විගස UI එක update වීම).
     * `SensorEventListener` (දුරකථනය කන ළඟට ගත් සැණින් දුර වෙනස් වූ බව දැනුම් දීම).

---

# 4. ඇන්ඩ්‍රොයිඩ් ජීවන චක්‍රය (Activity & Fragment Lifecycle Deep Dive)

> **Viva Must-Know:** Viva එකකදී Activity Lifecycle එකෙන් ප්‍රශ්නයක් අනිවාර්යයෙන්ම අසයි!

### 🔄 1. Activity Lifecycle Flow

```
              +-------------------+
              |    Activity Launch|
              +-------------------+
                        |
                        v
                 [ onCreate() ]      <-- ViewBinding inflate කිරීම, variables initialize කිරීම
                        |
                        v
                 [ onStart() ]       <-- Screen එක පරිශීලකයාට පෙනෙන්න පටන් ගැනීම (Visible)
                        |
                        v
                 [ onResume() ]      <-- Screen එක Active වීම, Interactivity ලැබීම, Sensors register කිරීම
                        |
            +-----------+-----------+
            |  Activity is RUNNING  |
            +-----------+-----------+
                        | (Screen එක වැසෙන්න යද්දී / Call එකක් එද්දී)
                        v
                  [ onPause() ]      <-- Sensors unregister කිරීම, අනවශ්‍ය animations නැවැත්වීම
                        |
                        v
                  [ onStop() ]       <-- Activity එක සම්පූර්ණයෙන්ම නොපෙනී යාම (Hidden)
                        |
       +----------------+----------------+
       | (පරිශීලකයා ආපසු පැමිණියහොත්)       | (System එක Memory නිදහස් කිරීමට Kill කළහොත්)
       v                                 v
 [ onRestart() ]                  [ onDestroy() ]   <-- Listeners ඉවත් කිරීම, memory leaks වැළැක්වීම
       |                                 |
       v                                 v
 [ onStart() ]                     (Activity Dead)
```

#### 💡 සැබෑ අවස්ථා උදාහරණ (Real-life Lifecycle Examples):
1. **දුරකථන ඇමතුමක් (Incoming Call) පැමිණි විට:**
   * අපේ ඇප් එක `onPause()` වී `onStop()` තත්ත්වයට පත්වේ.
   * ඇමතුම විසන්ධි කළ පසු `onRestart()` -> `onStart()` -> `onResume()` වී නැවත වැඩ කරයි.
2. **Back Button එක එබූ විට:**
   * Activity එක `onPause()` -> `onStop()` -> `onDestroy()` වී මතකයෙන් සම්පූර්ණයෙන්ම ඉවත් වේ.
3. **Screen එක Rotate කළ විට (තිරය කැරකැවූ විට):**
   * Android පද්ධතිය විසින් සම්පූර්ණ Activity එක **Destroy කර නැවත Create කරයි** (`onDestroy()` -> `onCreate()`).

---

### 🧩 2. Fragment Lifecycle සහ Memory Leak වැළැක්වීම

Fragment එකක් යනු Activity එකක් තුළ ජීවත් වන කුඩා UI කැබැල්ලකි.
* **`onCreateView()`:** XML layout එක ViewBinding හරහා inflate කරයි.
* **`onDestroyView()`:** View එක විනාශ වන අවස්ථාවයි.
  * **අපේ කේතයේ වැදගත් පියවරක්:**
    ```java
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Memory Leak වැළැක්වීමට Binding reference එක null කරමු!
    }
    ```
  * *Viva ප්‍රශ්නය:* `onDestroyView` එකේදී `binding = null` කරන්නේ ඇයි?
  * *පිළිතුර:* Fragment instance එක memory එකේ රැඳී තිබුණද, එහි UI View එක destroy වන විට ViewBinding references GC (Garbage Collector) මඟින් ඉවත් කිරීමට ඉඩ ලබාදීම සඳහාය.

---

# 5. ප්‍රධාන මොඩියුල, කේත විග්‍රහය සහ න්‍යාය

---

## 5.1 Authentication & Session Management

### 📘 න්‍යාය (Theory):
* **Firebase Authentication:** Cloud-based identity solution එකකි. Passwords plain text ලෙස ගබඩා නොකර, ආරක්ෂිත Salted Hash (SHA-256/Bcrypt) ක්‍රමයට Google servers වල තැන්පත් කරයි.
* **OAuth 2.0 (Google Sign-In):** පරිශීලකයාගේ Google password එක අපේ ඇප් එකට නොලැබේ. Google Identity provider වෙතින් cryptographically signed වූ **ID Token** එකක් ලබාගෙන එය Firebase Credential එකක් ලෙස මාරු කරයි.
* **Session Persistence:** පරිශීලකයා login වූ පසු ඇප් එක වසා නැවත ඇරියද login එක මතක තබාගන්නේ Android **SharedPreferences** වලිනි.

### 💻 සැබෑ කේතය (Code Snippet from [`LoginActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/auth/LoginActivity.java)):
```java
// Whitespace ඉවත් කර Validation කිරීම (.trim() වැදගත්කම)
String email = binding.etEmail.getText().toString().trim();
String password = binding.etPassword.getText().toString().trim();

mAuth.signInWithEmailAndPassword(email, password)
    .addOnCompleteListener(this, task -> {
        if (task.isSuccessful()) {
            FirebaseUser user = mAuth.getCurrentUser();
            fetchUserData(user.getUid()); // Firestore වෙතින් User Role ලබාගැනීම
        } else {
            Toast.makeText(this, "Login Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
        }
    });
```

### 💻 Session ගබඩා කිරීම ([`SessionManager.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/SessionManager.java)):
```java
public void createLoginSession(String email, String role) {
    editor.putBoolean(KEY_IS_LOGGED_IN, true);
    editor.putString(KEY_USER_EMAIL, email);
    editor.putString(KEY_USER_ROLE, role); // "buyer" හෝ "seller"
    editor.apply(); // Asynchronous disk write (UI thread block නොවේ)
}
```

---

## 5.2 Dual Storage: SQLite Offline Caching & Cloud Firestore

### 📘 න්‍යාය (Theory):
* **Cloud Firestore:** Real-time NoSQL document database එකකි. දත්ත ගබඩා වන්නේ `Collections` (ෆෝල්ඩර වැනි) සහ `Documents` (JSON වැනි ලේඛන) ලෙසය.
* **SQLite:** උපාංගයේ අභ්‍යන්තර මතකයේ ගබඩා වන සැහැල්ලු Relational (SQL) ඩේටාබේස් එකකි.
* **Dual-Storage වාසිය (Offline-First Architecture):**
  * අන්තර්ජාලය නොමැති අවස්ථාවකදී කරත්තයේ (Cart) තොරතුරු දුරකථනයේ ඇති Local SQLite ගබඩාවේ තබා ගනී.
  * නැවත අන්තර්ජාලය ලැබුණු විට Cloud Firestore සමඟ Synchronize වේ.

### 💻 SQLite ක්‍රියාත්මක වන අයුරු ([`DatabaseHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/DatabaseHelper.java)):
```java
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Elegance.db";
    private static final int DATABASE_VERSION = 1;

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Table 1: Users table
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT UNIQUE, password TEXT, role TEXT)");
        // Table 2: Offline Cart table
        db.execSQL("CREATE TABLE cart (product_id TEXT PRIMARY KEY, quantity INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS cart");
        onCreate(db);
    }
}
```

---

## 5.3 Google Maps, Location & Polyline Decoding Algorithm

### 📘 න්‍යාය (Theory):
* **FusedLocationProviderClient:** Android හි GPS, Wi-Fi, සහ Cellular signals යන ත්‍රිත්වයම බුද්ධිමත්ව කළමනාකරණය කර බැටරිය අවම කරමින් ඉතා නිවැරදි GPS ඛණ්ඩාංක (Latitude, Longitude) ලබාදෙයි.
* **Google Encoded Polyline Algorithm:**
  * සිතියමක මාර්ගයක් ඇඳීමට ලක්ෂ්‍ය දහස් ගණනක් අවශ්‍ය වේ. මේවා raw numbers ලෙස යැව්වහොත් payload size එක මෙගාබයිට් ගණනක් විය හැක.
  * Google ආයතනය විසින් මෙම ඛණ්ඩාංක ලැයිස්තුව අකුරු පෙළක් (Compressed String) බවට පත්කර එවයි.
  * අපගේ `PolylineDecoder` මඟින් එම string එකේ ඇති එක් එක් අකුරෙන් ASCII 63 අඩු කර, bit shift කර නැවත `LatLng` ලක්ෂ්‍ය ලබා ගනී.

### 💻 සැබෑ කේතය ([`PolylineDecoder.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/PolylineDecoder.java)):
```java
public class PolylineDecoder {
    public static List<LatLng> decode(String polyline) {
        List<LatLng> poly = new ArrayList<>();
        int index = 0, len = polyline.length();
        int lat = 0, lng = 0;

        while (index < len) {
            int b, shift = 0, result = 0;
            do {
                b = polyline.charAt(index++) - 63; // ASCII 63 offset ඉවත් කිරීම
                result |= (b & 0x1f) << shift;      // 5-bit chunks එකතු කිරීම
                shift += 5;
            } while (b >= 0x20);
            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;

            shift = 0;
            result = 0;
            do {
                b = polyline.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            // 1E5 (100,000) න් බෙදා සැබෑ Latitude, Longitude ලබාගනී
            poly.add(new LatLng(((double) lat / 1E5), ((double) lng / 1E5)));
        }
        return poly;
    }
}
```

---

## 5.4 PayHere Mobile Payment Gateway Integration

### 📘 න්‍යාය (Theory):
* **PCI-DSS Compliance:** ජංගම යෙදුමක කෙලින්ම Credit/Debit card තොරතුරු ලබාගැනීම නීති විරෝධී වන අතර අනාරක්ෂිතය.
* **Gateway Delegation:** අපගේ ඇප් එක ගෙවිය යුතු මුදල, Order ID එක සහ පාරිභෝගික විස්තර අඩංගු කර **PayHere SDK** වෙත භාරදෙයි.
* PayHere SDK එකෙන් ආරක්ෂිත වෙබ් තිරයක් විවෘත කර ගෙවීම් අවසන් වූ පසු Callback එකක් (Success/Dismiss/Error) අපගේ Activity එකට නැවත ලබාදෙයි.

### 💻 සැබෑ කේතය ([`CheckoutActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutActivity.java)):
```java
InitRequest req = new InitRequest();
req.setMerchantId("1234567");           // PayHere Merchant ID
req.setCurrency("LKR");
req.setAmount(totalAmount);
req.setOrderId(orderId);
req.getItems().add(new Item(null, "Elegance Order", 1, totalAmount));
req.getCustomer().setFirstName(userName);
req.getCustomer().setEmail(userEmail);

// PayHere Payment Screen එක ආරම්භ කිරීම
Intent intent = new Intent(this, PHMainActivity.class);
intent.putExtra(PHConstants.INTENT_EXTRA_DATA, req);
PHConfigs.setBaseUrl(PHConfigs.SANDBOX_URL);
startActivityForResult(intent, PAYHERE_REQUEST);
```

---

## 5.5 Hardware Sensors (Proximity & Vibrator)

### 📘 න්‍යාය (Theory):
* **Proximity Sensor (`Sensor.TYPE_PROXIMITY`):** දුරකථනයේ තිරය අසලට යම් වස්තුවක් (උදා: කන හෝ අත) පැමිණෙන බව හඳුනාගනී. 
* **Event-driven Model:** Sensor එක නිරන්තරයෙන්ම අගයන් ලබා නොදේ; දුරෙහි වෙනසක් සිදු වූ විට පමණක් `onSensorChanged(SensorEvent event)` ක්‍රමය ක්‍රියාත්මක වේ.
* **බැටරි සංරක්ෂණය:** `onResume()` හිදී Sensor එක ලියාපදිංචි (register) කර, `onPause()` හිදී අනිවාර්යයෙන්ම unregister කළ යුතුය!

### 💻 සැබෑ කේතය ([`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java)):
```java
@Override
public void onSensorChanged(SensorEvent event) {
    if (event.sensor.getType() == Sensor.TYPE_PROXIMITY) {
        float distance = event.values[0];
        // උපරිම දුර ප්‍රමාණයට වඩා අඩු නම් (වස්තුවක් ළඟට ආ විට)
        if (distance < proximitySensor.getMaximumRange()) {
            binding.sensorStatus.setText("Proximity: Object Near - VIBRATING");
            vibrate(); // දුරකථනය කම්පනය කරවීම
        } else {
            binding.sensorStatus.setText("Proximity: Object Far");
        }
    }
}

private void vibrate() {
    Vibrator vibrator = (Vibrator) requireActivity().getSystemService(Context.VIBRATOR_SERVICE);
    if (vibrator != null) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Android 8.0+ සඳහා VibrationEffect
            vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(500); // 500 milliseconds
        }
    }
}
```

---

## 5.6 Native PDF Slip Generation (Canvas & PdfDocument)

### 📘 න්‍යාය (Theory):
* පිටස්තර ලයිබ්‍රරි (iText වැනි) ඇප් එකේ ප්‍රමාණය (APK Size) මෙගාබයිට් ගණනකින් වැඩි කරයි.
* Android SDK එකේ මුල සිටම ඇති `android.graphics.pdf.PdfDocument`, `Canvas`, සහ `Paint` මඟින් ඉතා සැහැල්ලුවෙන් සහ වේගයෙන් A4 ප්‍රමාණයේ (595x842 pixels) Vector PDF ලිපිගොනු ඇඳගත හැක.

### 💻 සැබෑ කේතය ([`OrderDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderDetailsActivity.java)):
```java
PdfDocument pdfDocument = new PdfDocument();
Paint paint = new Paint();
Paint titlePaint = new Paint();

// A4 පිටුවක් සැකසීම (පළල 595, උස 842, පිටු අංකය 1)
PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
PdfDocument.Page page = pdfDocument.startPage(pageInfo);
Canvas canvas = page.getCanvas();

// Header එක ඇඳීම
titlePaint.setTextSize(24);
titlePaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
titlePaint.setColor(Color.parseColor("#E91E63"));
canvas.drawText("Elegance - Order Receipt", 40, 60, titlePaint);

// දත්ත පේළි ඇඳීම
paint.setTextSize(14);
canvas.drawText("Order ID: " + currentOrder.getOrderId(), 40, 110, paint);
canvas.drawText("Total Amount: LKR " + currentOrder.getTotalAmount(), 40, 140, paint);

pdfDocument.finishPage(page);

// Downloads ෆෝල්ඩරයට Save කිරීම
File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Elegance_Order.pdf");
pdfDocument.writeTo(new FileOutputStream(file));
pdfDocument.close();
```

---

## 5.7 Background Processing (Jetpack WorkManager & FCM Push Notifications)

### 📘 න්‍යාය (Theory):
* **Android Background සීමාවන්:** Android 8.0 (API 26) සිට පසුබිමේ නිකරුණේ Service ධාවනය කිරීම බැටරිය රැකගැනීමට තහනම් කර ඇත (Background Execution Limits).
* **WorkManager තෝරාගත්තේ ඇයි?**
  * බැටරිය සුරකියි (Doze mode සහාය දක්වයි).
  * දුරකථනය Restart වුවද Task එක අමතක නොකර ක්‍රියාත්මක කරයි (Guaranteed execution).
  * අන්තර්ජාල සම්බන්ධතාවය (Network constraints) පරීක්ෂා කර බලා පමණක් ධාවනය කළ හැක.

### 💻 සැබෑ කේතය ([`BackgroundSyncWorker.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/workers/BackgroundSyncWorker.java)):
```java
public class BackgroundSyncWorker extends Worker {
    @NonNull
    @Override
    public Result doWork() {
        // පසුබිමේ Firestore පරීක්ෂා කර Order Status එක වෙනස් වී ඇත්නම් Notification එකක් යවයි
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) return Result.success();

        // Tasks.await() මඟින් Asynchronous task එක Synchronous ලෙස background thread එකේ ක්‍රියා කරයි
        Task<QuerySnapshot> task = FirebaseFirestore.getInstance()
                .collection("orders")
                .whereEqualTo("userId", user.getUid())
                .get();
        QuerySnapshot snapshot = Tasks.await(task);

        // තත්ත්වය වෙනස් වී ඇත්නම් Local Notification එකක් trigger කරයි
        NotificationHelper.showOrderNotification(getApplicationContext(), "Order Update", "Status Changed!", orderId, null);
        return Result.success();
    }
}
```

---

## 5.8 UI Layer: ViewBinding, RecyclerView & ViewHolder Pattern

### 📘 න්‍යාය (Theory):
* **`findViewById` vs `ViewBinding`:**
  * `findViewById`: Runtime එකේදී view එක සොයයි. වැරදි ID එකක් දුන්නොත් `NullPointerException` හටගනී. වැරදි View type එකකට cast කළොත් `ClassCastException` හටගනී.
  * `ViewBinding`: Compile-time එකේදීම XML layout එකට අදාළ Java class එකක් ස්වයංක්‍රීයව ජනනය කරයි (උදා: `activity_main.xml` සඳහා `ActivityMainBinding`). එමඟින් 100% Type-safety සහ Null-safety ලැබේ.

---

# 6. Viva විභාගයේදී අසන ප්‍රධාන Android න්‍යායාත්මක ප්‍රශ්නෝත්තර (Core Android Theory Q&A)

### Q1: Android Context යනු කුමක්ද? `ApplicationContext` සහ `ActivityContext` අතර වෙනස කුමක්ද?
* **පිළිතුර:** **Context** යනු ඇන්ඩ්‍රොයිඩ් පද්ධතියේ වත්මන් තත්ත්වය (Current environment/handle) නියෝජනය කරන interface එකකි. Resources (Strings, Colors), Database සහ System Services ලබා ගැනීමට Context අවශ්‍ය වේ.
  * **Activity Context:** අදාළ Activity එකේ ජීවන කාලයට (Lifecycle) පමණක් සීමා වේ. UI Layouts සහ Dialogs පෙන්වීමට මෙයම භාවිතා කළ යුතුය.
  * **Application Context:** මුළු ඇප් එකම ක්‍රියාත්මක වන තුරු පවතින Singleton context එකකි. දිගුකාලීන background operations හෝ database helpers වලට මෙය යොදාගනී. Activity Context එකක් Background Singleton එකක තබා ගත්තොත් **Memory Leak** ඇතිවේ!

### Q2: ANR (Application Not Responding) යනු කුමක්ද? එය වළක්වන්නේ කෙසේද?
* **පිළිතුර:** ප්‍රධාන UI Thread එක (Main Thread) තත්පර 5කට වඩා වැඩි කාලයක් block වුවහොත් Android පද්ධතිය විසින් "Application Not Responding" නමින් Dialog එකක් පෙන්වයි.
  * **වළක්වන අයුරු:** Database calls, Network API calls සහ File I/O කිසිවිටෙක Main Thread එකේ නොකර, Background Threads (WorkManager, Executors, Retrofit async callbacks) හරහා සිදු කිරීමෙනි.

### Q3: Explicit Intent සහ Implicit Intent අතර වෙනස කුමක්ද?
* **පිළිතුර:**
  * **Explicit Intent:** අපේ ඇප් එක ඇතුළත පිහිටි නිශ්චිත Component/Activity එකක නම කෙලින්ම ලබාදී විවෘත කිරීම.  
    *උදා:* `new Intent(LoginActivity.this, MainActivity.class);`
  * **Implicit Intent:** නිශ්චිත component නමක් නොකියා, සිදුකළ යුතු කාර්යය (Action) පද්ධතියට දැනුම් දීම. පද්ධතිය විසින් ඊට සුදුසු වෙනත් ඇප් එකක් විවෘත කරයි.  
    *උදා (අපේ SupportFragment හි දුරකථන අංකය ඇමතීම):* `new Intent(Intent.ACTION_DIAL, Uri.parse("tel:0112233445"));`

### Q4: PendingIntent යනු කුමක්ද? `FLAG_IMMUTABLE` අනිවාර්ය කර ඇත්තේ ඇයි?
* **පිළිතුර:** වෙනත් බාහිර යෙදුමකට (උදා: Notification Manager හෝ Alarm Manager) අපගේ ඇප් එකේ අයිතිය සහිතව අනාගතයේදී Intent එකක් ක්‍රියාත්මක කිරීමට දෙන අවසර පත්‍රයක් (Token) වේ.
  * **`FLAG_IMMUTABLE`:** Android 12 (API 31) සිට ආරක්ෂාව සඳහා අනිවාර්ය කර ඇත. එමඟින් වෙනත් කිසිදු අනිෂ්ට (malicious) ඇප් එකකට එම Intent එක වෙනස් කිරීමට නොහැකි වන පරිදි අගුළු ලැවේ.

### Q5: Android Permissions වර්ග මොනවාද? Runtime Permission ක්‍රියාත්මක වන්නේ කෙසේද?
* **පිළිතුර:**
  1. **Install-time (Normal) Permissions:** ඇප් එක install වන විට ස්වයංක්‍රීයව ලැබේ (උදා: `INTERNET`, `ACCESS_NETWORK_STATE`).
  2. **Dangerous (Runtime) Permissions:** පෞද්ගලිකත්වයට බලපාන අවසරයන් (උදා: `ACCESS_FINE_LOCATION`, `POST_NOTIFICATIONS`, `CAMERA`).
  * Android 6.0 (API 23) සිට පරිශීලකයාගෙන් අදාළ විශේෂාංගය භාවිතා කරන මොහොතේදී (at runtime) Dialog එකක් පෙන්වා අවසර ඉල්ලා සිටිය යුතුය (`checkSelfPermission()` සහ `requestPermissions()`).

### Q6: Dalvik VM සහ ART (Android Runtime) අතර වෙනස කුමක්ද?
* **පිළිතුර:**
  * **Dalvik:** **JIT (Just-In-Time)** compilation භාවිතා කරයි. ඇප් එක ධාවනය වන සෑම අවස්ථාවකදීම කේතය Machine code බවට හරවයි (බැටරිය සහ CPU වැඩිපුර වැයවේ).
  * **ART:** **AOT (Ahead-Of-Time)** compilation සහ Hybrid JIT/AOT භාවිතා කරයි. ඇප් එක install වන විටදීම කේතය Machine code බවට පරිවර්තනය කරන බැවින් ඇප් එක ක්‍රියාත්මක වීම ඉතා වේගවත් වේ.

### Q7: `Serializable` සහ `Parcelable` අතර වෙනස කුමක්ද?
* **පිළිතුර:** Java Objects එක තිරයක සිට තවත් තිරයකට Intent හරහා යැවීමට මෙම ක්‍රම දෙක යොදාගනී.
  * **Serializable:** Standard Java interface එකකි. Reflection භාවිතා කරන බැවින් විශාල Garbage එකතු වී ක්‍රියාකාරීත්වය මන්දගාමී (Slow) වේ.
  * **Parcelable:** Android වෙනුවෙන්ම සකස් කළ Native C++ optimized ක්‍රමයකි. Serializable වලට වඩා 10 ගුණයකට වඩා වේගවත්ය.

---

# 7. Viva විභාගයේදී අසන ව්‍යාපෘතියට අදාළ ප්‍රශ්නෝත්තර (Project-Specific Viva Q&A)

### Q1: Firestore Real-time Listeners භාවිතා කිරීමේදී Memory Leak එකක් නොවීමට ගත් පියවර කුමක්ද?
* **පිළිතුර:** `MainActivity.java` හිදී `addSnapshotListener()` මඟින් ලැබෙන `ListenerRegistration` object එක global variable එකක තබාගෙන, Activity එක විනාශ වන විට (`onDestroy()` ක්‍රමයේදී) `cartListener.remove()` කැඳවා අසන්නා (listener) නිදහස් කරන ලදී.

### Q2: Google Login ක්‍රියාවලියේදී ඇප් එක සහ Firebase අතර සන්නිවේදනය වෙන්නේ කොහොමද?
* **පිළිතුර:** Google Play Services Sign-In API මඟින් පරිශීලකයා තම Google ගිණුම තෝරාගත් විට Google Server එකෙන් cryptographic **ID Token** එකක් ලැබේ. එම Token එක `GoogleAuthProvider.getCredential(idToken, null)` වෙත ලබාදී Firebase Auth වෙත යැවූ විට Firebase හි ගිණුම තහවුරු වේ.

### Q3: Retrofit Interface එකේ `@GET("directions/json")` සමඟ `@Query` පරාමිතීන් යොදාගත්තේ ඇයි?
* **පිළිතුර:** Google Directions API එකට HTTP GET ඉල්ලීමක් යැවීමේදී origin, destination, mode, සහ apiKey යන විචල්‍යයන් URL query string එකක් ලෙස (උදා: `.../directions/json?origin=6.9271,79.8612&destination=...`) ස්වයංක්‍රීයව dynamic ලෙස එකතු කිරීමට Retrofit `@Query` උපකාරී වේ.

### Q4: `BackgroundSyncWorker` හිදී Firestore Queries සඳහා `Tasks.await()` කැඳවූයේ ඇයි?
* **පිළිතුර:** `doWork()` ක්‍රමය ක්‍රියාත්මක වන්නේ Background Thread එකකය. සාමාන්‍ය Firestore queries asynchronous බැවින් query එක අවසන් වීමට පෙර `doWork()` එක `Result.success()` වී අවසන් විය හැක. `Tasks.await()` මඟින් එම asynchronous කාර්යය අවසන් වන තුරු background thread එක නවතා තබා ප්‍රතිඵලය ලබාගනී.

### Q5: Login වීමේදී පැමිණි `INVALID_LOGIN_CREDENTIALS` දෝෂය ඔබ විසඳුවේ කෙසේද?
* **පිළිතුර:** පරිශීලකයා Android Keyboard එකෙන් email/password ටයිප් කිරීමේදී හෝ Auto-fill භාවිතා කිරීමේදී අගට නොදැනුවත්වම space එකක් (whitespace) එකතු වේ. String එකට `.trim()` යෙදීම මඟින් එම දෝෂය මුළුමනින්ම නිරාකරණය කරන ලදී.

---

# 8. Viva එකට විශ්වාසයෙන් මුහුණ දෙන ආකාරය (Viva Presentation Strategy & Elevator Pitch)

### 🎙️ විනාඩි 2ක Elevator Pitch එක (ඇප් එක ගැන ආරම්භයේදීම කියන්න):
> *"Good morning / Good afternoon sir/madam.  
> Today I am presenting **Elegance**, a native Android e-commerce application built using **Java 8** following the **MVC Architecture**.  
> The core objective of Elegance is to provide a seamless fashion retail experience with modern smartphone capabilities.  
> On the cloud side, we implemented **Firebase Authentication**, **Google Sign-In OAuth**, and **Cloud Firestore** for real-time stock and order management.  
> For offline resilience, we implemented a dual-storage pattern using **local SQLite**.  
> Furthermore, Elegance integrates the **Google Maps SDK** and **Directions API** with a custom **Polyline decoding algorithm** for store navigation, **PayHere Payment Gateway SDK** for seamless card payments, **Hardware Proximity Sensors** with haptic feedback, a native **Canvas-based PDF Slip generator**, and **Android Jetpack WorkManager** for reliable background order status sync.  
> I am ready to walk you through the system architecture and source code."*

### 💡 විභාගයේදී මතක තබාගත යුතු ප්‍රධාන උපදෙස් 5:
1. **කවදාවත් "මට මතක නෑ" හෝ "දන්නේ නෑ" කියා එකවරම නිහඬ නොවන්න:**  
   නිශ්චිත ක්‍රමය අමතක වුවහොත්, ඒ හා සම්බන්ධ සාමාන්‍ය සංකල්පය (General concept) පැහැදිලි කරන්න (උදා: *"I don't recall the exact method name right now, but the underlying concept works by listening to sensor events in onSensorChanged and checking the maximum range..."*).
2. **තාක්ෂණික වචන (Technical terms) නිවැරදිව උච්චාරණය කරන්න:**  
   *ViewBinding*, *Type-Safety*, *Singleton Pattern*, *Asynchronous Task*, *Decoupling*, *Offline-first caching*.
3. **Architecture එකෙන් අහද්දී Layer වෙන් කර කියන්න:**  
   UI (View), Business logic (Controller), Data models & Database (Model) පැහැදිලිව වෙන්කර පෙන්වන්න.
4. **Code එක පෙන්වන විට Flow එක කියන්න:**  
   "User clicks button -> Listener triggers -> Validation passes -> Background async call -> Callback updates UI".
5. **විශ්වාසයෙන් සහ සන්සුන්ව කතා කරන්න.** ඔබ මේ කේතය හොඳින් දන්නා බව පරීක්ෂකවරයාට හැඟෙන්නට හරින්න.

---

# 9. Marking Criteria Checklist & කේතය පෙන්වන සිතියම (Where to Show What in Viva)

පරීක්ෂකවරුන් (Examiners) ලකුණු දෙන පටිපාටියට අනුව එක් එක් කොටස ඇප් එකේ කොතැනද තිබෙන්නේ යන්න පහත වගුවෙන් පෙන්වා ඇත:

| Criteria | අවශ්‍යතාවය (Requirement) | කේතය ඇති ගොනුව (File Location) | විභාගයේදී පෙන්වන අයුරු (How to Demo) |
| :--- | :--- | :--- | :--- |
| **1.1** | Layouts (Constraint, Linear, Frame) | [`fragment_home.xml`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/res/layout/fragment_home.xml) | `FrameLayout` තුළ `NestedScrollView` සහ `LinearLayout` භාවිතය පෙන්වන්න. |
| **1.2** | Activity Lifecycle & Orientation | [`MainActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/MainActivity.java) | `onSaveInstanceState` මඟින් screen rotate කළ විට tab state එක රැකගන්නා ආකාරය. |
| **2.1** | Advanced Views (FAB, SnackBar) | [`fragment_home.xml`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/res/layout/fragment_home.xml), [`CartFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/CartFragment.java) | Home එකේ `FloatingActionButton` සහ Cart delete කළ විට එන `"UNDO"` SnackBar එක. |
| **2.2** | Collection Views (RecyclerView, Spinner) | [`CheckoutActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutActivity.java) | Shipping Method තෝරන `Spinner` එක සහ `RecyclerView` adapters. |
| **2.3** | Dialogs (Alert, DatePicker, TimePicker) | [`CheckoutActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutActivity.java), [`ProfileFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileFragment.java) | Checkout හි Delivery Date/Time Pickers සහ Logout `AlertDialog`. |
| **2.7** | Graphical Reports (Bar & Pie Charts) | [`AnalyticsChartView.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/views/AnalyticsChartView.java), [`AnalyticsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/analytics/AnalyticsActivity.java) | Home FAB හෝ Profile හි "Sales Analytics & Reports" ක්ලික් කර Bar/Pie Charts පෙන්වන්න. |
| **3.1** | UI Thread & Worker Thread Handling | [`AnalyticsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/analytics/AnalyticsActivity.java) | `ExecutorService` (Worker Thread) මඟින් ගණනය කර `Handler(Looper.getMainLooper())` මඟින් UI Update කිරීම. |
| **3.2** | Event Handling (`onClick`, `onLongClick`, `onKey`) | [`CartAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CartAdapter.java), [`SearchFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/search/SearchFragment.java) | Cart item එක Long Press කර delete කිරීම (`onLongClick`) සහ Search box එකේ Enter (`onKey`). |
| **3.3** | Touch Gestures (`DoubleTap`) | [`ProductDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/product/ProductDetailsActivity.java) | Product image/screen එක Double-tap කර Wishlist එකට එක් කිරීම (`GestureDetector`). |
| **3.4** | System Broadcast Receivers | [`SystemEventsReceiver.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/receivers/SystemEventsReceiver.java) | `BATTERY_LOW`, `CONNECTIVITY_ACTION`, සහ `BOOT_COMPLETED` receivers. |
| **4.2** | SQLite Offline Caching & Sync | [`DatabaseHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/DatabaseHelper.java), [`CartFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/CartFragment.java) | `Elegance.db` හි `cart` table එකට CRUD කිරීම සහ Offline විට SQLite වලින් load කිරීම. |
| **4.3** | Internal App-Private File Storage | [`ProfileFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileFragment.java), [`AnalyticsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/analytics/AnalyticsActivity.java) | `openFileOutput` / `openFileInput` මඟින් `MODE_PRIVATE` ගොනු සුරැකීම සහ කියවීම. |
| **7.1** | Telecom Framework (Call, SMS, Email) | [`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java) | Support පිටුවේ Call, SMS (`smsto:`), සහ Email (`mailto:`) බොත්තම්. |
| **7.2** | Sensor Framework (Proximity, Accelerometer, Light) | [`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java) | Phone එක සොලවන විට (`TYPE_ACCELEROMETER`), කන ළඟට ගත් විට (`TYPE_PROXIMITY`), සහ ආලෝකය (`TYPE_LIGHT`). |
| **8.1** | Wireless Diagnostics (Wi-Fi & Bluetooth) | [`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java) | Wi-Fi connection සහ `BluetoothAdapter` status පරීක්ෂා කිරීම. |

---
*Created for Elegance Mobile App Viva Examination Preparation.*
