package com.attendancetracker.ui.student

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.attendancetracker.R
import com.attendancetracker.data.MockData
import com.attendancetracker.data.model.Student
import com.attendancetracker.ui.auth.AuthActivity

class StudentDashboardActivity : AppCompatActivity() {
    
    private lateinit var welcomeText: TextView
    private lateinit var logoutButton: Button
    private lateinit var statsContainer: LinearLayout
    private lateinit var studentsRecyclerView: RecyclerView
    private lateinit var studentDetailsContainer: LinearLayout
    private lateinit var selectedStudentName: TextView
    private lateinit var selectedStudentRoll: TextView
    private lateinit var selectedStudentStatus: TextView
    private lateinit var selectedStudentLastAbsent: TextView
    private lateinit var selectedStudentAttendance: TextView
    private lateinit var progressBar: View
    
    private lateinit var studentsAdapter: StudentsAdapter
    private var selectedStudent: Student? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_dashboard)
        
        initViews()
        setupRecyclerView()
        loadData()
        setupClickListeners()
    }
    
    private fun initViews() {
        welcomeText = findViewById(R.id.tv_welcome)
        logoutButton = findViewById(R.id.btn_logout)
        statsContainer = findViewById(R.id.container_stats)
        studentsRecyclerView = findViewById(R.id.rv_students)
        studentDetailsContainer = findViewById(R.id.container_student_details)
        selectedStudentName = findViewById(R.id.tv_selected_student_name)
        selectedStudentRoll = findViewById(R.id.tv_selected_student_roll)
        selectedStudentStatus = findViewById(R.id.tv_selected_student_status)
        selectedStudentLastAbsent = findViewById(R.id.tv_selected_student_last_absent)
        selectedStudentAttendance = findViewById(R.id.tv_selected_student_attendance)
        progressBar = findViewById(R.id.progress_bar)
    }
    
    private fun setupRecyclerView() {
        studentsAdapter = StudentsAdapter { student ->
            selectStudent(student)
        }
        studentsRecyclerView.layoutManager = LinearLayoutManager(this)
        studentsRecyclerView.adapter = studentsAdapter
    }
    
    private fun loadData() {
        val userEmail = intent.getStringExtra("user_email") ?: "Student"
        welcomeText.text = "Welcome, ${userEmail.split("@")[0]}!"
        
        // Load statistics
        loadStatistics()
        
        // Load students
        studentsAdapter.updateStudents(MockData.students)
        
        // Select first student by default
        if (MockData.students.isNotEmpty()) {
            selectStudent(MockData.students[0])
        }
    }
    
    private fun loadStatistics() {
        val stats = MockData.getStudentStats()
        
        // Update stat cards
        findViewById<TextView>(R.id.tv_total_students).text = stats.total.toString()
        findViewById<TextView>(R.id.tv_present_count).text = stats.present.toString()
        findViewById<TextView>(R.id.tv_absent_count).text = stats.absent.toString()
        findViewById<TextView>(R.id.tv_on_duty_count).text = stats.onDuty.toString()
    }
    
    private fun selectStudent(student: Student) {
        selectedStudent = student
        updateStudentDetails()
    }
    
    private fun updateStudentDetails() {
        selectedStudent?.let { student ->
            selectedStudentName.text = student.name
            selectedStudentRoll.text = "Roll: ${student.rollNo}"
            selectedStudentStatus.text = student.status.name.replace("_", " ")
            selectedStudentLastAbsent.text = "Last Absent: ${student.lastAbsent}"
            selectedStudentAttendance.text = "Attendance: ${student.attendanceRate}%"
            
            // Update progress bar
            val progressWidth = (student.attendanceRate * 2).toInt() // Scale to 200dp max
            progressBar.layoutParams.width = progressWidth
            progressBar.requestLayout()
        }
    }
    
    private fun setupClickListeners() {
        logoutButton.setOnClickListener {
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
        }
    }
}
