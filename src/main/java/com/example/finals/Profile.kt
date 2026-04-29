package com.example.finals

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.finals.adapters.StudentAdapter
import com.example.finals.databinding.FragmentProfileBinding
import com.example.finals.models.Student
import com.example.finals.models.StudentViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView

class Profile : Fragment(R.layout.fragment_profile) {

private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    private lateinit var adapter: StudentAdapter
    private val viewModel: StudentViewModel by activityViewModels()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // call adapter
        adapter = StudentAdapter(viewModel.students)

        binding.recyclerStudents.layoutManager =
            LinearLayoutManager(requireContext())
        binding.recyclerStudents.adapter = adapter

        // nav
        binding.profileAdd.setOnClickListener {
            findNavController().navigate(R.id.addProfile)
        }

        // get data bundled by form in addprofile
            parentFragmentManager.setFragmentResultListener(
                "add_student",
                viewLifecycleOwner
            ) { _, bundle ->
                val student = bundle.getSerializable("student") as Student

                adapter.addStudent(student)
                binding.noState.visibility = GONE
            }
        }

    }

