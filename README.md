# 🌤 Weather Forecast Android Application

## 📌 Overview
Weather Forecast is an Android mobile application that provides real-time weather information based on the user’s current location or a selected location on the map.

The application allows users to view detailed weather conditions, manage favorite locations, and set customizable weather alerts for conditions such as rain, wind, fog, snow, or extreme temperatures.

The app is built using the OpenWeatherMap API and follows the MVVM (Model–View–ViewModel) architecture pattern.

---

## ✨ Features

### 📍 Location Management
- Get weather using GPS location
- Select a specific location from the map
- Search for cities using AutoComplete
- Save and manage favorite locations

---

### 🏠 Home Screen
- Get weather using current GPS location
- Select a specific location directly from the map
- Display:
  - Current temperature
  - Current date and time
  - City name
  - Weather icon and description
  - Humidity
  - Wind speed
  - Pressure
  - Cloud coverage
  - Hourly forecast
  - 5-day forecast

---

### ⚙ Settings Screen
Users can customize:

**Units**
- Temperature: Kelvin / Celsius / Fahrenheit
- Wind Speed: Meter/sec / Miles/hour

**Language**
- Arabic
- English

---

### ⭐ Favorites Screen
- Add new favorite locations
- Remove saved locations
- View full forecast for selected favorite location
- Add favorite using map

---

### ⏰ Weather Alerts
- Set weather condition alerts (rain, wind, fog, snow, extreme temperature, etc.)
- Choose alert duration
- Choose alert type:
  - Notification
  - Alarm sound
- Stop or cancel alerts anytime

Alerts are scheduled using WorkManager for reliable background execution.

---

## 🧱 Architecture
The application follows the MVVM architecture pattern to ensure:
- Clear separation of concerns
- Better testability
- Scalable and maintainable code

---

## 🛠 Tech Stack & Tools
- Language: Kotlin
- Architecture: MVVM
- Networking: Retrofit
- Asynchronous Programming: Coroutines
- Local Storage: Room Database
- Background Tasks: WorkManager
- Location Services: Google Maps & GPS
- API: OpenWeatherMap API
- Unit Testing: Implemented

---

## 🔗 API Used
OpenWeatherMap Forecast API  
https://api.openweathermap.org/data/2.5/forecast

---

## 🚀 Key Learning Outcomes
- Implementing MVVM architecture
- Working with REST APIs
- Handling background tasks using WorkManager
- Managing offline data with Room Database
- Integrating Maps and Location services
- Supporting multiple languages and units
- Writing clean and maintainable Android code

---

## 👨‍💻 Author
Ehab Salah
