package com.attendancetracker.ui.teacher

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.attendancetracker.R
import com.attendancetracker.data.model.ClassInfo

class ClassesAdapter : RecyclerView.Adapter<ClassesAdapter.ClassViewHolder>() {
    
    private var classes = listOf<ClassInfo>()
    
    fun updateClasses(newClasses: List<ClassInfo>) {
        classes = newClasses
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClassViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_class, parent, false)
        return ClassViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ClassViewHolder, position: Int) {
        holder.bind(classes[position])
    }
    
    override fun getItemCount(): Int = classes.size
    
    inner class ClassViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val classNameText: TextView = itemView.findViewById(R.id.tv_class_name)
        private val subjectText: TextView = itemView.findViewById(R.id.tv_subject)
        private val gradeText: TextView = itemView.findViewById(R.id.tv_grade)
        private val scheduleText: TextView = itemView.findViewById(R.id.tv_schedule)
        private val totalStudentsText: TextView = itemView.findViewById(R.id.tv_total_students)
        private val presentText: TextView = itemView.findViewById(R.id.tv_present)
        private val absentText: TextView = itemView.findViewById(R.id.tv_absent)
        private val onDutyText: TextView = itemView.findViewById(R.id.tv_on_duty)
        private val attendanceRateText: TextView = itemView.findViewById(R.id.tv_attendance_rate)
        private val statusText: TextView = itemView.findViewById(R.id.tv_status)
        
        fun bind(classInfo: ClassInfo) {
            classNameText.text = classInfo.className
            subjectText.text = classInfo.subject
            gradeText.text = classInfo.grade
            scheduleText.text = "🕒 ${classInfo.schedule}"
            totalStudentsText.text = "👥 ${classInfo.totalStudents} students"
            presentText.text = "✅ ${classInfo.present}"
            absentText.text = "❌ ${classInfo.absent}"
            onDutyText.text = "⏰ ${classInfo.onDuty}"
            attendanceRateText.text = "${classInfo.attendanceRate}%"
            
            // Set status based on attendance rate
            val (statusText, statusColor) = when {
                classInfo.attendanceRate >= 90 -> Pair("Excellent", R.color.green)
                classInfo.attendanceRate >= 80 -> Pair("Good", R.color.yellow)
                else -> Pair("Needs Attention", R.color.red)
            }
            
            this.statusText.text = statusText
            this.statusText.setTextColor(itemView.context.getColor(statusColor))
        }
    }
}
