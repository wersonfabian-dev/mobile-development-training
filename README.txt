===========================================================
                WERSON WEATHER APP
          "Checking the skies with style"
===========================================================

Project Overview:
-----------------
A modern, dark-themed weather application built with Kotlin and Jetpack Compose. 
This app provides real-time weather updates and maintains a search history with 
dynamic UI elements based on weather conditions.

Developer: Werson Fabian
Project Status: Mobile Development Training

Key Features:
-------------
* Current Weather: Real-time data including temperature, humidity, wind speed, 
    and sunrise/sunset times.
* Dynamic Weather Themes: The UI header and History Tab change colors/gradients 
    based on weather (Sunny, Rainy, Cloudy, Night).
* Smart Night Mode: Card themes strictly switch to Night mode from 6:00 PM 
    to 5:00 AM, forced to the Asia/Manila Timezone for accuracy.
* Search History: Tracks the last 5 cities searched with dynamic row 
    backgrounds and the ability to delete individual records.
* Alicia AI Chatbot: A mock AI chatbot button (rounded with a red border) 
    located in the History tab.
* Custom Loading Screen: Branded with "Made by Werson Fabian" and a 
    themed progress indicator.
* Error Handling: Modern "No Connection" view and Snackbar popups for 
    a better user experience.

Tech Stack:
-----------
* Language: Kotlin
* UI Framework: Jetpack Compose
* Architecture: MVVM with Hilt (Dependency Injection)
* Networking: Retrofit with OpenWeatherMap API
* Images: Custom Alicia avatar and pixel art assets

How to Run:
-----------
1. Open the project in Android Studio (Ladybug or newer).
2. Ensure you are using Kotlin 2.0.21 and Hilt 2.51.1 to avoid metadata errors.
3. Replace the placeholder API_KEY in WeatherViewModel.kt with your own 
   OpenWeatherMap API key.
4. Run on an emulator or physical device.

License:
--------
Copyright (c) 2026 Werson Fabian. Created for mobile development training purposes.
===========================================================