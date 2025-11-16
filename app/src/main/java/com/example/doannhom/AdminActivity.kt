package com.example.doannhom

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.doannhom.databinding.ActivityAdminBinding

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tùy ý hiển thị danh sách khách sạn hoặc thêm khách sạn
        binding.txtAdmin.text = "Admin Control Panel"
    }
}
