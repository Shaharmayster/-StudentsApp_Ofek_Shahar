package com.example.studentsapp_ofek_shahar

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp_ofek_shahar.model.Student
import com.example.studentsapp_ofek_shahar.model.StudentRepository

class NewStudentActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etStudentId: EditText
    private lateinit var cbIsChecked: CheckBox
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_student)

        etStudentName = findViewById(R.id.etStudentName)
        etStudentId = findViewById(R.id.etStudentId)
        cbIsChecked = findViewById(R.id.cbIsChecked)
        btnSave = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            saveStudent()
        }
    }

    private fun saveStudent() {
        val name = etStudentName.text.toString()
        val id = etStudentId.text.toString()
        val isChecked = cbIsChecked.isChecked

        if (name.isBlank() || id.isBlank()) {
            Toast.makeText(this, "Name and ID cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        if (StudentRepository.findStudentById(id) != null) {
            Toast.makeText(this, "A student with this ID already exists", Toast.LENGTH_SHORT).show()
            return
        }

        val newStudent = Student(id, name, isChecked, android.R.drawable.sym_def_app_icon)
        StudentRepository.addStudent(newStudent)

        finish()
    }
}
