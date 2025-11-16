package com.example.doannhom

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.doannhom.databinding.ActivityMainBinding
import com.example.doannhom.fragments.HotelListFragment
import com.example.doannhom.fragments.MyBookingsFragment
import com.example.doannhom.utils.PrefsHelper

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mặc định mở danh sách khách sạn
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HotelListFragment())
            .commit()

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.menu_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, HotelListFragment())
                        .commit()
                }

                R.id.menu_my_bookings -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, MyBookingsFragment())
                        .commit()
                }

                R.id.menu_admin -> {
                    val currentUser = PrefsHelper.getLoggedInUser(this)
                    if (currentUser == "admin") {
                        startActivity(Intent(this, AdminActivity::class.java))
                    } else {
                        Toast.makeText(this, "Bạn không có quyền Admin", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            true
        }
    }
}
