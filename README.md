# CoffeeApp

A coffee ordering app built with Kotlin and Jetpack Compose. It is currently a front-end demo: there is no backend, database or real payment, and all data lives in memory on the device.

Inspired by the "Modern Coffee App" video from Neat Roots on YouTube.

## Features

What you can do in the app today:

- **Browse** a catalog of 20 coffees in an adaptive grid, with a promo banner and a (static) location header.
- **Filter** by category chip (All, Espresso, Americano, Ristretto, Latte, Cappuccino, Flat White, Mocha) and by a case-insensitive name search. Both filters work together, and a "No coffees found" state shows when nothing matches.
- **View details** for a product, pick a size (S, M or L) and add it to the cart. Sizes add to the base price: S +₹0, M +₹50, L +₹100.
- **Cart:** add items from Home ("+") or Detail, change quantities (decreasing from 1 removes the item), and see a price summary. The same product in a different size is its own line.
- **Checkout (simulated):** choose Online Payment or Cash on Delivery (adds a ₹40 fee when the cart isn't empty). "Place Order" shows a confirmation and clears the cart. No order is sent anywhere.
- **Favorites:** toggle the heart on Home or Detail. The Favorites screen lists them and lets you remove them.
- **Profile:** edit your name and email with validation (name not blank, valid email) using Save and Cancel.
- **Themes:** System (default), Light or Dark, chosen from the Profile screen and applied app-wide. Dynamic color is off, so the app uses its own palette.
- **Responsive layouts:**
  - Below 600dp wide: bottom navigation bar.
  - 600dp and wider: navigation rail, and the Detail screen shows image and info side by side.
  - Screens scroll, content is sized to grow with large font settings, and system bar, display cutout and keyboard insets are handled.
- **State is kept** across rotation, theme changes and process death: cart, favorites, profile, theme choice, search text, selected category, selected size, unsaved profile edits and open dialogs.

Placeholders that do nothing yet: the Settings row and the filter button next to the search field. The location and address are fixed text.

## Screenshots

Screenshots live in `docs/screenshots/`. Add these files (PNG) and they will show up below:

| File | Shows |
|---|---|
| `welcome.png` | Welcome screen |
| `home.png` | Home with chips and search (light) |
| `home-dark.png` | Home in dark theme |
| `detail.png` | Product detail with size selector |
| `cart.png` | Cart with payment card |
| `favorites.png` | Favorites |
| `profile.png` | Profile with theme row |
| `profile-edit.png` | Profile edit mode with validation |
| `tablet-home.png` | Home on a 600dp+ screen (navigation rail) |
| `tablet-detail.png` | Detail on a 600dp+ screen (side by side) |

<p>
  <img src="docs/screenshots/welcome.png" width="200" alt="Welcome" />
  <img src="docs/screenshots/home.png" width="200" alt="Home" />
  <img src="docs/screenshots/home-dark.png" width="200" alt="Home, dark theme" />
  <img src="docs/screenshots/detail.png" width="200" alt="Detail" />
</p>
<p>
  <img src="docs/screenshots/cart.png" width="200" alt="Cart" />
  <img src="docs/screenshots/favorites.png" width="200" alt="Favorites" />
  <img src="docs/screenshots/profile.png" width="200" alt="Profile" />
  <img src="docs/screenshots/profile-edit.png" width="200" alt="Profile edit" />
</p>
<p>
  <img src="docs/screenshots/tablet-home.png" width="420" alt="Home on a tablet" />
  <img src="docs/screenshots/tablet-detail.png" width="420" alt="Detail on a tablet" />
</p>

## Tech stack

| Area | Choice |
|---|---|
| Language | Kotlin 2.2.10 |
| UI | Jetpack Compose (BOM 2026.02.01), Material 3 |
| Navigation | Navigation Compose 2.10.2 with type-safe routes (kotlinx-serialization 1.7.3) |
| State | `ViewModel` + `StateFlow`, `SavedStateHandle`, `rememberSaveable` |
| Font | Plus Jakarta Sans (variable font bundled in `res/font`, SIL OFL) |
| Icons | Custom outline vector drawables in `res/drawable` |
| Build | Android Gradle Plugin 9.4.1, Gradle 9.6.0 |

## Architecture

A single-module app with no dependency injection and no data layer yet.

- **Data:** the product list is a hardcoded `coffeeProducts` list in `model/CoffeeData.kt`. Each `Product` has an id, name, price, description, category and two images: a full-size one for Home and Detail, and a smaller thumbnail for Cart and Favorites.
- **ViewModels** (`viewmodel/`) are created once in `NavGraph` and shared by every screen. They expose `StateFlow`s and write their state to a `SavedStateHandle`, so it survives process death:
  - `CartViewModel`: cart lines (product, size, quantity).
  - `FavoritesViewModel`: favorite product ids.
  - `HomeViewModel`: selected category and search text.
  - `ProfileViewModel`: name and email, plus the validation rules.
  - `ThemeViewModel`: System, Light or Dark.
- **Navigation:** `NavGraph` hosts Welcome, Home, Detail (takes a product id), Cart, Favorites and Profile. The four main destinations share one `AppScaffold` that switches between a bottom bar and a rail by window width.
- **Theme** (`ui/theme/`): a light and a dark color set, shapes, spacing constants and typography. Screens read colors from `AppTheme.colors` instead of hardcoding them.
- **Local UI state** (dialogs, selected size, payment mode, profile edit fields) uses `rememberSaveable`.

### Folder structure

```
app/src/main/
├── java/com/example/coffeeapp/
│   ├── MainActivity.kt          # theme + edge-to-edge setup, hosts NavGraph
│   ├── model/                   # Product, CartItem, hardcoded product list
│   ├── navigation/              # NavGraph, type-safe NavRoutes
│   ├── viewmodel/               # Cart, Favorites, Home, Profile, Theme
│   ├── screen/
│   │   ├── welcomescreen/
│   │   ├── homescreen/          # grid, product card, search, category chips
│   │   ├── detailscreen/
│   │   ├── cartscreen/
│   │   ├── favoritescreen/
│   │   ├── profilescreen/
│   │   └── ui_components/       # AppScaffold, AppTopBar, PrimaryButton, alert
│   └── ui/theme/                # colors, typography, shapes, AppTheme
└── res/                         # product photos, icons, font, launcher icon
```

## Build and run

Requirements:

- Android Studio (a recent version that supports Android Gradle Plugin 9.4)
- JDK 25 for the Gradle daemon (set in `gradle/gradle-daemon-jvm.properties`; the foojay toolchain resolver can download it)
- Android SDK Platform 37 (`compileSdk` and `targetSdk` are 37; `minSdk` is 26, so Android 8.0 or newer)
- A device or emulator running Android 8.0 or newer

Steps:

```bash
git clone https://github.com/RSMSPN01/ModernCoffeeApp
cd ModernCoffeeApp
./gradlew assembleDebug
```

Or open the project in Android Studio, let Gradle sync, and press Run. The debug APK is written to `app/build/outputs/apk/debug/`.

The release build type has R8 minification and resource shrinking on, but it is signed with the debug key for now, so it is not suitable for publishing.

## Status

The core UI flows work: browse, filter, view details, cart, favorites, profile editing, theming and responsive layouts. Orders and payment are simulated. Nothing is saved to disk or sent to a server, so a fresh install always starts with an empty cart and no favorites.

This is a learning and demo project. It is not production-ready, and layouts and state restoration have not been checked across a wide range of devices.

The only tests are the Android Studio template examples.

## Roadmap to production

- Backend API and a database for products, prices, stock and orders
- User accounts and authentication, with a real profile and saved addresses
- Real order handling: submission, status tracking and history
- Payment integration, replacing the simulated checkout
- Persistent storage for cart and favorites (offline support)
- Release signing, a proper app id and versioning, and store listing assets
- Automated tests: unit tests for ViewModels and pricing, UI tests for the main flows, device testing across screen sizes and font scales
- Final product photos, names and prices, replacing the placeholder images that several newer products currently reuse
- Privacy policy, and a review of what data is collected once accounts and payments exist
- Accessibility review (content descriptions, contrast, TalkBack)

## About

CoffeeApp is a hands-on project for learning native Android development with Kotlin and Jetpack Compose.
