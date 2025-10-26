package com.attendancetracker.ui.student

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.attendancetracker.R
import com.attendancetracker.data.model.Student
import com.attendancetracker.data.model.StudentStatus

class StudentsAdapter(
    private val onStudentClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentsAdapter.StudentViewHolder>() {
    
    private var students = listOf<Student>()
    
    fun updateStudents(newStudents: List<Student>) {
        students = newStudents
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(students[position])
    }
    
    override fun getItemCount(): Int = students.size
    
    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameText: TextView = itemView.findViewById(R.id.tv_student_name)
        private val rollText: TextView = itemView.findViewById(R.id.tv_student_roll)
        private val statusText: TextView = itemView.findViewById(R.id.tv_student_status)
        private val statusIndicator: View = itemView.findViewById(R.id.view_status_indicator)
        
        fun bind(student: Student) {
            nameText.text = student.name
            rollText.text = "Roll: ${student.rollNo}"
            statusText.text = student.status.name.replace("_", " ")
            
            // Set status indicator color
            val statusColor = when (student.status) {
                StudentStatus.PRESENT -> R.color.green
                StudentStatus.ABSENT -> R.color.red
                StudentStatus.ON_DUTY -> R.color.blue
            }
            statusIndicator.setBackgroundColor(
                itemView.context.getColor(statusColor)
            )
            
            itemView.setOnClickListener {
                onStudentClick(student)
            }
        }
    }
}
