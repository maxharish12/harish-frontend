package com.attendancetracker.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.attendancetracker.R
import com.attendancetracker.ui.student.StudentDashboardActivity
import com.attendancetracker.ui.teacher.TeacherDashboardActivity

class AuthActivity : AppCompatActivity() {
    
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var registerButton: Button
    private lateinit var loginLayout: LinearLayout
    private lateinit var registerLayout: LinearLayout
    private lateinit var toggleText: TextView
    private lateinit var loginToggleButton: Button
    private lateinit var registerToggleButton: Button
    
    private var isLoginMode = true
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)
        
        initViews()
        setupClickListeners()
        showLoginForm()
    }
    
    private fun initViews() {
        emailEditText = findViewById(R.id.et_email)
        passwordEditText = findViewById(R.id.et_password)
        loginButton = findViewById(R.id.btn_login)
        registerButton = findViewById(R.id.btn_register)
        loginLayout = findViewById(R.id.layout_login)
        registerLayout = findViewById(R.id.layout_register)
        toggleText = findViewById(R.id.tv_toggle)
        loginToggleButton = findViewById(R.id.btn_login_toggle)
        registerToggleButton = findViewById(R.id.btn_register_toggle)
    }
    
    private fun setupClickListeners() {
        loginButton.setOnClickListener { handleLogin() }
        registerButton.setOnClickListener { handleRegister() }
        toggleText.setOnClickListener { toggleMode() }
        loginToggleButton.setOnClickListener { 
            isLoginMode = true
            showLoginForm()
        }
        registerToggleButton.setOnClickListener { 
            isLoginMode = false
            showRegisterForm()
        }
    }
    
    private fun toggleMode() {
        isLoginMode = !isLoginMode
        if (isLoginMode) {
            showLoginForm()
        } else {
            showRegisterForm()
        }
    }
    
    private fun showLoginForm() {
        loginLayout.visibility = View.VISIBLE
        registerLayout.visibility = View.GONE
        toggleText.text = "Don't have an account? Register"
        loginToggleButton.background = getDrawable(R.drawable.toggle_button_selected)
        registerToggleButton.background = getDrawable(R.drawable.toggle_button_unselected)
    }
    
    private fun showRegisterForm() {
        loginLayout.visibility = View.GONE
        registerLayout.visibility = View.VISIBLE
        toggleText.text = "Already have an account? Login"
        loginToggleButton.background = getDrawable(R.drawable.toggle_button_unselected)
        registerToggleButton.background = getDrawable(R.drawable.toggle_button_selected)
    }
    
    private fun handleLogin() {
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()
        
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }
        
        val userType = if (email.lowercase().contains("student")) "student" else "teacher"
        navigateToDashboard(userType, email)
    }
    
    private fun handleRegister() {
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()
        
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }
        
        val userType = if (email.lowercase().contains("student")) "student" else "teacher"
        navigateToDashboard(userType, email)
    }
    
    private fun navigateToDashboard(userType: String, email: String) {
        val intent = if (userType == "student") {
            Intent(this, StudentDashboardActivity::class.java)
        } else {
            Intent(this, TeacherDashboardActivity::class.java)
        }
        intent.putExtra("user_email", email)
        startActivity(intent)
        finish()
    }
}
