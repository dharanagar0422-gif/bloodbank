# Blood Bank App

A comprehensive Android application for managing blood donations and requests. This app connects blood donors with those in need, facilitating a life-saving network through a user-friendly mobile interface.

## 🚀 Features

### For Users
- **User Authentication**: Secure Sign Up and Login using Firebase Realtime Database and local SQLite.
- **Donor Registration**: Users can register themselves as active blood donors.
- **Request Blood**: Create blood requests specifying the required blood group and units.
- **Search Donors**: Find available blood donors based on blood group and location.
- **Donation History**: Track your past donations with dates and locations.
- **View Requests**: Browse through active blood requests from other users.
- **Profile Management**: View and update your personal information and blood group.

### For Admins
- **Dashboard Stats**: Overview of total users, donors, and active requests.
- **Management**: Ability to monitor and manage the blood bank ecosystem.

## 🛠 Tech Stack

- **Language**: Java
- **UI Framework**: Android XML with Material Design components
- **Local Database**: SQLite (using `DatabaseHelper`)
- **Remote Database**: Firebase Realtime Database (for user accounts and synchronization)
- **Architecture**: MVC (Model-View-Controller)

## 📁 Project Structure

- `Activities`: Handles the UI and user interactions (e.g., `SignUpActivity`, `DashboardActivity`).
- `Adapters`: Bridges data sources to UI components like RecyclerView (e.g., `DonorAdapter`, `HistoryAdapter`).
- `Models`: Data classes for `Donor`, `Donation`, and `BloodRequest`.
- `DatabaseHelper`: Manages local SQLite operations for offline persistence and caching.

## ⚙️ Setup & Installation

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/blood-bank-app.git
   ```
2. **Open in Android Studio**:
   - File > Open > Select the project folder.
3. **Firebase Setup**:
   - Create a new project on the [Firebase Console](https://console.firebase.google.com/).
   - Add an Android App to your Firebase project with the package name `com.example.bloodbank`.
   - Download the `google-services.json` file and place it in the `app/` directory.
   - Enable **Realtime Database** in your Firebase project rules.
4. **Build and Run**:
   - Sync the project with Gradle files.
   - Run the app on an emulator or a physical Android device.

## 📸 Screenshots

*(Add your app screenshots here to make the README more visually appealing)*

## 🤝 Contributing

Contributions are welcome! If you have ideas for improvements or find any issues, feel free to open a Pull Request or create an Issue.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.
