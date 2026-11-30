# 🎓 Elegance Mobile App — Complete Java Codebase Viva & Presentation Guide

---

## 📌 Executive Summary

**Project Name:** Elegance Mobile App  
**Platform:** Android Native (Java 8, Android SDK 34, minSdk 24)  
**Domain:** Fashion & Lifestyle E-Commerce with Geolocation & Hardware Sensor Integration  
**Architecture:** Model-View-Controller (MVC) / Component-Based Android Architecture with Jetpack ViewBinding  
**Key Integrations:** Firebase Suite (Auth, Firestore, FCM, Analytics), Google Maps SDK & Directions API, PayHere Payment Gateway SDK, Android Jetpack WorkManager, SQLite (`SQLiteOpenHelper`), SharedPreferences, Retrofit 2 + Gson, Glide, Hardware Proximity Sensor & Haptics.

---

## 🏛️ System Architecture Blueprint

```mermaid
graph TD
    subgraph UI_Layer ["UI Layer (View / Controller)"]
        Activities["Activities: Splash, Login, Register, Main, ProductDetails, Checkout, Map, OrderDetails, ProfileUpdate"]
        Fragments["Fragments: Home, Search, Cart, Wishlist, Profile, Orders, Support, Admin"]
        BottomSheets["BottomSheets: AddToCart, CheckoutAddress, AddReview"]
        Adapters["RecyclerView Adapters: Product, Category, Cart, Checkout, Order, Search, Image"]
    end

    subgraph Domain_Data ["Data & Domain Layer"]
        Models["POJO Models: UserModel, Product, CartItem, Order, Category, Review, DirectionsResponse"]
        SQLite["Local SQLite Database: DatabaseHelper (cart, users)"]
        Prefs["Session & Preferences: SessionManager (Login status, role, email)"]
    end

    subgraph Remote_Cloud ["Remote & Cloud Services"]
        FirebaseAuth["Firebase Auth (Email/Password & Google Sign-In)"]
        Firestore["Cloud Firestore (Real-time NoSQL Collections)"]
        Retrofit["Retrofit 2 HTTP Client (Google Directions API)"]
        PayHere["PayHere Payment Gateway SDK"]
        FCM["Firebase Cloud Messaging (FCM Push Service)"]
    end

    subgraph System_Background ["System & Background Services"]
        WorkManager["Jetpack WorkManager (BackgroundSyncWorker)"]
        Sensors["Hardware Sensors (SensorManager, TYPE_PROXIMITY, Vibrator)"]
        Receivers["BroadcastReceivers (NotificationReceiver, NotificationActionReceiver)"]
        PDF["Native PDF Engine (PdfDocument, Canvas, Paint)"]
    end

    Activities --> Domain_Data
    Fragments --> Domain_Data
    Adapters --> Domain_Data
    Activities --> Remote_Cloud
    Fragments --> Remote_Cloud
    UI_Layer --> System_Background
    Remote_Cloud --> Domain_Data
```

---

## 📦 Package-by-Package Deep Dive (All 51 Java Files)

---

### 1. Root Package (`com.nexora.elegance`)

#### [`MainActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/MainActivity.java)
* **Role:** The application coordinator and post-login navigation hub.
* **Core Responsibilities:**
  * Coordinates the left `DrawerLayout` navigation menu and custom bottom navigation bar.
  * Manages dynamic Fragment switching (`loadFragment`) into the container.
  * Registers real-time Firestore snapshot listeners (`ListenerRegistration`) on the user's cart and wishlist to dynamically update badge counter icons.
  * Enforces user role permissions (e.g., toggles admin menu access if `userRole.equals("seller")`).
  * Enforces night/dark mode using `AppCompatDelegate.setDefaultNightMode()`.
  * Enqueues `BackgroundSyncWorker` via Android Jetpack `WorkManager`.
* **Examiner Talking Point:** *"Why use `replace()` instead of `add()` when swapping fragments in `MainActivity`?"*  
  *Answer:* `replace()` prevents overlapping fragments in the container and cleans up the visual tree, optimizing memory consumption.

---

### 2. Models Package (`com.nexora.elegance.models`)
*Plain Old Java Objects (POJOs) implementing encapsulation (private fields with public getters/setters) and `Serializable` for intent passing.*

| File | Purpose & Data Fields |
| :--- | :--- |
| [`UserModel.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/UserModel.java) | User identity entity (`uid`, `name`, `email`, `role`, `phone`, `address`, `city`, `district`, `province`, `postalCode`, `profileImageUrl`, `bankDetails`). |
| [`Product.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Product.java) | E-commerce product catalog entity (`id`, `name`, `description`, `price`, `oldPrice`, `category`, `stock`, `imageUrl`, `galleryImages`, `colors`, `sizes`). Includes nested static classes `VariantColor` and `VariantSize`. |
| [`CartItem.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/CartItem.java) | Cart line-item entity (`cartId`, `productId`, `productName`, `unitPrice`, `quantity`, `selectedColor`, `selectedSize`, `imageUrl`). Calculates subtotal (`unitPrice * quantity`). |
| [`Order.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Order.java) | Purchase order snapshot (`orderId`, `userId`, `items`, `totalAmount`, `shippingAddress`, `orderDate`, `status`, `paymentMethod`, `trackingNumber`). Implements `Serializable`. |
| [`Category.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Category.java) | Product taxonomy category (`id`, `name`, `iconUrl`, `itemCount`). |
| [`Review.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Review.java) | Product customer feedback (`reviewId`, `productId`, `userId`, `userName`, `rating`, `comment`, `timestamp`). |
| [`DirectionsResponse.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/DirectionsResponse.java) | Google Directions API response POJO hierarchy (`routes`, `legs`, `steps`, `overview_polyline`, `distance`, `duration`) parsed automatically by Gson. |

---

### 3. Data & Storage Package (`com.nexora.elegance.data`)

#### [`DatabaseHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/DatabaseHelper.java)
* **Role:** Local SQLite persistence manager extending `SQLiteOpenHelper`.
* **Database Name & Version:** `Elegance.db`, Version 1.
* **Tables Created:**
  1. `TABLE_USERS`: Columns `id`, `name`, `email`, `password`, `role`.
  2. `TABLE_CART`: Columns `product_id`, `quantity`.
* **Examiner Talking Point:** *"Why do you have SQLite if you already use Firebase Firestore?"*  
  *Answer:* SQLite provides **offline-first caching** and fast local cart operations that do not require network roundtrips, while Firestore provides cloud synchronization across devices.

#### [`SessionManager.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/SessionManager.java)
* **Role:** SharedPreferences session state controller.
* **Stored Keys:** `isLoggedIn` (boolean), `userEmail` (String), `userRole` (String).
* **Methods:** `setLogin()`, `isLoggedIn()`, `getUserEmail()`, `getUserRole()`, `logout()`.

#### [`LocationDataProvider.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/data/LocationDataProvider.java)
* **Role:** Geolocation and administrative data provider.
* **Functionality:** Supplies structured geographical arrays (Districts, Cities, Provinces of Sri Lanka) to populate cascading spinners in checkout and profile screens, and store location coordinates.

---

### 4. Adapters Package (`com.nexora.elegance.adapters`)
*All adapters implement `RecyclerView.Adapter<VH>` utilizing the ViewHolder pattern to recycle view instances and avoid repetitive `findViewById` calls.*

| Adapter | Target View & Layout | Key Implementation Detail |
| :--- | :--- | :--- |
| [`ProductAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/ProductAdapter.java) | `item_product.xml` | Loads thumbnail via Glide with disk caching; binds price, discount badge; triggers wishlist toggle listener and product click listener. |
| [`CategoryAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CategoryAdapter.java) | `item_category.xml` | Renders horizontal category chips/cards; triggers filtering callback on select. |
| [`CartAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CartAdapter.java) | `item_cart_product.xml` | Handles inline quantity increment/decrement (`+` / `-`) and item removal; triggers parent fragment subtotal recomputation. |
| [`CheckoutAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/CheckoutAdapter.java) | `item_checkout_product.xml` | Read-only compact summary of line items, quantities, and item totals for order verification. |
| [`OrderAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/OrderAdapter.java) | `item_order.xml` | Renders order history cards with dynamic status color badges (`PENDING` orange, `SHIPPED` blue, `DELIVERED` green). |
| [`OrderDetailsAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/OrderDetailsAdapter.java) | `item_order_detail.xml` | Displays breakdown of each product within a historical order invoice. |
| [`SearchAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/SearchAdapter.java) | `item_product_search.xml` | Optimized for search results grid; supports fast dataset swaps as search queries change. |
| [`ProductImageAdapter.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/adapters/ProductImageAdapter.java) | `item_product_image_zoom.xml` | Backs the `ViewPager2` in product details; integrates `PhotoView` for touch pinch-to-zoom gestures. |

---

### 5. API & Networking Package (`com.nexora.elegance.api`)

#### [`RetrofitClient.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/api/RetrofitClient.java)
* **Pattern:** **Singleton Pattern**.
* **Base URL:** `https://maps.googleapis.com/maps/api/`
* **Network Stack:**
  * Uses `OkHttpClient` configured with `HttpLoggingInterceptor` set to `Level.BODY` for debugging HTTP traffic in Logcat.
  * Adds `GsonConverterFactory.create()` to automatically deserialize incoming JSON responses into Java POJOs.

#### [`DirectionsService.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/api/DirectionsService.java)
* **Type:** Java Interface representing HTTP endpoints.
* **Method:**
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

### 6. Receivers Package (`com.nexora.elegance.receivers`)

#### [`NotificationReceiver.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/receivers/NotificationReceiver.java)
* **Role:** Extends `BroadcastReceiver`.
* **Responsibility:** Catches broadcast alarms or scheduled intents, extracts `title` and `message` extras, and invokes `NotificationHelper.showNotification()`.

#### [`NotificationActionReceiver.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/receivers/NotificationActionReceiver.java)
* **Role:** Extends `BroadcastReceiver`.
* **Action:** `com.nexora.elegance.ACTION_MARK_AS_READ`.
* **Responsibility:** Handles interactive notification action buttons (e.g., "Mark as Read") by extracting the `notification_id` and calling `NotificationManager.cancel(id)`.

---

### 7. Services Package (`com.nexora.elegance.services`)

#### [`MyFirebaseMessagingService.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/services/MyFirebaseMessagingService.java)
* **Role:** Extends `FirebaseMessagingService`.
* **Key Methods:**
  * `onNewToken(String token)`: Called whenever Firebase generates or rotates the device registration token.
  * `onMessageReceived(RemoteMessage remoteMessage)`: Handles both **Notification payloads** and **Data payloads**.
    * If `type == "category_sync"`: Dispatches a general catalog notification.
    * If `orderId != null`: Displays order status updates and dispatches an in-app `LocalBroadcast` (`com.nexora.elegance.ORDER_UPDATED`) to instantly refresh visible UI screens.

---

### 8. Background Workers Package (`com.nexora.elegance.workers`)

#### [`BackgroundSyncWorker.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/workers/BackgroundSyncWorker.java)
* **Role:** Extends `Worker` from **Android Jetpack WorkManager**.
* **Responsibility:** Executes periodic offline synchronization tasks in the background even if the app is closed.
* **Workflow:**
  1. Verifies if a user is authenticated (`FirebaseAuth.getInstance().getCurrentUser()`).
  2. Queries Firestore `orders` collection where `userId == uid`.
  3. Compares fetched order statuses against local SharedPreferences (`order_status_prefs`).
  4. If an order status has changed (e.g. `PENDING` -> `SHIPPED`), triggers a local notification: *"Your order #XYZ is now shipped."*
  5. Syncs the categories collection.
  6. Returns `Result.success()`.

---

### 9. Utilities Package (`com.nexora.elegance.utils`)

| File | Core Responsibility |
| :--- | :--- |
| [`NotificationHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/NotificationHelper.java) | Creates Android 8.0+ `NotificationChannel` (`EleganceChannel`, `EleganceGeneral`) with `IMPORTANCE_HIGH`; builds rich notifications with icons, sound, vibration, and `PendingIntent`s (supporting Android 12+ `FLAG_IMMUTABLE`). |
| [`NetworkUtils.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/NetworkUtils.java) | Queries `ConnectivityManager` and `NetworkCapabilities` (`NET_CAPABILITY_INTERNET`) to detect active internet connectivity. |
| [`PolylineDecoder.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/PolylineDecoder.java) | Implements Google's **Encoded Polyline Algorithm** to decompress lossy encoded string coordinates into a `List<LatLng>` for rendering routes on `GoogleMap`. |
| [`AnimationHelper.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/AnimationHelper.java) | Provides reusable view animations (fade-in, scale bounce with `OvershootInterpolator`, slide-ups). |

---

### 10. UI Package (`com.nexora.elegance.ui`)

#### A. Authentication
* **[`LoginActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/auth/LoginActivity.java):**
  * Supports standard Firebase Email/Password authentication.
  * Trims whitespace from user inputs (`.trim()`) to prevent `INVALID_LOGIN_CREDENTIALS` errors.
  * Implements **Google Sign-In** using `GoogleSignInClient` and `GoogleSignInOptions.DEFAULT_SIGN_IN`.
  * Exchanges Google ID Token for Firebase credential (`GoogleAuthProvider.getCredential()`).
  * On success, fetches user profile document from Firestore `users` collection and initializes `SessionManager`.
* **[`RegisterActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/auth/RegisterActivity.java):**
  * Enforces client-side validation: non-empty checks, minimum 8-character password, password matching, Terms & Conditions checkbox.
  * Invokes `mAuth.createUserWithEmailAndPassword()`.
  * Creates and commits a new [`UserModel`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/UserModel.java) to Firestore at `users/{uid}` with default role `"buyer"`.

#### B. Startup & Connectivity
* **[`SplashActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/splash/SplashActivity.java):**
  * Verifies network connectivity via `NetworkUtils`.
  * If offline, directs user to `NoInternetActivity`.
  * If online, checks `SessionManager.isLoggedIn()`; routes logged-in users directly to `MainActivity` and unauthenticated users to `LoginActivity`.
* **[`NoInternetActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/splash/NoInternetActivity.java):**
  * Displays a full-screen offline state with a "Retry" button that re-checks connection and restores navigation.

#### C. E-Commerce Shopping & Catalog
* **[`HomeFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/home/HomeFragment.java):**
  * Renders top banners, horizontal category list, and 2-column `GridLayoutManager` of products.
  * Real-time listeners on Firestore `products` and `categories` collections.
  * Supports instant wishlist toggling directly from the feed.
* **[`SearchFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/search/SearchFragment.java):**
  * Provides real-time filtering as the user types in the search bar.
  * Filter modal allowing sorting by Price (Low to High, High to Low) and Category.
* **[`CategoryActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/product/CategoryActivity.java):**
  * Displays all products belonging to a selected category passed via Intent extra.
* **[`ProductDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/product/ProductDetailsActivity.java):**
  * Full product showcase with a `ViewPager2` image slider and dot indicator.
  * Interactive Color & Size variant selectors that dynamically recalculate available stock.
  * Quantity selector with bounds checking (`1 <= qty <= stock`).
  * "Buy Now" directs straight to `CheckoutActivity`; "Add to Cart" commits to Firestore.

#### D. Shopping Cart & Checkout
* **[`CartFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/CartFragment.java):**
  * Lists cart items from `users/{uid}/cart` collection.
  * Dynamic subtotal, shipping, and grand total calculations.
  * Empty state handling when cart count is zero.
* **[`AddToCartBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/cart/AddToCartBottomSheet.java):**
  * A modal `BottomSheetDialogFragment` enabling rapid variant/quantity selection directly from catalog cards.
* **[`CheckoutActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutActivity.java):**
  * Displays delivery address summary and order items.
  * Integrates **PayHere Payment Gateway SDK**:
    * Builds `InitRequest` with amount, currency (LKR), customer info, and order ID.
    * Launches `PHMainActivity.class` via `startActivityForResult`.
    * In `onActivityResult`, verifies `PHResponse`: on success, saves order to Firestore `orders` collection, purges the user's cart, and redirects to `OrderDetailsActivity`.
* **[`CheckoutAddressBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/checkout/CheckoutAddressBottomSheet.java):**
  * Allows editing delivery address on the fly without leaving the checkout flow.

#### E. Orders & Reviews
* **[`OrderHistoryFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderHistoryFragment.java):**
  * Queries Firestore `orders` collection for current user sorted by `orderDate DESC`.
* **[`OrderDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderDetailsActivity.java):**
  * Displays comprehensive order receipt and status timeline.
  * **Native PDF Invoice Generation:** Uses `android.graphics.pdf.PdfDocument` and `Canvas` to draw a formatted invoice with tables, totals, and company header, saving the `.pdf` to local external storage.
* **[`AddReviewBottomSheet.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/AddReviewBottomSheet.java):**
  * Slide-up dialog with interactive `RatingBar` and comment box; writes to `reviews` collection.

#### F. Profile & Wishlist
* **[`ProfileFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileFragment.java):**
  * Shows profile picture, email, quick stats, dark mode toggle, and logout button.
* **[`ProfileUpdateActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/profile/ProfileUpdateActivity.java):**
  * Form for editing full name, phone, address, and bank payout information.
  * Camera and Gallery integration using `ActivityResultLauncher` and `FileProvider` to capture or select profile images.
* **[`WishlistFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/wishlist/WishlistFragment.java):**
  * Displays items saved to `users/{uid}/wishlist` with direct "Move to Cart" actions.

#### G. Maps & Geolocation
* **[`MapActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/map/MapActivity.java) & [`MapFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/map/MapFragment.java):**
  * Implements `OnMapReadyCallback`.
  * Integrates Google Play Services `FusedLocationProviderClient` to pinpoint the user's real-time coordinates.
  * Places custom styled store pins (e.g., Ratmalana and Kohuwala branches).
  * Calls `RetrofitClient` -> Google Directions API to fetch walking/driving routes.
  * Decodes routes with `PolylineDecoder` and renders colored route paths with distance and estimated travel time overlays.

#### H. Hardware Sensors & Support
* **[`SupportFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/support/SupportFragment.java):**
  * Implements `SensorEventListener`.
  * Registers `Sensor.TYPE_PROXIMITY` via `SensorManager`.
  * When a physical object or ear approaches the device sensor (`distance < maxRange`), triggers device haptics via `Vibrator` and updates the UI status.
  * Includes customer hotline calling via telephony `Intent.ACTION_DIAL`.

#### I. Administration
* **[`AdminFragment.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/admin/AdminFragment.java):**
  * Accessible exclusively to users whose `UserModel.getRole()` is `"seller"` or `"admin"`.
  * Allows creating, pricing, setting stock, and publishing new products directly to Firestore.

---

## 🔬 Core Technical Highlights (Key Algorithms & Logic)

### 1. Google Encoded Polyline Decoding Algorithm
Google Directions API returns navigation paths as an ASCII-encoded string rather than a massive array of floats, saving over 90% in network bandwidth. [`PolylineDecoder.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/utils/PolylineDecoder.java) decodes this:
1. Each character has ASCII value 63 subtracted.
2. 5-bit chunks are unpacked into an integer using bitwise operations (`result |= (b & 0x1f) << shift`).
3. Two's complement delta values are added to the running latitude/longitude counters.
4. Values are divided by `1e5` to reconstruct high-precision `LatLng` coordinates.

### 2. Dual Storage Strategy (Offline SQLite + Cloud Firestore)
* **SQLite (`DatabaseHelper`):** Handles immediate local cart operations, ensuring the app remains usable offline.
* **Firestore:** Provides asynchronous cloud synchronization, multi-device access, and administrative inventory sync.

### 3. Native PDF Receipt Generation
Instead of relying on heavy third-party PDF libraries, [`OrderDetailsActivity.java`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/ui/orders/OrderDetailsActivity.java) uses Android's native `android.graphics.pdf.PdfDocument`:
* Allocates a standard A4 page (`595 x 842` points).
* Uses `Canvas` and `Paint` typography to draw the company logo, order metadata, line items table, and total calculations.
* Flushes the document to a `FileOutputStream` in the device's external downloads directory.

---

## 📑 10-Slide Viva Presentation Structure

| Slide | Title | Key Talking Points |
| :---: | :--- | :--- |
| **1** | **Project Overview & Objectives** | Elegance: Modern native Android e-commerce app; solves catalog discovery, secure payment, routing, and real-time order tracking. |
| **2** | **Architecture & Tech Stack** | MVC architecture, ViewBinding, Firebase (Auth + Firestore + FCM), Retrofit, SQLite, Jetpack WorkManager. |
| **3** | **Authentication & Security Flow** | Dual login: Firebase Email/Password & Google Sign-In OAuth 2.0; Role-Based Access Control (`buyer` vs `seller`). |
| **4** | **Product Catalog & Dynamic Variants** | Staggered grid layouts, category filtering, real-time stock-aware Color & Size selectors. |
| **5** | **Offline Caching & Data Persistence** | SQLite (`DatabaseHelper`) for offline cart caching; Cloud Firestore for cross-device cloud persistence. |
| **6** | **Checkout & PayHere Payment Gateway** | `PHMainActivity` integration, request initialization, hash validation, order commitment, and cart auto-flush. |
| **7** | **Google Maps & Directions API** | GPS tracking via `FusedLocationProviderClient`, Retrofit API routing, custom polyline decoding algorithm. |
| **8** | **Hardware Sensor & Telephony Integration** | `Sensor.TYPE_PROXIMITY` monitoring, `Vibrator` haptics feedback, telephony dialer intent. |
| **9** | **Background Sync & Notifications** | `WorkManager` periodic background worker, Firebase Cloud Messaging (FCM), native PDF invoice generator. |
| **10** | **Conclusion & Future Enhancements** | Key takeaways, Clean Architecture / MVVM transition, AR virtual try-on, automated test coverage. |

---

## ❓ Top 25 Viva Questions & Model Answers

### Android Fundamentals & Architecture
1. **Q: Why did you choose ViewBinding over `findViewById()`?**  
   *A:* ViewBinding creates compile-time references to all views in a layout. It guarantees **null safety** (no crashes if a view doesn't exist in a specific configuration) and **type safety** (no `ClassCastException`), eliminating boilerplate.
2. **Q: What is the purpose of the ViewHolder pattern in your adapters?**  
   *A:* `findViewById()` traverses the view hierarchy recursively, which is CPU-intensive. The ViewHolder pattern caches view references when an item is inflated so that during fast scrolling, views are reused with zero lookups.
3. **Q: What is the difference between an Activity and a Fragment?**  
   *A:* An Activity represents a standalone window with its own independent lifecycle and UI. A Fragment represents a modular, reusable portion of an Activity's UI that lives within the host Activity's lifecycle.
4. **Q: How does `SessionManager` prevent users from having to log in every time?**  
   *A:* It saves a boolean `isLoggedIn` flag and user identifier in Android's `SharedPreferences`, an XML file stored securely in the app's private sandbox (`/data/data/com.nexora.elegance/shared_prefs`).
5. **Q: Why do your models implement `Serializable`?**  
   *A:* Implementing `Serializable` allows complex Java objects (like [`Order`](file:///C:/Users/97150/Desktop/elegance-mobile-app/app/src/main/java/com/nexora/elegance/models/Order.java)) to be converted into a byte stream and passed across Activities via `Intent.putExtra()`.

### Firebase & Cloud Storage
6. **Q: How does Cloud Firestore differ from the Firebase Realtime Database?**  
   *A:* Firestore is a document-collection based NoSQL database that supports indexed, complex queries, nested subcollections, and better scalability compared to the Realtime Database's giant JSON tree.
7. **Q: What is a `ListenerRegistration` and why is it important in `MainActivity`?**  
   *A:* `ListenerRegistration` is a reference to a live snapshot listener attached to Firestore. It is critical because when an Activity stops or is destroyed, calling `listener.remove()` prevents memory leaks and unnecessary background data usage.
8. **Q: How does Google Sign-In work in your `LoginActivity`?**  
   *A:* The app uses Google Play Services to prompt the user for account selection. Google returns an OAuth ID token. This token is passed to `GoogleAuthProvider.getCredential(idToken, null)` and authenticated through `FirebaseAuth.getInstance().signInWithCredential()`.
9. **Q: What happens if an admin changes a product price in Firestore?**  
   *A:* Because `HomeFragment` and `CategoryActivity` use Firestore snapshot listeners (`addSnapshotListener`), the UI automatically updates the displayed price in real time without refreshing.

### Database & Networking
10. **Q: Explain the lifecycle of `SQLiteOpenHelper`.**  
    *A:* When the database is opened for the first time, `onCreate(SQLiteDatabase db)` executes to create tables. If the database version number increases, `onUpgrade()` is invoked to alter schemas or drop and recreate tables.
11. **Q: Why use Retrofit instead of Android's `HttpURLConnection` or `AsyncTask`?**  
    *A:* Retrofit is a type-safe HTTP client that automatically turns API endpoints into Java interfaces, handles threading off the UI thread, and seamlessly integrates with Gson for automatic JSON serialization/deserialization.
12. **Q: What is the purpose of `HttpLoggingInterceptor` in `RetrofitClient`?**  
    *A:* It intercepts HTTP requests and responses, printing headers, request bodies, and JSON responses to Logcat for development and debugging.

### Background Services & Push Notifications
13. **Q: Why did you use `WorkManager` instead of a plain `Service` or `Timer` for background sync?**  
    *A:* `WorkManager` is battery-friendly and guaranteed to execute even if the app process is killed or the device is rebooted. It respects modern Android battery optimizations like Doze Mode.
14. **Q: What is a Notification Channel in Android?**  
    *A:* Introduced in Android 8.0 (API 26), Notification Channels give users granular control to enable, disable, or customize the importance (sound, lights, vibration) of specific notification types independently.
15. **Q: How does FCM handle notifications when the app is in the background vs foreground?**  
    *A:* When in the foreground, `onMessageReceived()` is called directly. When in the background, system notification payloads are automatically displayed in the notification tray by Android OS, and data payloads are passed in the Intent when tapped.

### Hardware Sensors & Geolocation
16. **Q: How does the Proximity Sensor work in `SupportFragment`?**  
    *A:* The sensor measures distance (typically in centimeters) to an object. When the value is less than `proximitySensor.getMaximumRange()`, it detects that an object (such as an ear) is near and triggers `vibrator.vibrate()`.
17. **Q: What is `FusedLocationProviderClient` and why is it preferred over `LocationManager`?**  
    *A:* It is a Google Play Services API that intelligently combines GPS, Wi-Fi, and cellular cell towers to provide the fastest, most battery-efficient, and accurate location fix.
18. **Q: Why do you need `PolylineDecoder` for Google Maps?**  
    *A:* Google Directions API compresses vector path coordinates into a lossy ASCII string. `PolylineDecoder` reverses that algorithm to regenerate standard latitude/longitude objects that can be drawn as a line.

### Security, Payment & Error Handling
19. **Q: How is payment processed with PayHere?**  
    *A:* The app initiates a request with total amount, currency, and customer details, launches PayHere's secure activity (`PHMainActivity`), and handles the success/failure callback in `onActivityResult()`. Sensitive payment credentials (credit card numbers) never touch our application code.
20. **Q: How does `NoInternetActivity` protect the user experience?**  
    *A:* It acts as a safety gate. `SplashActivity` checks network status before querying Firebase; if there is no connection, it prevents crashes and blank screens by providing an explicit offline screen with a retry option.
21. **Q: What was the cause of `INVALID_LOGIN_CREDENTIALS` and how was it solved?**  
    *A:* Trailing or leading whitespace in user inputs when copying/pasting credentials. It was resolved by calling `.trim()` on email and password fields in `LoginActivity`.
22. **Q: What is the difference between `FLAG_IMMUTABLE` and `FLAG_MUTABLE` in `PendingIntent`?**  
    *A:* Starting with Android 12 (API 31), every `PendingIntent` must specify mutability. `FLAG_IMMUTABLE` ensures that third-party apps or components cannot alter the Intent's extras or actions, mitigating security vulnerabilities.
23. **Q: What is the role of `FileProvider` in `ProfileUpdateActivity`?**  
    *A:* Android prevents sharing raw `file://` URIs outside the app package (`FileUriExposedException`). `FileProvider` converts local file paths into secure `content://` URIs with temporary read/write permissions for the camera app.
24. **Q: How does role-based access control work in this app?**  
    *A:* Each user has a `role` field in Firestore (`buyer` or `seller`). Upon login, the role is cached in `SessionManager`. Features like `AdminFragment` and product addition are only revealed if `role.equals("seller")`.
25. **Q: If you had more time, what would you improve in this project?**  
    *A:* Migrate from MVC to MVVM with Kotlin and Jetpack Compose, replace SQLite with Room Database, integrate Dependency Injection via Hilt, and add unit tests with JUnit/Mockito.
