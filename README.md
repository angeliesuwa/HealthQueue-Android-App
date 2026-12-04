# HealthQueue — Android Jetpack Compose Prototype

**Prepared for:** An Ge Lie / Angelie B. Suwa  
**Project:** Local Health Center Appointment & Queueing App

HealthQueue helps residents browse community health-center services, request an appointment, view a queue ticket, and maintain a basic patient profile.

## Wireframe-inspired screens

The project follows the supplied HealthQueue visual reference: teal and navy branding, pale background, rounded white cards, medical icons, clear appointment actions, and bottom navigation.

1. Welcome
2. Login / Register
3. Dashboard
4. Clinic Services
5. Book Appointment
6. Appointment Confirmed
7. Live Queue Tracker
8. Reminders & Alerts
9. Digital Queue Ticket
10. Visit History
11. Patient Profile
12. Settings

## Design updates included

- HealthQueue heart-and-medical-cross logo used in the welcome and login screens.
- Matching teal, deep-teal, navy, and pale-background color palette.
- Rounded cards, service icons, queue status cards, and bottom navigation.
- Animated screen transitions (fade + subtle horizontal slide).
- Gentle pulsing animation on the HealthQueue logo.
- Android launcher icon resource at `app/src/main/res/drawable/ic_healthqueue.xml`.

## Core prototype behavior

- Navigate between the 12 main wireframe screens.
- Browse General Checkup, Dental Care, Vaccination, Maternal Care, and Laboratory Test.
- Select a service, health worker, sample date, and sample time.
- Confirm a demo appointment and open a digital ticket.
- View a sample live queue number and estimated waiting time.
- Edit the demo patient name, age, and basic medical-history field.
- View sample reminders and visit history.
- Toggle notification and appointment-reminder preferences in the UI.
- `QueueLogic.kt` contains an in-memory FIFO queue example and a basic duplicate-slot check.

## Open in Android Studio

1. Download and extract the ZIP file.
2. Open Android Studio and choose **Open**.
3. Select the extracted `HealthQueue` folder.
4. Allow Android Studio to sync the Gradle project.
5. Run the `app` configuration on an emulator or Android device (minimum Android 7.0 / API 24).

## Push to GitHub

Create a repository named `HealthQueue-Android-App` on GitHub. In a terminal opened inside this project folder, run:

```bash
git init
git add .
git commit -m "Add HealthQueue Android Compose prototype"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/HealthQueue-Android-App.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. Do not commit passwords, API keys, Firebase service-account files, or real patient data.

## Proposal alignment and current limitations

- **Client-server architecture:** UI is a starting point for REST API integration; no backend server is connected yet.
- **State management:** Compose state currently drives the prototype UI. A production version can move state into ViewModels and `StateFlow`.
- **Real-time queue:** queue values are sample data. Firebase Realtime Database or WebSockets still need to be connected.
- **FIFO:** the included queue logic demonstrates first-in, first-out ordering in memory. Production queue assignment and slot locking must be enforced transactionally on the server.
- **Digital health profile:** the profile fields are local demo state only. Do not enter real patient data in this prototype.
- **Digital ticket:** the QR display is a placeholder, not a scannable booking QR code yet.
- **Authentication, SMS notifications, database persistence, real-time availability, and privacy/security controls** are not implemented yet.

This is a visual and functional starter prototype, not a production-ready clinical system.
