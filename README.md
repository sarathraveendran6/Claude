# Simple Calculator App for Android

A simple and elegant calculator application for Android devices built with Kotlin.

## Features

- Basic arithmetic operations: Addition (+), Subtraction (-), Multiplication (*), Division (/)
- Decimal number support
- Clear button to reset calculations
- Clean and intuitive user interface
- Error handling for division by zero

## Technical Details

- **Language**: Kotlin
- **Minimum SDK**: API 21 (Android 5.0 Lollipop)
- **Target SDK**: API 33 (Android 13)
- **Build System**: Gradle

## Project Structure

```
Calculator/
├── app/
│   ├── build.gradle
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/calculator/
│           │   └── MainActivity.kt
│           └── res/
│               ├── layout/
│               │   └── activity_main.xml
│               └── values/
│                   └── strings.xml
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## How to Build

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Click "Run" or press Shift+F10
4. Select a device or emulator to run the app

## How to Use

1. Tap number buttons to enter numbers
2. Tap an operator button (+, -, *, /) to perform operations
3. Tap "=" to see the result
4. Tap "C" to clear and start a new calculation
5. Tap "." to enter decimal numbers

## Screenshots

The calculator features:
- A large display area showing current input/result
- Number pad (0-9)
- Operation buttons with color coding:
  - Orange for operators (+, -, *, /)
  - Red for clear (C)
  - Green for equals (=)
  - Dark gray for numbers

## License

This is a simple educational project for learning Android development.
