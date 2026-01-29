package com.example.studentsapp_ofek_shahar

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studentsapp_ofek_shahar.model.Student
import com.example.studentsapp_ofek_shahar.model.StudentRepository

class EditStudentActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etStudentId: EditText
    private lateinit var cbIsChecked: CheckBox
    private lateinit var btnSave: Button
    private lateinit var btnDelete: Button

    private var originalStudentId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_student)

        etStudentName = findViewById(R.id.etEditStudentName)
        etStudentId = findViewById(R.id.etEditStudentId)
        cbIsChecked = findViewById(R.id.cbEditIsChecked)
        btnSave = findViewById(R.id.btnEditSave)
        btnDelete = findViewById(R.id.btnEditDelete)

        originalStudentId = intent.getStringExtra("EXTRA_STUDENT_ID")

        if (originalStudentId == null) {
            Toast.makeText(this, "Student ID not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val student = StudentRepository.findStudentById(originalStudentId!!)
        if (student == null) {
            Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        etStudentName.setText(student.name)
        etStudentId.setText(student.id)
        cbIsChecked.isChecked = student.isChecked

        btnSave.setOnClickListener { saveChanges() }
        btnDelete.setOnClickListener { deleteStudent() }
    }

    private fun saveChanges() {
        val newName = etStudentName.text.toString()
        val newId = etStudentId.text.toString()
        val isChecked = cbIsChecked.isChecked

        if (newName.isBlank() || newId.isBlank()) {
            Toast.makeText(this, "Name and ID cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if the new ID is already taken by another student
        val existingStudent = StudentRepository.findStudentById(newId)
        if (existingStudent != null && newId != originalStudentId) {
            Toast.makeText(this, "Another student with this ID already exists", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedStudent = Student(newId, newName, isChecked, android.R.drawable.sym_def_app_icon)
        StudentRepository.updateStudent(originalStudentId!!, updatedStudent)

        returnToList()
    }

    private fun deleteStudent() {
        StudentRepository.deleteStudent(originalStudentId!!)
        returnToList()
    }

    private fun returnToList() {
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(intent)
        finish()
    }
}
