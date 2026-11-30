# 🎓 Elegance Mobile App — සම්පූර්ණ Java කේත විස්තරය සහ Viva විභාග මාර්ගෝපදේශය (Sinhala Guide)

---

## 📌 ව්‍යාපෘතියේ හැඳින්වීම (Executive Summary)

* **ඇප් එකේ නම:** Elegance Mobile App
* **ප්ලැට්ෆෝමය:** Android Native (Java 8, Android SDK 34, Minimum SDK 24)
* **ක්ෂේත්‍රය:** විලාසිතා සහ ඇඳුම් පැළඳුම් අලෙවි කරන E-Commerce ඇප් එකක් (Online Shopping App with Google Maps, Sensors & Payments)
* **ආකෘතිය (Architecture):** Model-View-Controller (MVC) සහ Component-based Android Architecture (ViewBinding භාවිතයෙන්)
* **ප්‍රධාන තාක්ෂණයන්:**
  * **Firebase:** Authentication (Email/Password & Google Sign-In), Cloud Firestore (NoSQL Real-time Database), Firebase Cloud Messaging (FCM Push Notifications), Firebase Analytics
  * **දේශීය දත්ත ගබඩා (Local Storage):** SQLite (`DatabaseHelper`) සහ Android SharedPreferences (`SessionManager`)
  * **ජාලකරණය (Networking):** Retrofit 2 + Gson Converter + OkHttp3 Logging Interceptor (Google Directions API සඳහා)
  * **ගෙවීම් ක්‍රමය (Payment Gateway):** PayHere Android SDK
  * **සිතියම් සහ ස්ථාන (Maps & Location):** Google Maps SDK, FusedLocationProviderClient
  * **පසුබිම් ක්‍රියාකාරකම් (Background Processing):** Android Jetpack WorkManager (`BackgroundSyncWorker`)
  * **දෘඩාංග සංවේදක (Hardware Sensors):** Proximity Sensor (දුරකථනය කන ළඟට ගත් විට හඳුනාගැනීම) සහ Vibrator (කම්පනය)

---

## 🏛️ පද්ධති ගෘහ නිර්මාණ ශිල්පය (System Architecture Blueprint)

```mermaid
graph TD
    subgraph UI_Layer ["UI ස්ථරය (View / Controller)"]
        Activities["Activities: Splash, Login, Register, Main, ProductDetails, Checkout, Map, OrderDetails, ProfileUpdate"]
        Fragments["Fragments: Home, Search, Cart, Wishlist, Profile, Orders, Support, Admin"]
        BottomSheets["BottomSheets: AddToCart, CheckoutAddress, AddReview"]
        Adapters["RecyclerView Adapters: Product, Category, Cart, Checkout, Order, Search, Image"]
    end

    subgraph Data_Layer ["දත්ත සහ වසම් ස්ථරය (Data & Models)"]
        Models["POJO Models: UserModel, Product, CartItem, Order, Category, Review, DirectionsResponse"]
        SQLite["දෙශීය SQLite ඩේටාබේස්: DatabaseHelper (cart, users)"]
        Session["SessionManager (SharedPreferences - Login තත්ත්වය, Role එක)"]
    end

    subgraph Cloud_Layer ["ක්ලවුඩ් සහ පිටස්තර සේවාවන් (Cloud & APIs)"]
        FirebaseAuth["Firebase Auth (Email සහ Google Login)"]
        Firestore["Cloud Firestore (Real-time NoSQL Collections)"]
        Retrofit["Retrofit 2 (Google Directions API මාර්ග සෙවීම)"]
        PayHere["PayHere Payment SDK (කාඩ්පත් ගෙවීම්)"]
        FCM["Firebase Cloud Messaging (Push Notifications)"]
    end

    subgraph System_Layer ["පද්ධති සහ පසුබිම් සේවා (System Services)"]
        WorkManager["Jetpack WorkManager (BackgroundSyncWorker)"]
        Sensors["දෘඩාංග සංවේදක (Proximity Sensor & Vibrator)"]
        PDF["ස්වදේශීය PDF සෑදීම (PdfDocument, Canvas, Paint)"]
    end

    UI_Layer --> Data_Layer
    UI_Layer --> Cloud_Layer
    UI_Layer --> System_Layer
```

---

## 📦 පැකේජ සහ සියලුම Java ගොනු 51 පිළිබඳ සම්පූර්ණ විස්තරය

---

### 1. ප්‍රධාන මූල පැකේජය (`com.nexora.elegance`)

#### [`MainActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/MainActivity.java)
* **කාර්යභාරය:** පරිශීලකයා Login වූ පසු ක්‍රියාත්මක වන ප්‍රධානම coordinator තිරය.
* **සිදුකරන ප්‍රධාන කාර්යයන්:**
  * වම් පස ඇති Sidebar මෙනුව (`DrawerLayout`) සහ පහළ ඇති Custom Bottom Navigation Bar එක පාලනය කිරීම.
  * තෝරාගන්නා ටැබ් එක අනුව dynamic ලෙස Fragments මාරු කිරීම (`loadFragment()` ක්‍රමය).
  * Cart එකේ සහ Wishlist එකේ ඇති භාණ්ඩ ගණන Firebase Firestore වෙතින් real-time කියවා icon මත Badge counters (`setupCartBadge()`, `setupWishlistBadge()`) පෙන්වීම.
  * පරිශීලකයාගේ Role එක (උදා: `"seller"` නම් පමණක් Admin පැනලය පෙන්වීම) පරීක්ෂා කර මෙනු සකස් කිරීම.
  * Dark Mode / Light Mode තේමාවන් මාරු කිරීම (`AppCompatDelegate.setDefaultNightMode()`).
  * Android Jetpack `WorkManager` හරහා පැය කිහිපයකට වරක් දත්ත sync වන `BackgroundSyncWorker` සක්‍රීය කිරීම.
* **Viva ප්‍රශ්නයක්:** *"Fragment එකක් මාරු කරන විට `add()` වෙනුවට `replace()` පාවිච්චි කරන්නේ ඇයි?"*  
  *පිළිතුර:* `replace()` භාවිතා කළ විට කලින් තිබූ Fragment එක container එකෙන් ඉවත් කර අලුත් එක ප්‍රතිස්ථාපනය කරන බැවින් මතකය (RAM) ඉතිරි වන අතර තිර එකිනෙක උඩ පැටලීම වැළකේ.

---

### 2. Models පැකේජය (`com.nexora.elegance.models`)
*මෙම පැකේජයේ ඇත්තේ Data Structures (POJO - Plain Old Java Objects) වේ. දත්ත ආරක්ෂා කිරීමට Encapsulation (private variables සහ public getters/setters) භාවිතා කර ඇත.*

| ගොනුව | විස්තරය සහ අඩංගු දත්ත |
| :--- | :--- |
| [`UserModel.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/UserModel.java) | පරිශීලකයාගේ විස්තර (`uid`, `name`, `email`, `role`, `phone`, `address`, `city`, `district`, `province`, `postalCode`, `profileImageUrl`, `bankDetails`). |
| [`Product.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Product.java) | භාණ්ඩයක විස්තර (`id`, `name`, `description`, `price`, `oldPrice`, `category`, `stock`, `imageUrl`, `galleryImages`, `colors`, `sizes`). මෙහි Colors සහ Sizes වෙනුවෙන් nested static classes අඩංගුය. |
| [`CartItem.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/CartItem.java) | කරත්තයට (Cart) එක්කළ භාණ්ඩයක විස්තර (`cartId`, `productId`, `productName`, `unitPrice`, `quantity`, `selectedColor`, `selectedSize`, `imageUrl`). උප එකතුව (`unitPrice * quantity`) ගණනය කරයි. |
| [`Order.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Order.java) | ඇණවුමක විස්තර (`orderId`, `userId`, `items`, `totalAmount`, `shippingAddress`, `orderDate`, `status`, `paymentMethod`). Intent හරහා සම්පූර්ණ Object එකක් ලෙස යැවීමට `Serializable` කර ඇත. |
| [`Category.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Category.java) | ප්‍රවර්ගයක විස්තර (`id`, `name`, `iconUrl`, `itemCount`). |
| [`Review.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Review.java) | පාරිභෝගික ඇගයීම් (`reviewId`, `productId`, `userId`, `userName`, `rating`, `comment`, `timestamp`). |
| [`DirectionsResponse.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/DirectionsResponse.java) | Google Directions API එකෙන් ලැබෙන JSON දත්ත Java බවට පත්කිරීමට Gson මඟින් භාවිතා කරන Data model එක. |

---

### 3. දත්ත කළමනාකරණ පැකේජය (`com.nexora.elegance.data`)

#### [`DatabaseHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/DatabaseHelper.java)
* **කාර්යභාරය:** දුරකථනය තුළම ඇති local SQLite Database එක පාලනය කිරීම (`SQLiteOpenHelper` extend කර ඇත).
* **ඩේටාබේස් නම හා Version එක:** `Elegance.db`, Version 1.
* **සෑදෙන Tables:**
  1. `TABLE_USERS`: Columns (`id`, `name`, `email`, `password`, `role`)
  2. `TABLE_CART`: Columns (`product_id`, `quantity`)
* **Viva ප්‍රශ්නයක්:** *"Firebase Firestore තියෙද්දී SQLite දැම්මේ ඇයි?"*  
  *පිළිතුර:* **Offline-First Caching** සඳහාය. ඉන්ටර්නෙට් නැති අවස්ථාවකදී පවා පරිශීලකයාගේ Cart එක දුරකථනයේ මතකයේ තබාගෙන පසුව ඉන්ටර්නෙට් ලැබුණු විට Cloud එක සමඟ sync කිරීමට SQLite උපකාරී වේ.

#### [`SessionManager.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/SessionManager.java)
* **කාර්යභාරය:** Android `SharedPreferences` භාවිතයෙන් පරිශීලකයා Login වී ඇත්දැයි මතක තබා ගැනීම.
* **ගබඩා වන දත්ත:** `isLoggedIn` (boolean), `userEmail` (String), `userRole` (String).
* **ප්‍රධාන ක්‍රම:** `setLogin()`, `isLoggedIn()`, `getUserRole()`, `logout()`.

#### [`LocationDataProvider.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/LocationDataProvider.java)
* **කාර්යභාරය:** ශ්‍රී ලංකාවේ පළාත්, දිස්ත්‍රික්ක සහ නගර ලැයිස්තු (Provinces, Districts, Cities) සැපයීම සහ Elegance ශාඛාවල GPS ඛණ්ඩාංක (Coordinates) සැපයීම.

---

### 4. Adapters පැකේජය (`com.nexora.elegance.adapters`)
*ලැයිස්තු (Lists/Grids) පෙන්වීමට `RecyclerView.Adapter` භාවිතා කර ඇත. View නැවත නැවත සෑදීම වළක්වා මතකය ඉතිරි කිරීමට **ViewHolder Pattern** යොදාගෙන තිබේ.*

| ඇඩැප්ටරය | අදාළ Layout ගොනුව | විශේෂත්වය |
| :--- | :--- | :--- |
| [`ProductAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/ProductAdapter.java) | `item_product.xml` | Glide ලයිබ්‍රරිය මඟින් පින්තූර Cache කර පෙන්වයි. මිල, වට්ටම් සහ Wishlist එකට දැමීමේ click listeners පාලනය කරයි. |
| [`CategoryAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CategoryAdapter.java) | `item_category.xml` | තිරස් (Horizontal) ප්‍රවර්ග ලැයිස්තුව පෙන්වයි. ක්ලික් කළ විට අදාළ ප්‍රවර්ගය filter කරයි. |
| [`CartAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CartAdapter.java) | `item_cart_product.xml` | කරත්තයේ භාණ්ඩ ප්‍රමාණය වැඩි/අඩු කිරීම (`+` / `-`) සහ අයිතම ඉවත් කිරීම සිදුකරයි. මුළු මුදල නැවත ගණනය කිරීමට callback යවයි. |
| [`CheckoutAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CheckoutAdapter.java) | `item_checkout_product.xml` | මිලදී ගැනීමට යන භාණ්ඩවල සාරාංශයක් Checkout තිරයේ පෙන්වයි. |
| [`OrderAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/OrderAdapter.java) | `item_order.xml` | පෙර ඇණවුම් ලැයිස්තුව පෙන්වයි. තත්ත්වය අනුව Badge පාට වෙනස් කරයි (`PENDING` තැඹිලි, `DELIVERED` කොළ). |
| [`OrderDetailsAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/OrderDetailsAdapter.java) | `item_order_detail.xml` | නිශ්චිත ඇණවුමක අඩංගු එක් එක් භාණ්ඩයේ මිල හා ප්‍රමාණය බිල්පතේ පෙන්වයි. |
| [`SearchAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/SearchAdapter.java) | `item_product_search.xml` | Search තිරයේ සොයන වචනයට අදාළව ක්ෂණිකව භාණ්ඩ ලැයිස්තුව යාවත්කාලීන කරයි. |
| [`ProductImageAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/ProductImageAdapter.java) | `item_product_image_zoom.xml` | `ViewPager2` හරහා පින්තූර slider එක ක්‍රියාත්මක කරයි. ඇඟිලි දෙකෙන් Zoom කිරීමට `PhotoView` භාවිතා කරයි. |

---

### 5. API සහ Networking පැකේජය (`com.nexora.elegance.api`)

#### [`RetrofitClient.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/api/RetrofitClient.java)
* **තාක්ෂණික රටාව (Pattern):** **Singleton Pattern** (මුළු ඇප් එකටම එක instance එකක් පමණක් සෑදේ).
* **Base URL:** `https://maps.googleapis.com/maps/api/`
* **විස්තර:** `OkHttpClient` සමඟ `HttpLoggingInterceptor` යොදාගෙන HTTP ඉල්ලීම් හා ප්‍රතිචාර Logcat එකේ debug කිරීමට සකසා ඇති අතර, `GsonConverterFactory` මඟින් JSON දත්ත ස්වයංක්‍රීයව Java Objects බවට හරවයි.

#### [`DirectionsService.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/api/DirectionsService.java)
* **වර්ගය:** Retrofit Interface එකකි.
* **ක්‍රමය:**
  ```java
  @GET("directions/json")
  Call<DirectionsResponse> getDirections(
      @Query("origin") String origin,
      @Query("destination") String destination,
      @Query("mode") String mode,
      @Query("key") String apiKey
  );
  ```

---

### 6. Receivers පැකේජය (`com.nexora.elegance.receivers`)

#### [`NotificationReceiver.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/receivers/NotificationReceiver.java)
* `BroadcastReceiver` එකකි. පද්ධතියෙන් එන notification broadcast ලබාගෙන `NotificationHelper` හරහා පරිශීලකයාට පණිවිඩය පෙන්වයි.

#### [`NotificationActionReceiver.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/receivers/NotificationActionReceiver.java)
* Notification එකක් මත ඇති "Mark as Read" වැනි බොත්තමක් එබූ විට, අදාළ `notificationId` එක ලබාගෙන `NotificationManager.cancel()` මඟින් එම notification එක ඉවත් කරයි.

---

### 7. Services පැකේජය (`com.nexora.elegance.services`)

#### [`MyFirebaseMessagingService.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/services/MyFirebaseMessagingService.java)
* **කාර්යභාරය:** Firebase Cloud Messaging (FCM) Push Notifications පාලනය කිරීම.
* **ප්‍රධාන ක්‍රම:**
  * `onNewToken()`: දුරකථනය සඳහා අලුත් Firebase Token එකක් ලැබුණු විට ක්‍රියාත්මක වේ.
  * `onMessageReceived()`: Server එකෙන් push notification එකක් ආ විට එය Notification tray එකේ පෙන්වීම සහ `LocalBroadcast` මඟින් දැනට විවෘතව ඇති screen එක ක්ෂණිකව refresh කිරීම.

---

### 8. Workers පැකේජය (`com.nexora.elegance.workers`)

#### [`BackgroundSyncWorker.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/workers/BackgroundSyncWorker.java)
* **තාක්ෂණය:** **Android Jetpack WorkManager** (`Worker` class එක extend කරයි).
* **කාර්යය:** ඇප් එක වසා දමා තිබුණද, පසුබිමේ ක්‍රියාත්මක වෙමින් Firestore එක පරීක්ෂා කර ඇණවුම්වල තත්ත්වය (`status`) වෙනස් වී ඇත්නම් (උදා: `PENDING` සිට `SHIPPED` දක්වා), දුරකථනයට Notification එකක් නිකුත් කිරීම.

---

### 9. Utilities පැකේජය (`com.nexora.elegance.utils`)

| ගොනුව | කාර්යභාරය |
| :--- | :--- |
| [`NotificationHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/NotificationHelper.java) | Android 8.0+ සඳහා Notification Channels (`EleganceChannel`, `EleganceGeneral`) සාදයි. Android 12+ ආරක්ෂාවට `PendingIntent.FLAG_IMMUTABLE` භාවිතා කරයි. |
| [`NetworkUtils.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/NetworkUtils.java) | `ConnectivityManager` පරීක්ෂා කර දුරකථනයට සක්‍රීය අන්තර්ජාල සම්බන්ධතාවයක් තිබේදැයි බලයි. |
| [`PolylineDecoder.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/PolylineDecoder.java) | Google Maps Directions API එකෙන් ලැබෙන සංකේතාත්මක (Encoded String) දත්ත විකේතනය කර (Decode) සිතියම මත ඇඳිය හැකි `LatLng` ලක්ෂ්‍ය ලැයිස්තුවක් බවට පත් කරයි. |
| [`AnimationHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/AnimationHelper.java) | බොත්තම් එබීමේදී සහ තිර මාරුවීමේදී ලස්සන animations (Fade, Scale bounce) එක්කරයි. |

---

### 10. UI පැකේජය (`com.nexora.elegance.ui`)

#### A. පිවිසුම සහ ලියාපදිංචිය (Authentication)
* **[`LoginActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/auth/LoginActivity.java):**
  * Firebase Email/Password ලොගින් වීම.
  * Input වල ඇති අනවශ්‍ය හිස්තැන් ඉවත් කිරීමට `.trim()` භාවිතා කරයි (`INVALID_LOGIN_CREDENTIALS` වැළැක්වීමට).
  * **Google Sign-In:** Google ගිණුම තෝරාගෙන ID Token එක ලබාගෙන Firebase Auth සමඟ සම්බන්ධ කරයි.
  * සාර්ථක වූ විට Firestore හි ඇති user profile කියවා `SessionManager` තුළ session එක තබයි.
* **[`RegisterActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/auth/RegisterActivity.java):**
  * පෝරමයේ දත්ත නිවැරදිදැයි පරීක්ෂා කරයි (අකුරු 8 ක මුරපදය, මුරපද දෙක සමානදැයි බැලීම, Terms පිළිගැනීම).
  * `mAuth.createUserWithEmailAndPassword()` මඟින් ගිණුම සාදා Firestore `users` collection එකේ profile එක තැන්පත් කරයි.

#### B. ආරම්භය සහ ජාල සම්බන්ධතාවය (Splash & Network)
* **[`SplashActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/splash/SplashActivity.java):** ඇප් එක විවෘත කළ විගස ලෝගෝව පෙන්වයි. ඉන්ටර්නෙට් නැත්නම් `NoInternetActivity` එකට යවයි. ලොග් වී ඇත්නම් කෙලින්ම `MainActivity` එකටත්, නැත්නම් `LoginActivity` එකටත් යවයි.
* **[`NoInternetActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/splash/NoInternetActivity.java):** ඉන්ටර්නෙට් නැති විට "Retry" බොත්තමක් සහිත තිරය පෙන්වයි.

#### C. භාණ්ඩ තේරීම සහ විස්තර (Shopping Catalog)
* **[`HomeFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/home/HomeFragment.java):** මුල් පිටුවයි. Banners, Categories, සහ තීරු 2ක Grid එකකින් භාණ්ඩ පෙන්වයි. Firestore Real-time Snapshot listeners භාවිතා කරයි.
* **[`SearchFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/search/SearchFragment.java):** නම ටයිප් කරන විට ක්ෂණිකව භාණ්ඩ සොයාදෙයි. මිල අනුව අඩු/වැඩි filter කළ හැක.
* **[`CategoryActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/product/CategoryActivity.java):** තෝරාගත් ප්‍රවර්ගයකට (උදා: Shoes, Watches) අදාළ සියලු භාණ්ඩ පෙන්වයි.
* **[`ProductDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/product/ProductDetailsActivity.java):** භාණ්ඩයේ පින්තූර ස්ලයිඩරය, විස්තරය, පාට (Color) සහ ප්‍රමාණය (Size) තේරීම. තෝරන පාට/ප්‍රමාණය අනුව stock එක real-time පෙන්වයි. "Add to Cart" සහ "Buy Now" බොත්තම් අඩංගුය.

#### D. කරත්තය සහ ගෙවීම් (Cart & Checkout)
* **[`CartFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/CartFragment.java):** කරත්තයේ ඇති භාණ්ඩ, ප්‍රමාණ වෙනස් කිරීම, සහ මුළු මුදල ගණනය කිරීම.
* **[`AddToCartBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/AddToCartBottomSheet.java):** භාණ්ඩයක් මත ක්ලික් කළ විට පහළින් උඩට මතුවන Dialog එකක් මඟින් Size, Color, Quantity තෝරා ක්ෂණිකව Cart එකට දැමීම.
* **[`CheckoutActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutActivity.java):**
  * ලිපිනය තහවුරු කිරීම.
  * **PayHere SDK සම්බන්ධතාවය:** PayHere ගෙවීම් ආකෘතිය සකසා `PHMainActivity` ආරම්භ කරයි. ගෙවීම සාර්ථක වූ පසු Firestore එකේ `orders` ලේඛනය සාදා, Cart එක හිස්කර, `OrderDetailsActivity` වෙත යොමු කරයි.
* **[`CheckoutAddressBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutAddressBottomSheet.java):** Checkout තිරයෙන් ඉවත් නොවී භාණ්ඩ එවීමට අවශ්‍ය ලිපිනය වෙනස් කිරීමට පහසුකම් සලසයි.

#### E. ඇණවුම් සහ බිල්පත් (Orders & Invoices)
* **[`OrderHistoryFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderHistoryFragment.java):** පරිශීලකයා විසින් මෙතෙක් සිදුකළ සියලුම ඇණවුම් ලැයිස්තුව පෙන්වයි.
* **[`OrderDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderDetailsActivity.java):**
  * ඇණවුමක සවිස්තරාත්මක තොරතුරු පෙන්වයි.
  * **ස්වදේශීය PDF බිල්පත් සෑදීම:** Android හි ඇති `android.graphics.pdf.PdfDocument`, `Canvas`, සහ `Paint` යොදාගෙන පිටස්තර libraries රහිතවම ලස්සන PDF ඉන්වොයිසියක් සාදා දුරකථනයේ Downloads ෆෝල්ඩරයට Save කරයි.
* **[`AddReviewBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/AddReviewBottomSheet.java):** ඇණවුම ලැබුණු පසු තරු ලකුණු (RatingBar) සහ අදහස් පළකිරීමට ඉඩ සලසයි.

#### F. පරිශීලක පැතිකඩ සහ පැතුම් ලැයිස්තුව (Profile & Wishlist)
* **[`ProfileFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileFragment.java):** පින්තූරය, නම, ඊමේල්, Dark Mode switch එක සහ Logout බොත්තම.
* **[`ProfileUpdateActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileUpdateActivity.java):** කැමරාවෙන් හෝ ගැලරියෙන් පින්තූරයක් ගැනීම (`FileProvider`), බැංකු විස්තර සහ ලිපිනය සංස්කරණය කර Firestore වෙත යැවීම.
* **[`WishlistFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/wishlist/WishlistFragment.java):** කැමති බව සලකුණු කළ (Heart icon) භාණ්ඩ ලැයිස්තුව.

#### G. සිතියම් සහ ස්ථාන සෙවීම (Maps & Location)
* **[`MapActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/map/MapActivity.java) & [`MapFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/map/MapFragment.java):**
  * `GoogleMap` සහ `FusedLocationProviderClient` මඟින් පරිශීලකයාගේ සැබෑ GPS ස්ථානය ලබාගැනීම.
  * Elegance ශාඛාවලට මාර්ගය (Directions API) සොයා, සිතියම මත නිල් පාට ඉරකින් (Polyline) මාර්ගය ඇඳීම.
  * ගමන් කිරීමට ගතවන කාලය (Duration) සහ දුර (Distance) පෙන්වීම.

#### H. දෘඩාංග සංවේදක සහ උපකාරක සේවා (Hardware Sensors & Support)
* **[`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java):**
  * `SensorEventListener` ක්‍රියාත්මක කරයි.
  * **Proximity Sensor (`Sensor.TYPE_PROXIMITY`):** දුරකථනය කන අසලට හෝ අත ළඟට ගත් විට හඳුනාගෙන දුරකථනය කම්පනය (`Vibrator.vibrate()`) කර තිරයේ තත්ත්වය පෙන්වයි.
  * ඇමතුම් පහසුකම: පාරිභෝගික සේවා අංකයට කතා කිරීමට `Intent.ACTION_DIAL` මඟින් Phone Dialer එක විවෘත කරයි.

#### I. පරිපාලන පුවරුව (Admin)
* **[`AdminFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/admin/AdminFragment.java):**
  * `"seller"` හෝ `"admin"` role එක ඇති අයට පමණක් ප්‍රවේශ විය හැක.
  * අලුත් භාණ්ඩ (Products) ඇතුළත් කර කෙලින්ම Firestore දත්ත සමුදායට එක්කිරීමේ පහසුකම.

---

## 💡 ප්‍රධාන ඇල්ගොරිතම සහ තාක්ෂණික විශේෂතා (Algorithms & Core Logic)

### 1. Google Polyline Decoding ඇල්ගොරිතමය ([`PolylineDecoder.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/PolylineDecoder.java))
* **ඇයි මේක විශේෂ?** Google Directions API මඟින් සිතියමේ ලක්ෂ්‍ය දහස් ගණනක් එවන්නේ අකුරු පෙළක් (Encoded String) ලෙසය. එමඟින් අන්තර්ජාල දත්ත භාවිතය 90% කින් පමණ අඩුවේ.
* **ක්‍රියාකාරීත්වය:** එක් එක් අකුරෙන් ASCII 63 අඩුකර, bitwise shift (`<< 5`) මඟින් ඛණ්ඩාංක (Latitude/Longitude) ගණනය කර `1e5` න් බෙදා සැබෑ GPS පිහිටුම් ලබාගනී.

### 2. Dual Storage (ද්විත්ව දත්ත ගබඩා ක්‍රමය)
* **SQLite:** නොබැඳිව (Offline) ක්‍රියාත්මක වන විට කරත්තයේ දත්ත වේගවත්ව තබාගැනීමට.
* **Cloud Firestore:** විවිධ උපාංග අතර දත්ත හුවමාරුවට සහ Cloud එකේ ස්ථිරව තැන්පත් කිරීමට.

### 3. Native PDF Engine (බිල්පත් සෑදීම)
* පිටස්තර බර ලයිබ්‍රරි (iText ආදී) වෙනුවට Android SDK එකේම ඇති `android.graphics.pdf.PdfDocument` සහ `Canvas` මඟින් රේඛා, අකුරු, සහ වගු ඇඳ A4 ප්‍රමාණයේ PDF බිල්පතක් සකසයි.

---

## 🎯 Viva විභාගයේදී අසන ප්‍රධාන ප්‍රශ්න 25 සහ පිළිතුරු (Top 25 Viva Q&A)

### 1. මූලික Android සහ Architecture ප්‍රශ්න
1. **ප්‍රශ්නය: `findViewById()` වෙනුවට `ViewBinding` භාවිතා කළේ ඇයි?**  
   *පිළිතුර:* ViewBinding මඟින් compile-time වලදීම View references ලබාදේ. එමඟින් NullPointerException සහ ClassCastException හටගැනීම 100% ක් වළක්වා කේතය පිරිසිදු කරයි.
2. **ප්‍රශ්නය: Adapter වල ViewHolder Pattern එකේ කාර්යය කුමක්ද?**  
   *පිළිතුර:* ලැයිස්තුවක් scroll කරන විට එක් එක් row එක සඳහා නැවත නැවත `findViewById()` කැඳවීම ප්‍රොසෙසරයට බරකි. ViewHolder මඟින් views කලින්ම මතකයේ තබාගෙන (Cache) නැවත භාවිතයට (Recycle) ඉඩ සලසයි.
3. **ප්‍රශ්නය: Activity එකක් සහ Fragment එකක් අතර වෙනස කුමක්ද?**  
   *පිළිතුර:* Activity යනු ස්වාධීන තිරයකි (Full Screen Window). Fragment යනු Activity එකක් තුළ රඳවා තැබිය හැකි, නැවත භාවිත කළ හැකි කොටසකි (Modular UI component).
4. **ප්‍රශ්නය: `SessionManager` ක්‍රියාත්මක වන්නේ කෙසේද?**  
   *පිළිතුර:* Android හි ඇති `SharedPreferences` ගොනුවේ (`/data/data/com.nexora.elegance/shared_prefs`) පරිශීලකයාගේ login තත්ත්වය boolean අගයක් ලෙස සුරකියි.
5. **ප්‍රශ්නය: Models වලට `Serializable` දමා ඇත්තේ ඇයි?**  
   *පිළිතුර:* `Order` වැනි සංකීර්ණ Java Object එකක් Intent එකක් හරහා තවත් Activity එකකට යැවීමට නම් එය byte stream එකක් බවට හැරවිය යුතුය. ඒ සඳහා `Serializable` භාවිතා කරයි.

### 2. Firebase සහ Cloud ප්‍රශ්න
6. **ප්‍රශ්නය: Firestore සහ Realtime Database අතර වෙනස කුමක්ද?**  
   *පිළිතුර:* Firestore යනු Collections සහ Documents මත පදනම් වූ NoSQL ඩේටාබේස් එකකි. එය Realtime Database එකේ ඇති විශාල JSON ගසට වඩා පහසුවෙන් queries ලිවීමට සහ scale කිරීමට හැකියාව ලබාදේ.
7. **ප්‍රශ්නය: `MainActivity` හි ඇති `ListenerRegistration` වැදගත් වන්නේ ඇයි?**  
   *පිළිතුර:* Firestore snapshot listeners ඇප් එක වසන විට (`onDestroy`) `listener.remove()` කර ඉවත් කළ යුතුය. එසේ නොකළහොත් Memory Leak හටගෙන බැටරිය සහ ඩේටා නිකරුණේ වැයවේ.
8. **ප්‍රශ්නය: Google Sign-In ක්‍රියාත්මක වන්නේ කෙසේද?**  
   *පිළිතුර:* Google Play Services හරහා පරිශීලකයා ගිණුම තෝරාගත් පසු ලැබෙන Google ID Token එක `GoogleAuthProvider.getCredential()` වෙත ලබාදී Firebase Auth මඟින් ලොගින් කරවයි.

### 3. දත්ත සමුදාය සහ Networking ප්‍රශ්න
9. **ප්‍රශ්නය: `SQLiteOpenHelper` හි `onCreate` සහ `onUpgrade` ක්‍රියාත්මක වන්නේ කවදාද?**  
   *පිළිතුර:* ඩේටාබේස් එක මුල්වරට නිර්මාණය වන විට `onCreate()` ක්‍රියාත්මක වේ. ඩේටාබේස් එකේ Version අංකය වැඩි කළ විට පැරණි tables update කිරීමට `onUpgrade()` ක්‍රියාත්මක වේ.
10. **ප්‍රශ්නය: Retrofit භාවිතා කිරීමේ වාසිය කුමක්ද?**  
    *පිළිතුර:* Retrofit යනු Type-safe HTTP ලයිබ්‍රරියකි. එය background thread එකක ක්‍රියාත්මක වන අතර Gson සමඟ එකතු වී API එකෙන් එන JSON දත්ත කෙලින්ම Java Objects බවට හරවයි.
11. **ප්‍රශ්නය: `RetrofitClient` හි Singleton Pattern භාවිතා කළේ ඇයි?**  
    *පිළිතුර:* සෑම HTTP ඉල්ලීමකටම අලුතින් Retrofit instance සෑදීමෙන් මතකය අපතේ යයි. මුළු ඇප් එකටම එක instance එකක් පමණක් තබාගැනීමට Singleton යොදා ගැනේ.

### 4. Background Services සහ Notifications ප්‍රශ්න
12. **ප්‍රශ්නය: Background sync සඳහා `WorkManager` තෝරාගත්තේ ඇයි?**  
    *පිළිතුර:* `WorkManager` යනු බැටරිය සුරකින, ඇප් එක වැසී තිබුණද හෝ දුරකථනය Restart වුවද නියමිත කාර්යය අනිවාර්යයෙන්ම ඉටුකරන නවීනතම Android Jetpack background විසඳුමයි.
13. **ප්‍රශ්නය: Notification Channel යනු කුමක්ද?**  
    *පිළිතුර:* Android 8.0 (API 26) සිට හඳුන්වා දුන් ක්‍රමයකි. පරිශීලකයාට තමන්ට අවශ්‍ය notification වර්ග පමණක් තෝරාගැනීමට (ශබ්ද, කම්පන) හැකියාව ලබාදේ.
14. **ප්‍රශ්නය: `PendingIntent` වල `FLAG_IMMUTABLE` යනු කුමක්ද?**  
    *පිළිතුර:* Android 12 (API 31) සිට අනිවාර්ය කර ඇති ආරක්ෂක ක්‍රමයකි. පිටස්තර ඇප් එකකට අපගේ notification intent එක වෙනස් කිරීමට නොහැකි වන සේ එය අගුළු ලෑමයි.

### 5. දෘඩාංග සංවේදක සහ ගෙවීම් ප්‍රශ්න
15. **ප්‍රශ්නය: `SupportFragment` හි Proximity Sensor එක ක්‍රියා කරන්නේ කෙසේද?**  
    *පිළිතුර:* දුරකථනය කන අසලට ගත් විට sensor අගය උපරිම සීමාවට වඩා අඩු වේ (`distance < maxRange`). එවිට `Vibrator` මඟින් දුරකථනය කම්පනය කරවයි.
16. **ප්‍රශ්නය: සිතියම් සඳහා `FusedLocationProviderClient` යොදාගත්තේ ඇයි?**  
    *පිළිතුර:* GPS, Wi-Fi සහ Cell towers එකතු කර ඉතා වේගයෙන් සහ අවම බැටරි භාවිතයකින් නිවැරදිම ස්ථානය ලබාදෙන නිසාය.
17. **ප්‍රශ්නය: PayHere ගෙවීම් ආරක්ෂිත වන්නේ කෙසේද?**  
    *පිළිතුර:* පරිශීලකයාගේ ක්‍රෙඩිට් කාඩ්පත් තොරතුරු අපගේ ඇප් එකේ ගබඩා නොවේ. සියලුම ගෙවීම් කටයුතු PayHere හි ආරක්ෂිත SDK තිරය මත සිදුවී ප්‍රතිඵලය පමණක් ඇප් එකට ලැබේ.
18. **ප්‍රශ්නය: `ProfileUpdateActivity` හි `FileProvider` අවශ්‍ය වන්නේ ඇයි?**  
    *පිළිතුර:* Android 7.0 සිට සෘජු `file://` URIs වෙනත් ඇප් (කැමරාව) සමඟ බෙදාගැනීම තහනම් කර ඇත (`FileUriExposedException`). ඒ වෙනුවට ආරක්ෂිත `content://` URI එකක් සෑදීමට `FileProvider` යොදාගනී.
19. **ප්‍රශ්නය: Login වීමේදී පැමිණි `INVALID_LOGIN_CREDENTIALS` ගැටලුව විසඳුවේ කෙසේද?**  
    *පිළිතුර:* පරිශීලකයා ඊමේල් හෝ මුරපදය ඇතුළත් කිරීමේදී නොදැනුවත්වම අගට හෝ මුලට හිස්තැන් (whitespace) එකතු වීම නිසාය. Input වලට `.trim()` යෙදීමෙන් එය නිරාකරණය කරන ලදී.
20. **ප්‍රශ්නය: මෙම ව්‍යාපෘතිය ඉදිරියට වැඩිදියුණු කරන්නේ කෙසේද?**  
    *පිළිතුර:* Java වෙනුවට Kotlin සහ Jetpack Compose භාවිතය, MVC වෙනුවට MVVM Architecture එකට මාරුවීම, SQLite වෙනුවට Room DB යෙදීම, සහ ඇඳුම් ඇඟලා බැලීමට Augmented Reality (AR) එකතු කිරීම.

---

## 📽️ විභාග Presentation එක සඳහා Slides 10 ක සැකිල්ල (Slide Deck Plan)

1. **Slide 1:** ව්‍යාපෘතියේ නම, කණ්ඩායමේ විස්තර, සහ Elegance App එකේ අරමුණ.
2. **Slide 2:** පද්ධති ගෘහ නිර්මාණ ශිල්පය (System Architecture - MVC, Firebase, SQLite, Retrofit).
3. **Slide 3:** Authentication (Firebase Email/Password සහ Google Sign-In OAuth 2.0).
4. **Slide 4:** Product Catalog සහ Real-time Stock සහිත Dynamic Variant Selectors (Size & Color).
5. **Slide 5:** Offline Caching සහ Dual-storage (SQLite DatabaseHelper vs Cloud Firestore).
6. **Slide 6:** Checkout ක්‍රියාවලිය සහ PayHere Payment Gateway SDK Integration.
7. **Slide 7:** Google Maps, Location Tracking සහ Polyline Decoding ඇල්ගොරිතමය.
8. **Slide 8:** දෘඩාංග සංවේදක (Proximity Sensor) සහ ස්වදේශීය PDF බිල්පත් සෑදීම.
9. **Slide 9:** Jetpack WorkManager Background Sync සහ Firebase Push Notifications.
10. **Slide 10:** නිගමනය (Conclusion) සහ අනාගත වැඩිදියුණු කිරීම් (Future Work).
