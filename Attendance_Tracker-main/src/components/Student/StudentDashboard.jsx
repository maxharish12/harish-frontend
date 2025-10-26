import React, { useState } from 'react';
import { LogOut, Users, CheckCircle, XCircle, Clock, User, Calendar, TrendingUp } from 'lucide-react';
import { mockStudents, getStudentStats } from '../../data/mockData';

const StudentDashboard = ({ user, onLogout }) => {
  const [selectedStudent, setSelectedStudent] = useState(mockStudents[0]);
  const stats = getStudentStats();

  const getStatusColor = (status) => {
    switch (status) {
      case 'present': return 'bg-green-500';
      case 'absent': return 'bg-red-500';
      case 'on-duty': return 'bg-blue-500';
      default: return 'bg-gray-500';
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'present': return <CheckCircle className="w-4 h-4" />;
      case 'absent': return <XCircle className="w-4 h-4" />;
      case 'on-duty': return <Clock className="w-4 h-4" />;
      default: return <User className="w-4 h-4" />;
    }
  };

  return (
    <div className="min-h-screen gradient-bg-student">
      {/* Header */}
      <header className="glass-effect p-6 shadow-lg">
        <div className="flex justify-between items-center">
          <div>
            <h1 className="text-3xl font-bold text-white">
              Welcome, {user.email.split('@')[0]}!
            </h1>
            <p className="text-white/80 mt-1">Grade 10A - Class Dashboard</p>
          </div>
          <button
            onClick={onLogout}
            className="btn-secondary flex items-center gap-2"
          >
            <LogOut className="w-5 h-5" />
            Logout
          </button>
        </div>
      </header>

      <div className="p-6">
        {/* Statistics Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Total Students</p>
                <p className="text-3xl font-bold text-white">{stats.total}</p>
              </div>
              <Users className="w-8 h-8 text-blue-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Present</p>
                <p className="text-3xl font-bold text-green-400">{stats.present}</p>
              </div>
              <CheckCircle className="w-8 h-8 text-green-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Absent</p>
                <p className="text-3xl font-bold text-red-400">{stats.absent}</p>
              </div>
              <XCircle className="w-8 h-8 text-red-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">On Duty</p>
                <p className="text-3xl font-bold text-blue-400">{stats.onDuty}</p>
              </div>
              <Clock className="w-8 h-8 text-blue-400" />
            </div>
          </div>
        </div>

        {/* Main Content */}
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
          {/* Student List */}
          <div className="lg:col-span-2">
            <div className="glass-effect rounded-xl p-6">
              <h2 className="text-xl font-semibold text-white mb-4">Class Students</h2>
              <div className="space-y-3 max-h-96 overflow-y-auto">
                {mockStudents.map((student) => (
                  <div
                    key={student.id}
                    onClick={() => setSelectedStudent(student)}
                    className={`p-4 rounded-lg cursor-pointer transition-all duration-300 hover:bg-white/10 ${
                      selectedStudent?.id === student.id ? 'bg-white/20' : 'bg-white/5'
                    }`}
                  >
                    <div className="flex items-center justify-between">
                      <div className="flex items-center gap-3">
                        <div className={`w-3 h-3 rounded-full ${getStatusColor(student.status)}`}></div>
                        <div>
                          <p className="text-white font-medium">{student.name}</p>
                          <p className="text-white/60 text-sm">Roll: {student.rollNo}</p>
                        </div>
                      </div>
                      <div className="flex items-center gap-2">
                        <span className={`px-3 py-1 rounded-full text-xs font-medium ${
                          student.status === 'present' ? 'bg-green-500/20 text-green-300' :
                          student.status === 'absent' ? 'bg-red-500/20 text-red-300' :
                          'bg-blue-500/20 text-blue-300'
                        }`}>
                          {student.status.charAt(0).toUpperCase() + student.status.slice(1)}
                        </span>
                        {getStatusIcon(student.status)}
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </div>

          {/* Student Details */}
          <div className="lg:col-span-1">
            <div className="glass-effect rounded-xl p-6">
              <h2 className="text-xl font-semibold text-white mb-4">Student Details</h2>
              {selectedStudent && (
                <div className="space-y-6">
                  {/* Student Info */}
                  <div className="text-center">
                    <div className="w-20 h-20 bg-white/20 rounded-full flex items-center justify-center mx-auto mb-4">
                      <User className="w-10 h-10 text-white" />
                    </div>
                    <h3 className="text-lg font-semibold text-white">{selectedStudent.name}</h3>
                    <p className="text-white/60">Roll: {selectedStudent.rollNo}</p>
                    <p className="text-white/60">{selectedStudent.class}</p>
                  </div>

                  {/* Status */}
                  <div className="text-center">
                    <div className={`inline-flex items-center gap-2 px-4 py-2 rounded-full ${
                      selectedStudent.status === 'present' ? 'bg-green-500/20 text-green-300' :
                      selectedStudent.status === 'absent' ? 'bg-red-500/20 text-red-300' :
                      'bg-blue-500/20 text-blue-300'
                    }`}>
                      {getStatusIcon(selectedStudent.status)}
                      <span className="font-medium">
                        {selectedStudent.status.charAt(0).toUpperCase() + selectedStudent.status.slice(1)}
                      </span>
                    </div>
                  </div>

                  {/* Details */}
                  <div className="space-y-4">
                    <div className="flex items-center justify-between">
                      <div className="flex items-center gap-2">
                        <Calendar className="w-4 h-4 text-white/60" />
                        <span className="text-white/80 text-sm">Last Absent:</span>
                      </div>
                      <span className="text-white text-sm">{selectedStudent.lastAbsent}</span>
                    </div>

                    <div className="flex items-center justify-between">
                      <div className="flex items-center gap-2">
                        <TrendingUp className="w-4 h-4 text-white/60" />
                        <span className="text-white/80 text-sm">Attendance Rate:</span>
                      </div>
                      <span className="text-white text-sm font-semibold">{selectedStudent.attendanceRate}%</span>
                    </div>
                  </div>

                  {/* Progress Bar */}
                  <div>
                    <div className="flex justify-between text-sm text-white/60 mb-2">
                      <span>Attendance Progress</span>
                      <span>{selectedStudent.attendanceRate}%</span>
                    </div>
                    <div className="w-full bg-white/10 rounded-full h-2">
                      <div 
                        className="bg-gradient-to-r from-green-400 to-blue-400 h-2 rounded-full transition-all duration-500"
                        style={{ width: `${selectedStudent.attendanceRate}%` }}
                      ></div>
                    </div>
                  </div>
                </div>
              )}
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default StudentDashboard;
