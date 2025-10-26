package com.attendancetracker.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Student(
    val id: Int,
    val name: String,
    val rollNo: String,
    val status: StudentStatus,
    val lastAbsent: String,
    val attendanceRate: Int,
    val className: String
) : Parcelable

enum class StudentStatus {
    PRESENT, ABSENT, ON_DUTY
}
