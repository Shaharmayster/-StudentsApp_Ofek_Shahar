package com.example.studentsapp_ofek_shahar

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp_ofek_shahar.model.StudentRepository

class StudentDetailsActivity : AppCompatActivity() {

    private lateinit var imgAvatar: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvId: TextView
    private lateinit var cbChecked: CheckBox
    private lateinit var btnEdit: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        imgAvatar = findViewById(R.id.imgAvatarDetails)
        tvName = findViewById(R.id.tvNameDetails)
        tvId = findViewById(R.id.tvIdDetails)
        cbChecked = findViewById(R.id.cbCheckedDetails)
        btnEdit = findViewById(R.id.btnEdit)
        btnBack = findViewById(R.id.btnBack)

        val studentId = intent.getStringExtra("EXTRA_STUDENT_ID")

        if (studentId == null) {
            Toast.makeText(this, "Student ID not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val student = StudentRepository.findStudentById(studentId)

        if (student == null) {
            Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        imgAvatar.setImageResource(student.avatar)
        tvName.text = student.name
        tvId.text = student.id
        cbChecked.isChecked = student.isChecked
        cbChecked.isEnabled = false

        // Connect BOTH buttons to their actions
        btnEdit.setOnClickListener {
            val intent = Intent(this, EditStudentActivity::class.java)
            intent.putExtra("EXTRA_STUDENT_ID", studentId)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
