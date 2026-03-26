# SIT305-2.1P
# Travel Companion App

## Overview

This project is an Android application developed for **SIT305 Task 2.1**.  
The app is designed to help travellers perform common conversions quickly and easily in one place.

The application supports three main conversion categories:

- Currency conversion
- Fuel-related conversion
- Temperature conversion

The project was built using **Java** for the app logic and **XML** for the user interface.

---

## Features

### 1. Category Selection
The app allows the user to choose one of three conversion categories:
- Currency
- Fuel
- Temperature

### 2. Unit Selection
The user can select:
- a source unit
- a target unit

using dropdown menus.

### 3. Value Input
The user can enter a numeric value into the input field.

### 4. Conversion Result
After pressing the **Convert** button, the app displays the converted result on the screen.

### 5. Input Validation
The app also includes basic validation and error handling:
- empty input check
- invalid number check
- same unit conversion handling
- negative value restriction for non-temperature categories

---

## User Interface

The interface is implemented in `activity_main.xml`.

It includes:
- one title text
- three `Spinner` controls
- one `EditText` input field
- one `Button`
- one `TextView` for showing the result

The layout is simple and user-friendly, with all components arranged vertically for easy interaction.

---

## Conversion Logic

The main logic is implemented in `MainActivity.java`.

### Currency Conversion
The app supports:
- USD
- AUD
- EUR
- JPY
- GBP

Fixed exchange rates used in this project:
- 1 USD = 1.55 AUD
- 1 USD = 0.92 EUR
- 1 USD = 148.50 JPY
- 1 USD = 0.78 GBP

The conversion logic first converts the selected currency into USD, and then converts USD into the target currency.

### Fuel Conversion
The app supports:
- mpg ↔ km/L
- gallon(US) ↔ liter
- nautical mile ↔ kilometer

Conversion factors used:
- 1 mpg = 0.425 km/L
- 1 gallon (US) = 3.785 liters
- 1 nautical mile = 1.852 kilometers

### Temperature Conversion
The app supports:
- Celsius ↔ Fahrenheit
- Celsius ↔ Kelvin
- Fahrenheit ↔ Kelvin

Formulas used:
- Fahrenheit = (Celsius × 1.8) + 32
- Celsius = (Fahrenheit − 32) / 1.8
- Kelvin = Celsius + 273.15

---

## Validation and Error Handling

To improve usability and prevent crashes, the app handles several invalid input situations:

- If the input field is empty, the app shows an error message.
- If the user enters non-numeric input, the app displays a warning.
- If the source and target units are the same, the app returns the original value.
- Negative input is not allowed for Currency and Fuel categories.
- Unsupported unit combinations return an appropriate message.

---

## Technologies Used

- **Android Studio**
- **Java**
- **XML**
- **Android SDK**

---

## Project Structure

```text
app/
 ├── src/
 │   ├── main/
 │   │   ├── java/com/example/myapplication/
 │   │   │   └── MainActivity.java
 │   │   ├── res/layout/
 │   │   │   └── activity_main.xml
 │   │   └── AndroidManifest.xml
 └── build.gradle
