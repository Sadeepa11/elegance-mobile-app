# Elegance Mobile App - Code Explanation Guide

Welcome to the `java` folder of your project! This README is written specifically for your **Android Viva presentation**. It explains every piece of Java code in a simple, beginner-friendly tone so you can easily understand what each file does.

The code here is organized into several **packages** (which are just folders). We will go through them one by one.

---

## 1. The `models` Package (Your Data Structures)
*Models are **POJOs (Plain Old Java Objects)**. They have no complex logic; they only exist to hold data (like a box). They use `private` variables (Encapsulation) and public Getters/Setters.*

* **`UserModel.java`**: Holds details about a user (Name, Email, Address, Role). Firebase uses this to convert cloud data into a user profile.
* **`Product.java`**: Holds the details of an item you are selling (Title, Price, Image, Description).
* **`Order.java`**: Represents a completed purchase, keeping track of the total price, shipping address, and the list of items bought.
* **`Category.java`**: Simple object that holds the name and image of a product category (e.g., "Shoes" or "Electronics").
* **`CartItem.java`**: Represents a specific product *inside* the shopping cart, keeping track of how many pairs/items the user selected (`quantity`).
* **`Review.java`**: Holds a customer's feedback (Star Rating and text review) for a specific product.
* **`DirectionsResponse.java`**: A special model used automatically by Retrofit to read the Google Maps route data (JSON) and turn it into Java.

---

## 2. The `data` Package (Local Storage)
*This package manages the data strictly saved **inside the user's phone** (offline).*

* **`DatabaseHelper.java`**: This file creates an **SQLite Database** locally on the phone. It is very important! It creates a `users` table and a `cart` table so your app can remember cart items even if the user loses an internet connection.
* **`SessionManager.java`**: This file uses Android's **SharedPreferences**. It saves tiny bits of data (like checking if the user is currently logged in) so they don't have to type their password every time they open the app.
* **`LocationDataProvider.java`**: A helper file that manages GPS coordinates for the map features.

---

## 3. The `ui` Package (What the User Sees)
*This is the largest package. It contains the **Activities** (full screens) and **Fragments** (parts of a screen). It acts as the "Controller" in your MVC architecture.*

### Splash & Auth (Starting the App)
* **`SplashActivity`**: The very first loading screen with your logo that appears when you click the app icon.
* **`NoInternetActivity`**: A screen that pops up if the app detects the user has turned off their WiFi/Data.
* **`LoginActivity` & `RegisterActivity`**: The screens where the user types their email and password to authenticate.

### Home & Core E-commerce
* **`MainActivity`**: This is the heart of the app after logging in. It usually holds the Bottom Navigation Bar (Home, Cart, Profile).
* **`HomeFragment`**: The main page where users scroll through featured products.
* **`SearchFragment`**: Allows the user to type and search the database for specific items.
* **`CategoryActivity`**: A screen that shows a list of products filtered by one category (e.g., clicking "Laptops" shows all laptops).
* **`ProductDetailsActivity`**: When you click a product, this screen opens to show the large image, price, description, and the "Add to Cart" button.

### Shopping Cart & Checkout
* **`CartFragment`**: Shows everything the user has added to their cart.
* **`AddToCartBottomSheet`**: A small menu that slides up from the bottom of the screen letting the user pick a quantity/size before adding it to the cart.
* **`CheckoutActivity`**: The final screen where the app calculates the total price and the user hits "Buy".
* **`CheckoutAddressBottomSheet`**: A slide-up menu to quickly select or type a shipping address.

### Orders, Profile & Wishlist
* **`OrderHistoryFragment`**: Shows a list of everything the user has purchased in the past.
* **`OrderDetailsActivity`**: Shows the specific receipt/details of one past order.
* **`AddReviewBottomSheet`**: Slides up so the user can quickly leave a 5-star rating on an order.
* **`ProfileFragment` & `ProfileUpdateActivity`**: Screens to view and change user details like their profile picture or name.
* **`WishlistFragment`**: Shows the items the user has 'hearted' or saved for later.

### Maps & Admin
* **`MapActivity` & `MapFragment`**: Displays a Google Map showing the route/directions to a shop or shipping address.
* **`AdminFragment`**: A hidden dashboard only visible to users with the "Admin/Seller" role to manage the store.

---

## 4. The `adapters` Package (The List Builders)
*Whenever you see a scrolling list in Android, it requires an **Adapter** and a **RecyclerView**. Adapters take a list of data (like 10 Products) and "bind" or "glue" them to the XML design row by row.*

* **`ProductAdapter`**: Glues `Product` data to the product boxes on the Home screen.
* **`CategoryAdapter`**: Glues `Category` names/icons to the horizontal category scroll.
* **`CartAdapter`**: Glues `CartItem` data to the rows inside the Shopping Cart.
* **`OrderAdapter` & `OrderDetailsAdapter`**: Glues past database orders into the visual list in Order History.
* **`CheckoutAdapter`**: Lists the final items the user is buying on the Checkout screen.
* **`SearchAdapter`**: Functions similarly to ProductAdapter but dynamically updates as the user types a search query.
* **`ProductImageAdapter`**: If a product has multiple angles/pictures, this handles the slideshow/swipeable gallery on the Product Details screen.

---

## 5. The `api` Package (Internet Communication)
* **`RetrofitClient.java`**: This file sets up **Retrofit**, a very popular library used to talk to servers. Here, it is set up to specifically talk to Google's servers (`https://maps.googleapis.com/`) to fetch map routes.
* **`DirectionsService.java`**: An `interface` that stores the exact URL path/endpoints required by Google Maps to get driving directions.

---

## 6. Notifications & Background Services
* **`MyFirebaseMessagingService.java`**: A very important background file. It listens to Firebase Cloud Messaging (FCM). If the admin sends a "Promo Code" push notification from the cloud, this file catches it and triggers the phone to vibrate and show a popup message.
* **`NotificationReceiver` & `NotificationActionReceiver`**: Short files that decide what happens when the user *clicks* on the notification.

---

## 7. The `utils` Package (Helper Tools)
*These are tiny helper classes used everywhere in the app so you don't repeat the same code.*

* **`NetworkUtils.java`**: Contains a standard method to quickly check if the phone is connected to the internet.
* **`AnimationHelper.java`**: Holds pre-written code to make buttons bounce or screens slide smoothly.
* **`NotificationHelper.java`**: Prepares the Android "Notification Channels" (a requirement for newer Android versions to show push alerts).
* **`PolylineDecoder.java`**: A highly specific tool that decodes the weird, compressed text Google Maps sends back into actual GPS coordinates to draw a route line on the map.

---

### 💡 Viva Pro Tip: 
If the examiner asks you: *"What is the hardest part of this project?"*
A great answer is: *"Managing the Adapters (`ui` separating from `adapters`) and making sure they correctly update the UI when the SQLite `DatabaseHelper` offline data changes!"*
