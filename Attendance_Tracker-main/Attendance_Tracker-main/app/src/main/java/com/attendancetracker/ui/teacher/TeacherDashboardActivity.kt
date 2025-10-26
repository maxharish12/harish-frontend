package com.attendancetracker.ui.teacher

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.attendancetracker.R
import com.attendancetracker.data.MockData
import com.attendancetracker.ui.auth.AuthActivity

class TeacherDashboardActivity : AppCompatActivity() {
    
    private lateinit var welcomeText: TextView
    private lateinit var logoutButton: Button
    private lateinit var statsContainer: LinearLayout
    private lateinit var classesRecyclerView: RecyclerView
    
    private lateinit var classesAdapter: ClassesAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_dashboard)
        
        initViews()
        setupRecyclerView()
        loadData()
        setupClickListeners()
    }
    
    private fun initViews() {
        welcomeText = findViewById(R.id.tv_welcome)
        logoutButton = findViewById(R.id.btn_logout)
        statsContainer = findViewById(R.id.container_stats)
        classesRecyclerView = findViewById(R.id.rv_classes)
    }
    
    private fun setupRecyclerView() {
        classesAdapter = ClassesAdapter()
        classesRecyclerView.layoutManager = GridLayoutManager(this, 2)
        classesRecyclerView.adapter = classesAdapter
    }
    
    private fun loadData() {
        val userEmail = intent.getStringExtra("user_email") ?: "Teacher"
        welcomeText.text = "Welcome, ${userEmail.split("@")[0]}!"
        
        // Load statistics
        loadStatistics()
        
        // Load classes
        classesAdapter.updateClasses(MockData.classes)
    }
    
    private fun loadStatistics() {
        val stats = MockData.getTeacherStats()
        
        // Update stat cards
        findViewById<TextView>(R.id.tv_total_classes).text = stats.totalClasses.toString()
        findViewById<TextView>(R.id.tv_total_students).text = stats.totalStudents.toString()
        findViewById<TextView>(R.id.tv_total_present).text = stats.totalPresent.toString()
        findViewById<TextView>(R.id.tv_total_absent).text = stats.totalAbsent.toString()
    }
    
    private fun setupClickListeners() {
        logoutButton.setOnClickListener {
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
        }
    }
}
