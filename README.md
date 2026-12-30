# SereneCare Clinic

This repository contains both:

1. **GitHub Pages Static Website (`index.html`)** — Deploy directly from the `main` branch root (`/`). Uses the clinic and doctor photographs in `app/src/main/res/drawable/` with zero build step. Edit `CLINIC_CONFIG` in `index.html` to update clinic details, doctors, fees, or phone numbers.
2. **Android App (`app/`)** — Native Kotlin + Jetpack Compose app built with Gradle, including the live **AI Clinic Assistant** powered by Firebase AI Logic and App Check. Edit `app/src/main/java/com/example/model/ClinicData.kt` to customize clinic details.
