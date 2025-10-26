# Attendance Tracker Frontend

A modern, responsive React frontend for the Attendance Tracker application with beautiful UI and smooth animations.

## Features

### 🔐 Authentication Interface
- Modern login/register interface with gradient backgrounds
- Smooth animations and hover effects
- Email-based user type detection (student/teacher)
- Responsive design for all devices

### 👨‍🎓 Student Dashboard
- **Statistics Overview**: Total students, present, absent, on-duty counts
- **Student List**: Scrollable list with color-coded status indicators
- **Student Details**: Selected student information with attendance metrics
- **Interactive Elements**: Click to view student details

### 👨‍🏫 Teacher Dashboard
- **Overview Statistics**: Total classes, students, attendance metrics
- **Class Cards**: Grid layout showing each class with:
  - Class information and schedule
  - Student counts and attendance breakdown
  - Attendance rate with color-coded indicators
  - Performance status badges

### 🎨 Design Features
- **Gradient Backgrounds**: Different gradients for each view
- **Glassmorphism Effects**: Backdrop blur and transparency
- **Smooth Animations**: Fade-in, slide-up, and scale effects
- **Hover Effects**: Cards scale and glow on hover
- **Responsive Design**: Mobile-first approach
- **Color-coded Status**: Green (present), Red (absent), Blue (on-duty)

## Tech Stack

- **React 18** with hooks (useState)
- **Tailwind CSS** for styling
- **Lucide React** for icons
- **Vite** for build tooling
- **No external routing libraries** (state-based navigation)

## Installation

1. **Install dependencies:**
   ```bash
   npm install
   ```

2. **Start development server:**
   ```bash
   npm run dev
   ```

3. **Open your browser:**
   Navigate to `http://localhost:3000`

## Usage

### Demo Login
- **Student Access**: Use any email containing "student" (e.g., `john.student@school.com`)
- **Teacher Access**: Use any email containing "teacher" (e.g., `jane.teacher@school.com`)
- **Password**: Any password will work for demo purposes

### Navigation
- The app automatically routes based on email content
- No manual routing needed - state management handles navigation
- Logout returns to authentication screen

## Project Structure

```
src/
├── components/
│   ├── Auth/
│   │   └── AuthScreen.jsx          # Login/Register interface
│   ├── Student/
│   │   └── StudentDashboard.jsx    # Student dashboard
│   └── Teacher/
│       └── TeacherDashboard.jsx   # Teacher dashboard
├── data/
│   └── mockData.js                # Mock data for students and classes
├── App.jsx                        # Main app component with routing
├── main.jsx                       # React entry point
└── index.css                      # Global styles and utilities
```

## Mock Data

The application includes comprehensive mock data:
- **8 Students** with various attendance statuses
- **4 Classes** with different subjects and schedules
- **Realistic Statistics** calculated dynamically
- **Attendance Rates** with color-coded indicators

## Customization

### Colors and Themes
- Modify gradient backgrounds in `index.css`
- Update color schemes in component files
- Customize glassmorphism effects

### Adding Features
- Extend mock data in `mockData.js`
- Add new components in respective folders
- Update routing logic in `App.jsx`

## Build for Production

```bash
npm run build
```

The built files will be in the `dist` directory.

## Browser Support

- Chrome (recommended)
- Firefox
- Safari
- Edge

## Performance

- Optimized for smooth animations
- Responsive images and layouts
- Efficient state management
- Fast loading with Vite

---

**Note**: This is a frontend-only implementation with mock data. For production use, integrate with your backend API endpoints.
