# Walkthrough - Money Converter System

I have implemented the Money Converter system using the Frankfurter API. All logic and UI components are organized within the `MoneyConverter` folder.

## Key Features

- **Networking:** Integrated `Retrofit` and `Gson` to fetch live rates and currency lists from `api.frankfurter.app`.
- **Main UI:**
    - Input field for amount (default: 0).
    - Selectors for "From" and "To" currencies (default: USD and PKR).
    - Display for converted amount and exchange rate info.
    - Refresh functionality to reset inputs.
    - Convert button to trigger API calls.
- **Currency Selection:**
    - Separate screen to choose currencies.
    - Search functionality to quickly find currencies by code or name.
    - Header image as requested.

## Changes Made

### Configuration
- Added Internet permission to `AndroidManifest.xml`.
- Added Retrofit, Gson, and Lifecycle ViewModel Compose dependencies to `build.gradle.kts`.

### Money Converter Folder
- [CurrencyModel.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/CurrencyModel.kt): Data structures for API responses.
- [FrankfurterApi.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/FrankfurterApi.kt): API interface.
- [RetrofitClient.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/RetrofitClient.kt): Retrofit instance provider.
- [MoneyConverterRepository.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/MoneyConverterRepository.kt): Data repository.
- [MoneyConverterViewModel.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/MoneyConverterViewModel.kt): Business logic and UI state management.
- [MoneyConverterScreen.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/MoneyConverterScreen.kt): The main conversion UI.
- [CurrencySelectionScreen.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MoneyConverter/CurrencySelectionScreen.kt): The currency list and search UI.

### Integration
- [MainActivity.kt](file:///C:/Users/Laptop Solutions/StudioProjects/Jet-Compose/app/src/main/java/com/example/jetcompose/MainActivity.kt): Set `MoneyConverterApp` as the main content and configured navigation routes.

## Verification Results

### Automated Tests
- Ran `./gradlew app:assembleDebug` successfully.

### Manual Verification Required
- Ensure you have an active internet connection to fetch data from the Frankfurter API.
- Test the conversion by entering an amount and clicking "Convert".
- Test the search bar in the currency selection screen.

> [!TIP]
> You can now easily swap the placeholder images in `MoneyConverterScreen.kt` and `CurrencySelectionScreen.kt` with your own assets by updating the `R.drawable` references.
