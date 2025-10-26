# Attendance Tracker - Android App (Kotlin + XML)

A modern, native Android application built with Kotlin and XML layouts, featuring beautiful gradient backgrounds and smooth animations.

## 🚀 Features

### 🔐 Authentication Interface
- **Modern Login/Register UI** with gradient backgrounds
- **Toggle between Login and Register** forms
- **Email-based user type detection** (student/teacher)
- **Smooth animations** and hover effects
- **Responsive design** for all screen sizes

### 👨‍🎓 Student Dashboard
- **Statistics Overview**: Total students, present, absent, on-duty counts
- **Interactive Student List**: Scrollable RecyclerView with color-coded status
- **Student Details Panel**: Selected student information with attendance metrics
- **Real-time Updates**: Click to view different student details

### 👨‍🏫 Teacher Dashboard
- **Overview Statistics**: Total classes, students, attendance metrics
- **Class Cards Grid**: Beautiful cards showing each class with:
  - Class information and schedule
  - Student counts and attendance breakdown
  - Attendance rate with color-coded indicators
  - Performance status badges

### 🎨 Design Features
- **Gradient Backgrounds**: Different gradients for each view
- **Glassmorphism Effects**: Semi-transparent cards with backdrop blur
- **Smooth Animations**: Fade-in, slide-up, and scale effects
- **Color-coded Status**: Green (present), Red (absent), Blue (on-duty)
- **Material Design**: Modern Android UI components

## 🛠️ Technical Stack

- **Kotlin** for business logic
- **XML Layouts** for UI design
- **RecyclerView** for lists
- **CardView** for modern card design
- **Material Design Components**
- **Gradient Drawables** for backgrounds
- **Custom Animations**

## 📱 Project Structure

```
app/src/main/
├── java/com/attendancetracker/
│   ├── data/
│   │   ├── model/
│   │   │   ├── Student.kt
│   │   │   └── ClassInfo.kt
│   │   └── MockData.kt
│   ├── ui/
│   │   ├── auth/
│   │   │   └── AuthActivity.kt
│   │   ├── student/
│   │   │   ├── StudentDashboardActivity.kt
│   │   │   └── StudentsAdapter.kt
│   │   └── teacher/
│   │       ├── TeacherDashboardActivity.kt
│   │       └── ClassesAdapter.kt
│   └── MainActivity.kt
├── res/
│   ├── layout/
│   │   ├── activity_auth.xml
│   │   ├── activity_student_dashboard.xml
│   │   ├── activity_teacher_dashboard.xml
│   │   ├── item_student.xml
│   │   └── item_class.xml
│   ├── drawable/
│   │   ├── gradient_*.xml (backgrounds)
│   │   ├── button_*.xml (buttons)
│   │   └── status_*.xml (status indicators)
│   └── values/
│       └── colors.xml
└── AndroidManifest.xml
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.8+

### Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd Attendance_Tracker-main
   ```

2. **Open in Android Studio:**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project folder

3. **Sync Project:**
   - Android Studio will automatically sync Gradle files
   - Wait for dependencies to download

4. **Run the App:**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon)
   - Or use `Shift + F10`

### Demo Usage

#### Login Instructions
- **Student Access**: Use email containing "student" (e.g., `john.student@school.com`)
- **Teacher Access**: Use email containing "teacher" (e.g., `jane.teacher@school.com`)
- **Password**: Any password works for demo

#### Navigation
- App automatically routes based on email content
- No manual navigation needed
- Logout returns to authentication screen

## 📱 Screenshots

### Authentication Screen
- Beautiful gradient background
- Toggle between Login/Register
- Email and password input fields
- Demo tip for user type detection

### Student Dashboard
- Statistics cards with emojis
- Student list with status indicators
- Student details panel with progress bar
- Color-coded attendance status

### Teacher Dashboard
- Overview statistics
- Class cards in grid layout
- Attendance breakdown per class
- Performance status indicators

## 🎨 Customization

### Colors and Themes
- Modify gradient backgrounds in `drawable/gradient_*.xml`
- Update color schemes in `values/colors.xml`
- Customize card styles in layout files

### Adding Features
- Extend mock data in `MockData.kt`
- Add new activities in `ui/` package
- Create new layouts in `res/layout/`
- Update navigation in `MainActivity.kt`

## 📊 Mock Data

The app includes comprehensive mock data:
- **8 Students** with various attendance statuses
- **4 Classes** with different subjects and schedules
- **Realistic Statistics** calculated dynamically
- **Attendance Rates** with color-coded indicators

## 🔧 Build Configuration

### Gradle Dependencies
- **AndroidX Core**: Latest stable
- **Material Design**: 1.11.0
- **RecyclerView**: Built-in AndroidX
- **CardView**: Built-in AndroidX

### Target SDK
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## 🚀 Performance

- **Optimized Layouts**: Efficient XML structure
- **RecyclerView**: Smooth scrolling for large lists
- **Memory Efficient**: Proper view recycling
- **Fast Loading**: Minimal startup time

## 📱 Device Support

- **Phones**: All screen sizes (small to large)
- **Tablets**: Responsive grid layouts
- **Orientations**: Portrait and landscape
- **Android Versions**: 7.0+ (API 24+)

## 🐛 Troubleshooting

### Common Issues

1. **Build Errors**
   - Clean and rebuild project
   - Sync Gradle files
   - Check Android SDK versions

2. **Layout Issues**
   - Verify XML syntax
   - Check drawable resources
   - Test on different screen sizes

3. **Runtime Crashes**
   - Check AndroidManifest.xml
   - Verify activity registrations
   - Test on different devices

### Debug Tips
- Use Android Studio's Layout Inspector
- Check Logcat for error messages
- Test on multiple device configurations

## 📄 License

This project is part of the Attendance Tracker system. See the main README for license information.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

---

**Note**: This is a frontend-only implementation with mock data. For production use, integrate with your backend API endpoints.
