# Students Hub (Assignment 3, extends the Assignment 2 app)
Android app built with Java and XML.

## Features
- Splash, Login, Register, Forgot Password, Reset Password, Dashboard and Profile screens
- Input validation; login by email or username
- LinearLayout (forms), GridLayout (dashboard), ConstraintLayout (splash)
- strings.xml resources and night-mode colors
- Explicit Intents for navigation

## Navigation flow
Splash -> Login -> Dashboard -> Profile -> Logout -> Login
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login

## Run
Open the folder in Android Studio, let Gradle sync, then Run (min SDK 24).
Demo login: student@example.com / 123456

Authentication is simulated locally with SharedPreferences (one account, not secure storage).

## Assignment 3 additions
- Data source: SQLite (`CourseDb`), with add, view, edit and delete for courses
- Custom adapter: `CourseAdapter` displaying courses in a ListView
- Options menu (toolbar): Add course, About, Logout
- Context menu (long press a course): Edit, Delete
- Popup menu (three dots on a course): Details, Share
- Tabs: Home and Courses
- Navigation drawer: Home, Courses, Profile, Logout

Flow: Login -> Dashboard (Home / Courses tabs, drawer) -> Profile
