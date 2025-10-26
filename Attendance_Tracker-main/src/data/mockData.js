// Mock data for students
export const mockStudents = [
  {
    id: 1,
    name: "Alice Johnson",
    rollNo: "ST001",
    status: "present",
    lastAbsent: "2024-01-15",
    attendanceRate: 92,
    class: "Grade 10A"
  },
  {
    id: 2,
    name: "Bob Smith",
    rollNo: "ST002", 
    status: "absent",
    lastAbsent: "2024-01-20",
    attendanceRate: 78,
    class: "Grade 10A"
  },
  {
    id: 3,
    name: "Charlie Brown",
    rollNo: "ST003",
    status: "on-duty",
    lastAbsent: "2024-01-10",
    attendanceRate: 95,
    class: "Grade 10A"
  },
  {
    id: 4,
    name: "Diana Prince",
    rollNo: "ST004",
    status: "present",
    lastAbsent: "2024-01-18",
    attendanceRate: 88,
    class: "Grade 10A"
  },
  {
    id: 5,
    name: "Ethan Hunt",
    rollNo: "ST005",
    status: "present",
    lastAbsent: "2024-01-12",
    attendanceRate: 91,
    class: "Grade 10A"
  },
  {
    id: 6,
    name: "Fiona Green",
    rollNo: "ST006",
    status: "absent",
    lastAbsent: "2024-01-21",
    attendanceRate: 85,
    class: "Grade 10A"
  },
  {
    id: 7,
    name: "George Wilson",
    rollNo: "ST007",
    status: "present",
    lastAbsent: "2024-01-14",
    attendanceRate: 89,
    class: "Grade 10A"
  },
  {
    id: 8,
    name: "Hannah Davis",
    rollNo: "ST008",
    status: "on-duty",
    lastAbsent: "2024-01-08",
    attendanceRate: 94,
    class: "Grade 10A"
  }
];

// Mock data for classes
export const mockClasses = [
  {
    id: 1,
    className: "Mathematics",
    subject: "Algebra & Geometry",
    grade: "Grade 10A",
    totalStudents: 8,
    present: 5,
    absent: 2,
    onDuty: 1,
    schedule: "9:00 AM - 10:00 AM",
    attendanceRate: 87.5
  },
  {
    id: 2,
    className: "Science",
    subject: "Physics & Chemistry", 
    grade: "Grade 10B",
    totalStudents: 12,
    present: 10,
    absent: 1,
    onDuty: 1,
    schedule: "10:30 AM - 11:30 AM",
    attendanceRate: 91.7
  },
  {
    id: 3,
    className: "English",
    subject: "Literature & Grammar",
    grade: "Grade 10A",
    totalStudents: 8,
    present: 7,
    absent: 0,
    onDuty: 1,
    schedule: "2:00 PM - 3:00 PM",
    attendanceRate: 100
  },
  {
    id: 4,
    className: "History",
    subject: "World History",
    grade: "Grade 10C",
    totalStudents: 15,
    present: 12,
    absent: 2,
    onDuty: 1,
    schedule: "3:30 PM - 4:30 PM",
    attendanceRate: 86.7
  }
];

// Calculate statistics
export const getStudentStats = () => {
  const total = mockStudents.length;
  const present = mockStudents.filter(s => s.status === 'present').length;
  const absent = mockStudents.filter(s => s.status === 'absent').length;
  const onDuty = mockStudents.filter(s => s.status === 'on-duty').length;
  
  return { total, present, absent, onDuty };
};

export const getTeacherStats = () => {
  const totalClasses = mockClasses.length;
  const totalStudents = mockClasses.reduce((sum, cls) => sum + cls.totalStudents, 0);
  const totalPresent = mockClasses.reduce((sum, cls) => sum + cls.present, 0);
  const totalAbsent = mockClasses.reduce((sum, cls) => sum + cls.absent, 0);
  
  return { totalClasses, totalStudents, totalPresent, totalAbsent };
};
