package com.attendancetracker.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ClassInfo(
    val id: Int,
    val className: String,
    val subject: String,
    val grade: String,
    val totalStudents: Int,
    val present: Int,
    val absent: Int,
    val onDuty: Int,
    val schedule: String,
    val attendanceRate: Double
) : Parcelable
