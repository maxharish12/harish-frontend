import React from 'react';
import { LogOut, BookOpen, Users, CheckCircle, XCircle, Clock, Calendar, TrendingUp } from 'lucide-react';
import { mockClasses, getTeacherStats } from '../../data/mockData';

const TeacherDashboard = ({ user, onLogout }) => {
  const stats = getTeacherStats();

  const getAttendanceColor = (rate) => {
    if (rate >= 90) return 'text-green-400';
    if (rate >= 80) return 'text-yellow-400';
    return 'text-red-400';
  };

  const getAttendanceBg = (rate) => {
    if (rate >= 90) return 'bg-green-500/20';
    if (rate >= 80) return 'bg-yellow-500/20';
    return 'bg-red-500/20';
  };

  return (
    <div className="min-h-screen gradient-bg-teacher">
      {/* Header */}
      <header className="glass-effect p-6 shadow-lg">
        <div className="flex justify-between items-center">
          <div>
            <h1 className="text-3xl font-bold text-white">
              Welcome, {user.email.split('@')[0]}!
            </h1>
            <p className="text-white/80 mt-1">Teacher Dashboard - Manage Your Classes</p>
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
        {/* Overview Statistics */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Total Classes</p>
                <p className="text-3xl font-bold text-white">{stats.totalClasses}</p>
              </div>
              <BookOpen className="w-8 h-8 text-blue-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Total Students</p>
                <p className="text-3xl font-bold text-white">{stats.totalStudents}</p>
              </div>
              <Users className="w-8 h-8 text-purple-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Present Today</p>
                <p className="text-3xl font-bold text-green-400">{stats.totalPresent}</p>
              </div>
              <CheckCircle className="w-8 h-8 text-green-400" />
            </div>
          </div>

          <div className="glass-effect rounded-xl p-6 card-hover">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-white/70 text-sm">Absent Today</p>
                <p className="text-3xl font-bold text-red-400">{stats.totalAbsent}</p>
              </div>
              <XCircle className="w-8 h-8 text-red-400" />
            </div>
          </div>
        </div>

        {/* Class Cards */}
        <div className="mb-6">
          <h2 className="text-2xl font-bold text-white mb-6">Your Classes</h2>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {mockClasses.map((classItem) => (
              <div key={classItem.id} className="glass-effect rounded-xl p-6 card-hover">
                {/* Class Header */}
                <div className="flex items-start justify-between mb-4">
                  <div>
                    <h3 className="text-xl font-semibold text-white">{classItem.className}</h3>
                    <p className="text-white/70 text-sm">{classItem.subject}</p>
                    <p className="text-white/60 text-xs">{classItem.grade}</p>
                  </div>
                  <div className="text-right">
                    <div className="flex items-center gap-1 text-white/60 text-sm mb-1">
                      <Calendar className="w-4 h-4" />
                      <span>{classItem.schedule}</span>
                    </div>
                  </div>
                </div>

                {/* Student Count */}
                <div className="mb-4">
                  <div className="flex items-center gap-2 text-white/80 text-sm">
                    <Users className="w-4 h-4" />
                    <span>{classItem.totalStudents} students</span>
                  </div>
                </div>

                {/* Attendance Breakdown */}
                <div className="space-y-3 mb-4">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center gap-2">
                      <CheckCircle className="w-4 h-4 text-green-400" />
                      <span className="text-white/80 text-sm">Present</span>
                    </div>
                    <span className="text-green-400 font-semibold">{classItem.present}</span>
                  </div>

                  <div className="flex items-center justify-between">
                    <div className="flex items-center gap-2">
                      <XCircle className="w-4 h-4 text-red-400" />
                      <span className="text-white/80 text-sm">Absent</span>
                    </div>
                    <span className="text-red-400 font-semibold">{classItem.absent}</span>
                  </div>

                  <div className="flex items-center justify-between">
                    <div className="flex items-center gap-2">
                      <Clock className="w-4 h-4 text-blue-400" />
                      <span className="text-white/80 text-sm">On Duty</span>
                    </div>
                    <span className="text-blue-400 font-semibold">{classItem.onDuty}</span>
                  </div>
                </div>

                {/* Attendance Rate */}
                <div className="border-t border-white/10 pt-4">
                  <div className="flex items-center justify-between mb-2">
                    <div className="flex items-center gap-2">
                      <TrendingUp className="w-4 h-4 text-white/60" />
                      <span className="text-white/80 text-sm">Attendance Rate</span>
                    </div>
                    <span className={`font-bold ${getAttendanceColor(classItem.attendanceRate)}`}>
                      {classItem.attendanceRate}%
                    </span>
                  </div>
                  
                  {/* Progress Bar */}
                  <div className="w-full bg-white/10 rounded-full h-2">
                    <div 
                      className={`h-2 rounded-full transition-all duration-500 ${
                        classItem.attendanceRate >= 90 ? 'bg-gradient-to-r from-green-400 to-green-500' :
                        classItem.attendanceRate >= 80 ? 'bg-gradient-to-r from-yellow-400 to-yellow-500' :
                        'bg-gradient-to-r from-red-400 to-red-500'
                      }`}
                      style={{ width: `${classItem.attendanceRate}%` }}
                    ></div>
                  </div>
                </div>

                {/* Status Badge */}
                <div className="mt-4">
                  <span className={`inline-flex items-center px-3 py-1 rounded-full text-xs font-medium ${getAttendanceBg(classItem.attendanceRate)} ${
                    classItem.attendanceRate >= 90 ? 'text-green-300' :
                    classItem.attendanceRate >= 80 ? 'text-yellow-300' :
                    'text-red-300'
                  }`}>
                    {classItem.attendanceRate >= 90 ? 'Excellent' :
                     classItem.attendanceRate >= 80 ? 'Good' : 'Needs Attention'}
                  </span>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default TeacherDashboard;
