import React, { useState } from 'react';
import AuthScreen from './components/Auth/AuthScreen';
import StudentDashboard from './components/Student/StudentDashboard';
import TeacherDashboard from './components/Teacher/TeacherDashboard';

function App() {
  const [user, setUser] = useState(null);
  const [isLoading, setIsLoading] = useState(false);

  const handleLogin = async (loginData) => {
    setIsLoading(true);
    
    // Simulate API call delay
    await new Promise(resolve => setTimeout(resolve, 1000));
    
    setUser(loginData);
    setIsLoading(false);
  };

  const handleLogout = () => {
    setUser(null);
  };

  // Show loading state
  if (isLoading) {
    return (
      <div className="min-h-screen gradient-bg-auth flex items-center justify-center">
        <div className="glass-effect rounded-2xl p-8 text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-white mx-auto mb-4"></div>
          <p className="text-white text-lg">Signing you in...</p>
        </div>
      </div>
    );
  }

  // Show appropriate dashboard based on user type
  if (user) {
    if (user.userType === 'student') {
      return <StudentDashboard user={user} onLogout={handleLogout} />;
    } else {
      return <TeacherDashboard user={user} onLogout={handleLogout} />;
    }
  }

  // Show auth screen if no user
  return <AuthScreen onLogin={handleLogin} />;
}

export default App;
