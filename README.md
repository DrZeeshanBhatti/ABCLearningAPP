# ABCLearningAPP

Developed by Dr. Zeeshan Bhatti

## Overview
`ABCLearningAPP` is an Android Studio Java educational example demonstrating fragment-based navigation for an alphabet learning interface. A scrollable vertical button menu on the left switches fragments inside a shared `FragmentContainerView` using `FragmentManager`.

## Learning Objectives
- Switching between multiple `Fragment` screens inside a single `Activity`.
- Using `FragmentManager` transactions with `replace()`, `setReorderingAllowed(true)`, and `addToBackStack()`.
- Structuring a scrollable button sidebar using `ScrollView` and `LinearLayout`.
- Working with Edge-to-Edge display and `WindowInsetsCompat` padding.
- Organizing multi-activity Android projects (`MainActivity` and `UrduActivity`).

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `LinearLayout`, `ScrollView`, `CardView`, `FragmentContainerView`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.11.0), `constraintlayout` (2.2.1), `cardview` (1.0.0), `fragment` (1.8.9)
- **Design:** Material Components (`com.google.android.material:material` 1.13.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- **Fragment Navigation Sidebar:** Scrollable left sidebar containing buttons `Home`, `A`, `B`, `C`, `D`, `E`, `F`, `G`, and `H`.
- **Implemented Fragment Switching:** Clicking `Home`, `A`, `B`, or `C` replaces the fragment container with `HomeFragment`, `AFragment`, `BFragment`, or `CFragment` and adds the transaction to the back stack. (Buttons `D`–`H` are bound in `MainActivity` without click listeners yet.)
- **Secondary Activity:** Includes a scaffolded `UrduActivity` with edge-to-edge layout setup.
- **Alphabet Layouts:** Separate XML layouts for `activity_main.xml`, `activity_urdu.xml`, `fragment_home.xml`, `fragment_a.xml`, `fragment_b.xml`, and `fragment_c.xml`.

## Project Structure
```text
ABCLearningAPP/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/myweb/abclearningapp/
│       │   ├── MainActivity.java
│       │   ├── UrduActivity.java
│       │   ├── HomeFragment.java
│       │   ├── AFragment.java
│       │   ├── BFragment.java
│       │   └── CFragment.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_urdu.xml
│           ├── fragment_home.xml
│           ├── fragment_a.xml
│           ├── fragment_b.xml
│           └── fragment_c.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (Android Studio Narwhal or newer recommended; exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` = `JavaVersion.VERSION_11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `ABCLearningAPP` project folder.
4. Wait for Gradle Sync to finish (Android Studio will automatically generate `local.properties` for your SDK path).
5. Select an Android emulator or connected physical device (API 24+).
6. Click **Run** (`Shift + F10` on Windows/Linux, `Ctrl + R` on macOS).

## Educational Purpose
This project is an educational example created for teaching Android application development fundamentals, specifically Android Fragments and dynamic UI navigation.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
