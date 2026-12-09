# lo ❤️ — Android Chat App

A native Android private-messaging app starter built with Kotlin and Jetpack Compose.

## Current starter
- Compose-based chat UI with Chats, Friends, Calls and Profile tabs
- Firebase-ready Gradle configuration
- Phone-auth and Firestore dependencies included
- Demo conversation data so the UI can be explored before Firebase setup

## Build
1. Open this repository in Android Studio.
2. Add your Firebase Android app with package name `com.lochat.app`.
3. Download `google-services.json` and place it in `app/google-services.json`.
4. Enable Phone sign-in in Firebase Authentication and create a Cloud Firestore database.
5. Sync Gradle and run the app on an Android device.

This is the first UI foundation. Real account registration, friend discovery, and cross-device messaging still need Firebase project configuration and the next implementation pass. Never commit private keys or service-account files.
