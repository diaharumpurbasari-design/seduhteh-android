# SeduhTeh — Native Android Tea E-Commerce App

A native **Android (Java)** mobile shopping application for exploring artisan tea beverages, filtering categories, managing favorites, and simulating cart checkout flows.

## Key Screens & Features

- **Authentication & Profile Flow**: Login, Registration, Profile Management, and Password Security screens.
- **Tea Discovery & Category Filter**: Browse curated tea menus with product detail pages (`DetailActivity`, `TehAdapter`).
- **Favorites & Cart Management**: Local state managers (`CartManager`, `CartAdapter`) to add/adjust items and complete simulated checkout (`sukses_bayar`).
- **In-App Notifications**: Order & promo notification feed (`NotifManager`, `NotifModel`).

## Tech Stack

- **Language**: Java
- **Platform**: Android SDK (Gradle, AndroidX, RecyclerView, ConstraintLayout / XML UI)

## How to Open

1. Clone or download this repository.
2. Open the folder in **Android Studio**.
3. Let Gradle sync dependencies and run the app on an Android Emulator or physical device.

## Current Scope & Future Improvements

- **Current Scope**: Complete mobile UI/UX flow with in-memory state management for cart, favorites, and notifications.
- **Future Improvements**:
  - Refactor early Java class names to strict PascalCase conventions across all activities.
  - Integrate **Room Database / SQLite** and a RESTful backend API for persistent user orders.

---
Developed by **Dia Harum Purbasari**
