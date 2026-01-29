package com.example.studentsapp_ofek_shahar.model

object StudentRepository {

    private val students = mutableListOf<Student>()

    init {
        // Add initial hardcoded data
        students.add(Student("111", "Ofek Asido", false, android.R.drawable.sym_def_app_icon))
        students.add(Student("222", "Shahar Yacobi", true, android.R.drawable.sym_def_app_icon))
        students.add(Student("333", "Yarden Shapira", false, android.R.drawable.sym_def_app_icon))
    }

    fun getAllStudents(): List<Student> {
        return students.toList()
    }

    fun findStudentById(id: String): Student? {
        return students.find { it.id == id }
    }

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun updateStudent(oldId: String, updatedStudent: Student): Boolean {
        val studentIndex = students.indexOfFirst { it.id == oldId }
        if (studentIndex != -1) {
            students[studentIndex] = updatedStudent
            return true
        }
        return false
    }

    fun deleteStudent(id: String): Boolean {
        return students.removeIf { it.id == id }
    }
}
