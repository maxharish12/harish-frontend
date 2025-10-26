package com.attendancetracker.data

import com.attendancetracker.data.model.ClassInfo
import com.attendancetracker.data.model.Student
import com.attendancetracker.data.model.StudentStatus

object MockData {
    
    val students = listOf(
        Student(1, "Alice Johnson", "ST001", StudentStatus.PRESENT, "2024-01-15", 92, "Grade 10A"),
        Student(2, "Bob Smith", "ST002", StudentStatus.ABSENT, "2024-01-20", 78, "Grade 10A"),
        Student(3, "Charlie Brown", "ST003", StudentStatus.ON_DUTY, "2024-01-10", 95, "Grade 10A"),
        Student(4, "Diana Prince", "ST004", StudentStatus.PRESENT, "2024-01-18", 88, "Grade 10A"),
        Student(5, "Ethan Hunt", "ST005", StudentStatus.PRESENT, "2024-01-12", 91, "Grade 10A"),
        Student(6, "Fiona Green", "ST006", StudentStatus.ABSENT, "2024-01-21", 85, "Grade 10A"),
        Student(7, "George Wilson", "ST007", StudentStatus.PRESENT, "2024-01-14", 89, "Grade 10A"),
        Student(8, "Hannah Davis", "ST008", StudentStatus.ON_DUTY, "2024-01-08", 94, "Grade 10A")
    )
    
    val classes = listOf(
        ClassInfo(1, "Mathematics", "Algebra & Geometry", "Grade 10A", 8, 5, 2, 1, "9:00 AM - 10:00 AM", 87.5),
        ClassInfo(2, "Science", "Physics & Chemistry", "Grade 10B", 12, 10, 1, 1, "10:30 AM - 11:30 AM", 91.7),
        ClassInfo(3, "English", "Literature & Grammar", "Grade 10A", 8, 7, 0, 1, "2:00 PM - 3:00 PM", 100.0),
        ClassInfo(4, "History", "World History", "Grade 10C", 15, 12, 2, 1, "3:30 PM - 4:30 PM", 86.7)
    )
    
    fun getStudentStats(): StudentStats {
        val total = students.size
        val present = students.count { it.status == StudentStatus.PRESENT }
        val absent = students.count { it.status == StudentStatus.ABSENT }
        val onDuty = students.count { it.status == StudentStatus.ON_DUTY }
        
        return StudentStats(total, present, absent, onDuty)
    }
    
    fun getTeacherStats(): TeacherStats {
        val totalClasses = classes.size
        val totalStudents = classes.sumOf { it.totalStudents }
        val totalPresent = classes.sumOf { it.present }
        val totalAbsent = classes.sumOf { it.absent }
        
        return TeacherStats(totalClasses, totalStudents, totalPresent, totalAbsent)
    }
}

data class StudentStats(
    val total: Int,
    val present: Int,
    val absent: Int,
    val onDuty: Int
)

data class TeacherStats(
    val totalClasses: Int,
    val totalStudents: Int,
    val totalPresent: Int,
    val totalAbsent: Int
)
