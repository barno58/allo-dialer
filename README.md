# 📞 Allo - Android Dialer App

**Allo** is a fully-featured Android Dialer application that supports managing calls, contacts, call history, and advanced settings — all with a modern design built using **Jetpack Compose** and **Material 3**.

---

## ✨ Features

- 📱 **Make and receive calls** (incoming, outgoing, ongoing) with a full-screen caller photo.
- 📇 **Manage contacts** (add, edit, delete).
- 📜 **Display real call logs** from the system.
- 🎙 **Mute microphone / enable loudspeaker** during calls.
- 🌗 **Light & dark themes** with automatic system theme support.
- 🌍 **Multi-language support** (Arabic / English).
- 🔔 **Custom call notification channels**.
- 🛡 **Secure and safe permission handling**.
- 📌 **Responsive design** for different screen sizes.

---

## 🗂 Project Structure
Allo/
├── src/
│ ├── main/
│ │ ├── java/com/goodu/allo/
│ │ │ ├── data/
│ │ │ │ ├── datasource/ 
│ │ │ │ │ ├── CallDataSource.kt
│ │ │ │ │ ├── ContactDataSource.kt
│ │ │ │ │ └── PreferencesDataSource.kt
│ │ │ │ ├── model/ 
│ │ │ │ │ ├── CallLog.kt
│ │ │ │ │ ├── Contact.kt
│ │ │ │ │ └── NotificationPrefs.kt
│ │ │ │ ├── repository/ 
│ │ │ │ │ ├── CallRepository.kt
│ │ │ │ │ ├── ContactRepository.kt
│ │ │ │ │ └── SettingsRepository.kt
│ │ │ │ └── db/ 
│ │ │ │ ├── AppDatabase.kt
│ │ │ │ └── dao/
│ │ │ │ ├── CallDao.kt
│ │ │ │ └── ContactDao.kt
│ │ │ ├── di/ # Dependency Injection
│ │ │ │ ├── AppModule.kt
│ │ │ │ ├── DatabaseModule.kt
│ │ │ │ └── ViewModelModule.kt
│ │ │ ├── features/ 
│ │ │ │ ├── call/ 
│ │ │ │ │ ├── CallService.kt
│ │ │ │ │ ├── CallReceiver.kt
│ │ │ │ │ ├── incoming/ 
│ │ │ │ │ │ ├── IncomingCallScreen.kt
│ │ │ │ │ │ └── IncomingCallViewModel.kt=
│ │ │ │ │ └── outgoing/ 
│ │ │ │ │ ├── OutgoingCallScreen.kt
│ │ │ │ │ ├── OutgoingCallViewModel.kt=
│ │ │ │ │ └── ConferenceManager.kt
│ │ │ │ ├── contacts/ 
│ │ │ │ │ ├── ContactsScreen.kt
│ │ │ │ │ ├── ContactsViewModel.kt
│ │ │ │ │ ├── details/ 
│ │ │ │ │ │ ├── ContactDetailsScreen.kt
│ │ │ │ │ │ └── ContactDetailsViewModel.kt
│ │ │ │ │ └── edit/ 
│ │ │ │ │ ├── EditContactScreen.kt
│ │ │ │ │ └── EditContactViewModel.kt
│ │ │ │ ├── keypad/
│ │ │ │ │ ├── KeypadScreen.kt
│ │ │ │ │ └── KeypadViewModel.kt
│ │ │ │ ├── recents/ 
│ │ │ │ │ ├── RecentsScreen.kt
│ │ │ │ │ └── RecentsViewModel.kt
│ │ │ │ └── settings/
│ │ │ │ ├── SettingsScreen.kt
│ │ │ │ ├── SettingsViewModel.kt
│ │ │ │ ├── language/ 
│ │ │ │ │ ├── LanguageScreen.kt
│ │ │ │ │ └── LanguageViewModel.kt
│ │ │ │ └── theme/ 
│ │ │ │ ├── ThemeScreen.kt
│ │ │ │ └── ThemeViewModel.kt
│ │ │ ├── navigation/ 
│ │ │ │ ├── BottomNavItem.kt
│ │ │ │ ├── MainNavGraph.kt
│ │ │ │ └── Screens.kt
│ │ │ ├── ui/
│ │ │ │ ├── components/
│ │ │ │ │ ├── CallLogItem.kt=
│ │ │ │ │ ├── ContactItem.kt=
│ │ │ │ │ ├── DialButton.kt
│ │ │ │ │ ├── FloatingCallWindow.kt
│ │ │ │ │ └── NumberInput.kt=
│ │ │ │ ├── theme/ 
│ │ │ │ │ ├── AppTheme.kt
│ │ │ │ │ ├── Colors.kt
│ │ │ │ │ ├── Shapes.kt
│ │ │ │ │ └── Typography.kt
│ │ │ │ └── utils/ 
│ │ │ │ ├── RtlUtils.kt
│ │ │ │ ├── LocaleHelper.kt
│ │ │ │ └── WindowUtils.kt
│ │ │ ├── utils/ 
│ │ │ │ ├── CallNotificationManager.kt
│ │ │ │ ├── Constants.kt
│ │ │ │ ├── LocaleHelper.kt
│ │ │ │ └── ThemeHelper.kt
│ │ │ └── AlloApp.kt 
│ │ ├── res/
│ │ │ ├── values/
│ │ │ │ ├── strings.xml 
│ │ │ │ ├── colors.xml 
│ │ │ │ └── themes.xml
│ │ │ ├── values-ar/ 
│ │ │ │ ├── strings.xml
│ │ │ │ └── ...
│ │ │ ├── values-night/ 
│ │ │ │ ├── colors.xml
│ │ │ │ └── ...
│ │ │ ├── drawable/
│ │ │ ├── font/
│ │ │ ├── layout/
│ │ │ │ └── notification_incoming_call.xml
│ │ │ └── xml/
│ │ │ └── network_security_config.xml
│ │ └── AndroidManifest.xml
│ └── ...
└── ...


---

## 🛠 Required Permissions

The app needs the following permissions for full functionality:

- **Call Management:**
    - `READ_PHONE_STATE`
    - `CALL_PHONE`
    - `READ_CALL_LOG`
    - `WRITE_CALL_LOG`
    - `ANSWER_PHONE_CALLS`
    - `MANAGE_OWN_CALLS`

- **Contacts:**
    - `READ_CONTACTS`
    - `WRITE_CONTACTS`

- **Audio:**
    - `RECORD_AUDIO`
    - `MODIFY_AUDIO_SETTINGS`

- **Other:**
    - `FOREGROUND_SERVICE`
    - `USE_FULL_SCREEN_INTENT`
    - `SYSTEM_ALERT_WINDOW`
    - `INTERNET`
    - `ACCESS_NETWORK_STATE`

--

## note

I am not a programmer or an app developer, and I have relied on artificial intelligence in an attempt to create a dialer application that displays the caller's photo as a full-screen background for outgoing, ongoing, and incoming calls. However, I was not able to complete it, and it is still full of errors and missing features.
So please, if anyone can finish the application, improve it, and keep the feature of showing the caller’s photo as a full-screen background for all calls without adding advertisements to the app, I would be very grateful. Thank you.

## ⚙️ Build & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/barno58/allo-dialer.git
   cd allo-dialer

