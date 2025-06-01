package com.example.expensetracker.data.model

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.MainActivity
import com.example.expensetracker.databinding.ActivitySplashScreenBinding
import com.example.expensetracker.ViewModel.Factory.SplashViewModelFactory
import com.example.expensetracker.viewmodel.SplashViewModel
import com.google.android.material.snackbar.Snackbar

class SplashScreenActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashScreenBinding
    private lateinit var splashViewModel: SplashViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val factory = SplashViewModelFactory(applicationContext)
        splashViewModel = ViewModelProvider(this, factory)[SplashViewModel::class.java]

        splashViewModel.loadDataAndSave { success, errorMessage ->
            if (success) {
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                Snackbar.make(binding.root, errorMessage ?: "Bilinmeyen hata", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}
