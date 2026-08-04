# Implementation Plan - Money Converter System

Implement a money converter system using the Frankfurter API, featuring a main conversion screen and a currency selection screen with search functionality.

## User Review Required

> [!IMPORTANT]
> - I will be adding `Retrofit` and `Gson` dependencies to the project for networking.
> - Internet permission will be added to `AndroidManifest.xml`.
> - The new functionality will be integrated into the existing `NavHost` in `MainActivity.kt` (or I can create a separate test route).

## Proposed Changes

### Dependencies & Configuration

#### [MODIFY] [build.gradle.kts](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/build.gradle.kts)
- Add Retrofit and Gson dependencies.
- Add ViewModel Compose dependency.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/AndroidManifest.xml)
- Add `<uses-permission android:name="android.permission.INTERNET" />`.

### Money Converter Feature (`com.example.jetcompose.MoneyConverter`)

#### [NEW] Data Models
- `CurrencyModel.kt`: Data classes for API responses.

#### [NEW] Network Layer
- `FrankfurterApi.kt`: Retrofit interface for the API.
- `RetrofitClient.kt`: Singleton for Retrofit instance.

#### [NEW] Repository
- `MoneyConverterRepository.kt`: Handles data fetching from the API.

#### [NEW] ViewModel
- `MoneyConverterViewModel.kt`: Manages UI state, input, and conversion logic.

#### [NEW] UI Components
- `MoneyConverterScreen.kt`: The main UI as per `@money_converter_image.png`.
- `CurrencySelectionScreen.kt`: The currency selection and search UI as per `@selects_currency_image.png`.

### Integration

#### [MODIFY] [MainActivity.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MainActivity.kt)
- Add routes for `money_converter` and `currency_selection` to the `NavHost`.
- (Optional) Update the start destination to `money_converter` for testing.

## Verification Plan

### Automated Tests
- I will verify the build by running `./gradlew assembleDebug` (via `gradle_build` tool).
- I will verify the UI components using `render_compose_preview` for the main screens.

### Manual Verification
- The user should verify the API integration by running the app on a device/emulator.
- Verify that clicking "Convert" fetches the latest rate and updates the result.
- Verify that searching in the currency list works as expected.
