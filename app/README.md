# Unit Conversion Tool - SIT305

A robust Android application developed for SIT305 that performs real-time conversions across four categories: **Currency**, **Distance**, **Temperature**, and **Fuel Efficiency**.

## 📱 Features
- **Dynamic Contextual Spinners:** The "From" and "To" unit selectors automatically update their available units based on the category selected in the main spinner (implemented via `OnItemSelectedListener`).
- **Precision Conversions:** Provides decimal-accurate results formatted to two decimal places.
- **Output Safety:** The result field (`toTextNumberDecimal`) is configured to be non-focusable and lacks a cursor, ensuring users can only view results rather than manually edit them.
- **Edge-to-Edge Design:** Utilizes modern Android window insets for a seamless UI experience.

## 🛠 Technical Implementation

### 1. Efficient Conversion Architecture (Pivot Method)
To avoid inefficient nested switch cases, the application uses a **Reference Unit Pattern**:
- **HashMaps:** Conversion rates are stored in `static final` HashMaps (`currencyRates`, `distanceRates`, `fuelRates`). This allows for O(1) lookup speed.
- **The Pivot Logic:** Every input is first normalized to a "Base Reference" (e.g., USD for currency, Kilometres for distance, or MPG for fuel) and then multiplied by the target rate.
- **Special Handling:** Since Temperature involves offsets rather than just multipliers, it is handled via a dedicated helper method `convertTemperature()`.

### 2. UI Components
- **Spinners:** Populated dynamically using `ArrayAdapter` and `ArrayList`.
- **ConstraintLayout:** Used to maintain a responsive UI across different screen sizes.

### 3. Project Configuration
- **Min SDK:** 23 (Android 6.0 Marshmallow) — *Increased to support modern AndroidX libraries.*
- **Target SDK:** 34 (Android 14)

## 📂 Project Structure
- `MainActivity.java`: Contains all logic for event listeners, unit selection, and conversion math.
- `activity_main.xml`: Defines the layout, including the dark-themed UI and specialized Spinner styling.

## 📚 Credits & Academic Integrity
- **Algorithm Design:** The "Pivot/Reference Unit" pattern using HashMaps was architected to ensure scalability and maintainability.
- **Development Assistance:**
    - Technical implementation of the `OnItemSelectedListener` and the logic for dynamic Spinner updates was developed with assistance from **Google Gemini**.
    - Troubleshooting for the `Manifest merger` and `minSdkVersion` error was facilitated by AI guidance.
- **Unit:** Deakin University - SIT305 (2026).