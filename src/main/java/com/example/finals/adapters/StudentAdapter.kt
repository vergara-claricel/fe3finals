package com.example.finals.adapters

import android.util.Log
import com.example.finals.R
import com.example.finals.models.Student
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val studentList: MutableList<Student> // where data comes from
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    // finds recycler view and holds the name and section
    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvName)
        val section: TextView = itemView.findViewById(R.id.tvSection)
    }

    // card creation
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student, parent, false)
        return StudentViewHolder(view)
    }

    // where data is put into the card
    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = studentList[position]

        holder.name.text = "${student.firstName} ${student.lastName}"
        holder.section.text = student.section
    }

    // how many ganorn
    override fun getItemCount(): Int = studentList.size

    fun addStudent(student: Student) {
        // put student in list and update the recycler view
        studentList.add(student)
        Log.d("ADAPTER", "Added: ${student.firstName}")
        notifyItemInserted(studentList.size - 1)
    }
}