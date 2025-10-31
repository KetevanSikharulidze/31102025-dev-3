package com.example.a31102025_dev_3.fragments

import android.os.Binder
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a31102025_dev_3.R
import com.example.a31102025_dev_3.RecyclerViewAdapter
import com.example.a31102025_dev_3.databinding.FragmentHomeBinding
import com.example.a31102025_dev_3.models.UserPost

class HomeFragment : Fragment() {

    lateinit var binding: FragmentHomeBinding
    lateinit var rvAdapter : RecyclerViewAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)
        rvAdapter = RecyclerViewAdapter()
        rv.adapter = rvAdapter
//        rv.layoutManager = GridLayoutManager(requireContext(),3)
        rv.layoutManager = LinearLayoutManager(requireContext())


        rvAdapter.submitList(
            listOf(
                UserPost("User16254","post post post post post post post post post post post post post ","https://images.unsplash.com/photo-1461023058943-07fcbe16d735?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8N3x8Y29mZmVlfGVufDB8fDB8fHww&auto=format&fit=crop&q=60&w=500"),
                UserPost("DifferentUser2","Good Morning!","https://plus.unsplash.com/premium_photo-1672116452571-896980a801c8?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8Y2l0eXxlbnwwfHwwfHx8MA%3D%3D&auto=format&fit=crop&q=60&w=500"),
                UserPost("user92", "cafe","https://images.unsplash.com/photo-1761833199030-3e2c34a76523?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxmZWF0dXJlZC1waG90b3MtZmVlZHw0fHx8ZW58MHx8fHx8&auto=format&fit=crop&q=60&w=500"),
                UserPost("user001","baloon!","https://images.unsplash.com/photo-1761828122700-11b752d69a88?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxmZWF0dXJlZC1waG90b3MtZmVlZHw3fHx8ZW58MHx8fHx8&auto=format&fit=crop&q=60&w=500")

            )
        )

    }

}