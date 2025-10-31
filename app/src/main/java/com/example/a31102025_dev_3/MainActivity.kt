package com.example.a31102025_dev_3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.example.a31102025_dev_3.databinding.ActivityMainBinding
import com.example.a31102025_dev_3.fragments.ExploreFragment
import com.example.a31102025_dev_3.fragments.HomeFragment
import com.example.a31102025_dev_3.fragments.ProfileFragment
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    val fList = listOf(HomeFragment(), ExploreFragment(), ProfileFragment())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {

            val vpAdapter = ViewPagerAdapter(this@MainActivity,fList)
            vp.adapter = vpAdapter

            val tList = listOf("Home", "Explore", "Profile")

            TabLayoutMediator(tabLayout, vp) { tab, position ->
                tab.text = tList[position]
            }.attach()

        }
    }
}