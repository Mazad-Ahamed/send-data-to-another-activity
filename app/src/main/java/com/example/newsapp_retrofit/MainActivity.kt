package com.example.newsapp_retrofit

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.newsapp_retrofit.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            val userData = useInfo(
                binding.editText.text.toString(),
                binding.editText2.text.toString(),
                binding.editText3.text.toString(),
                binding.editText4.text.toString()
            )

            val intent = Intent(this, second::class.java)
            intent.putExtra("userData", userData)
            startActivity(intent)
        }
    }
}