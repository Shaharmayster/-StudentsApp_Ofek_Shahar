package com.example.studentsapp_ofek_shahar

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentsapp_ofek_shahar.adapters.StudentAdapter
import com.example.studentsapp_ofek_shahar.model.StudentRepository

class MainActivity : AppCompatActivity() {

    private lateinit var rvStudents: RecyclerView
    private lateinit var btnAdd: Button
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvStudents = findViewById(R.id.rvStudents)
        btnAdd = findViewById(R.id.btnAdd)

        // --- FIX START ---
        // The adapter now takes a function to handle row clicks
        adapter = StudentAdapter(StudentRepository.getAllStudents()) { studentId ->
            val intent = Intent(this, StudentDetailsActivity::class.java)
            intent.putExtra("EXTRA_STUDENT_ID", studentId)
            startActivity(intent)
        }
        // --- FIX END ---

        rvStudents.adapter = adapter
        rvStudents.layoutManager = LinearLayoutManager(this)

        btnAdd.setOnClickListener {
            val intent = Intent(this, NewStudentActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh the list with the latest data from the repository
        adapter.updateData(StudentRepository.getAllStudents())
    }
}
