package com.example.actividadsem6fabiansoriano

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividadsem6fabiansoriano.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
