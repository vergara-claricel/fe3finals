package com.example.finals

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.finals.databinding.FragmentAddProfileBinding
import com.example.finals.databinding.FragmentProfileBinding
import com.example.finals.models.Student
import com.google.android.material.bottomnavigation.BottomNavigationView

class AddProfile : Fragment() {

    private lateinit var binding: FragmentAddProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentAddProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.profileBack.setOnClickListener {
            findNavController().navigate(R.id.profile)
        }

        binding.btnAddStudent.setOnClickListener {

            val student = Student(
                firstName = binding.etFirstName.text.toString(),
                lastName = binding.etLastName.text.toString(),
                section = binding.etSection.text.toString(),
                birthdate = binding.etBirthdate.text.toString(),
                address = binding.etAddress.text.toString(),
                contact = binding.etContact.text.toString(),
                dream = binding.etDream.text.toString()
            )

            val result = Bundle()
            result.putSerializable("student", student)

            parentFragmentManager.setFragmentResult("add_student", result)
            Log.d("ADAPTER", "added! ${student.firstName}")
            findNavController().popBackStack()
        }

    }


}