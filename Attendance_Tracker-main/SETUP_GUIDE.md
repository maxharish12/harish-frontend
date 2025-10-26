# Setup Guide for Attendance Tracker Frontend

## Prerequisites

Before running this application, you need to have Node.js and npm installed on your system.

### Installing Node.js and npm

1. **Download Node.js:**
   - Go to [https://nodejs.org/](https://nodejs.org/)
   - Download the LTS version for Windows
   - Run the installer and follow the setup wizard

2. **Verify Installation:**
   ```bash
   node --version
   npm --version
   ```

## Project Setup

### Option 1: Automatic Setup (Windows)
1. Double-click `setup.bat` to run the automatic setup script
2. Follow the on-screen instructions

### Option 2: Manual Setup
1. **Open Command Prompt or PowerShell**
2. **Navigate to the project directory:**
   ```bash
   cd "D:\attendence tracker\Attendance_Tracker-main"
   ```

3. **Install dependencies:**
   ```bash
   npm install
   ```

4. **Start the development server:**
   ```bash
   npm run dev
   ```

5. **Open your browser:**
   - Navigate to `http://localhost:3000`
   - The application should load automatically

## Demo Usage

### Login Instructions
1. **For Student Dashboard:**
   - Email: `john.student@school.com` (or any email containing "student")
   - Password: `password123` (any password works)

2. **For Teacher Dashboard:**
   - Email: `jane.teacher@school.com` (or any email containing "teacher")
   - Password: `password123` (any password works)

### Features to Test
- **Authentication:** Toggle between Login/Register forms
- **Student Dashboard:** View statistics, click on students to see details
- **Teacher Dashboard:** Browse class cards with attendance metrics
- **Responsive Design:** Resize browser window to test mobile layout
- **Animations:** Hover over cards and buttons to see effects

## Troubleshooting

### Common Issues

1. **"npm is not recognized"**
   - Solution: Install Node.js from [nodejs.org](https://nodejs.org/)

2. **Port 3000 already in use**
   - Solution: Kill the process using port 3000 or change port in `vite.config.js`

3. **Dependencies installation fails**
   - Solution: Clear npm cache: `npm cache clean --force`
   - Then run: `npm install`

4. **Application doesn't load**
   - Solution: Check browser console for errors
   - Ensure all dependencies are installed correctly

### Alternative Ports
If port 3000 is busy, you can modify `vite.config.js`:
```javascript
server: {
  port: 3001, // Change to any available port
  open: true
}
```

## File Structure

```
Attendance_Tracker-main/
├── src/
│   ├── components/
│   │   ├── Auth/AuthScreen.jsx
│   │   ├── Student/StudentDashboard.jsx
│   │   └── Teacher/TeacherDashboard.jsx
│   ├── data/mockData.js
│   ├── App.jsx
│   ├── main.jsx
│   └── index.css
├── package.json
├── vite.config.js
├── tailwind.config.js
└── README.md
```

## Development Commands

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build

## Support

If you encounter any issues:
1. Check the browser console for error messages
2. Ensure all dependencies are installed
3. Verify Node.js and npm are properly installed
4. Try clearing npm cache and reinstalling dependencies

---

**Note:** This is a frontend-only application with mock data. For production use, integrate with your backend API.
