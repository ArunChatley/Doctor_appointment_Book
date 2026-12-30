# Doctor_appointment_Book

Doctor_appointment_Book is a legacy Android app (Java) for booking doctor appointments, built as a portfolio project. The codebase covers both patient and doctor flows: registration and login, doctor listing and detail screens, appointment booking and management, prescription upload and viewing, and profile editing.

## Features (from the code)

- Patient and doctor registration/login screens
- Doctor list, doctor detail, and search screens
- Book-appointment and manage-appointments screens
- Prescription upload and view screens
- Edit-profile screens for patients and doctors
- Firebase integration (`google-services.json`, Firebase Auth/Database/Storage/Messaging)

## Tech stack

- Java, Android SDK (compile/target SDK 29, min SDK 21)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout, Navigation)
- Firebase Auth, Realtime Database, Storage, and Messaging
- Glide for image loading, Volley for networking
- Google Play Services Maps and Location
- Package: `com.appzilla.doctorappointment`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
  google-services.json  Firebase configuration
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed). Firebase features require the included `google-services.json` configuration to be valid for your setup.
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend/Firebase services referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
