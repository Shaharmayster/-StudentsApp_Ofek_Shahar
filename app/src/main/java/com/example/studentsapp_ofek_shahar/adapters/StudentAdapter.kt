package com.example.studentsapp_ofek_shahar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentsapp_ofek_shahar.R
import com.example.studentsapp_ofek_shahar.model.Student
import com.example.studentsapp_ofek_shahar.model.StudentRepository

class StudentAdapter(
    private var students: List<Student>,
    private val onStudentClick: (studentId: String) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val avatar: ImageView = itemView.findViewById(R.id.imgAvatar)
        val name: TextView = itemView.findViewById(R.id.tvName)
        val id: TextView = itemView.findViewById(R.id.tvId)
        val checked: CheckBox = itemView.findViewById(R.id.cbChecked)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.student_list_item, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.name.text = student.name
        holder.id.text = student.id
        holder.avatar.setImageResource(student.avatar)

        // --- FINAL STEP: CheckBox LOGIC START ---

        // Make the checkbox clickable again (it was disabled in a previous step's XML)
        holder.checked.isClickable = true
        holder.checked.isFocusable = true

        // 1. Clear any existing listener to prevent unexpected behavior from recycled views.
        holder.checked.setOnCheckedChangeListener(null)

        // 2. Set the current checked state based on the student's data model.
        holder.checked.isChecked = student.isChecked

        // 3. Set a new listener to update the repository when the user toggles the checkbox.
        holder.checked.setOnCheckedChangeListener { _, isChecked ->
            // Update the student object's state in the local list
            student.isChecked = isChecked
            // Persist the change in the central repository
            StudentRepository.updateStudent(student.id, student)
        }
        // --- FINAL STEP: CheckBox LOGIC END ---

        // Row click listener remains unchanged
        holder.itemView.setOnClickListener {
            onStudentClick(student.id)
        }
    }

    override fun getItemCount(): Int {
        return students.size
    }

    fun updateData(newStudents: List<Student>) {
        students = newStudents
        notifyDataSetChanged()
    }
}
