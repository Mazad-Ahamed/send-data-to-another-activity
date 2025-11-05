package com.example.newsapp_retrofit

import android.adservices.ondevicepersonalization.UserData
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.newsapp_retrofit.databinding.ActivityMainBinding
import com.example.newsapp_retrofit.databinding.ActivitySecondBinding

class second : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val userData = intent.getSerializableExtra("userData") as? useInfo

        userData?.let {
            binding.Text.setText(it.name)
            binding.Text2.setText(it.nameO)
            binding.Text3.setText(it.nameT)
            binding.Text4.setText(it.nameTH)
        }
    }
}