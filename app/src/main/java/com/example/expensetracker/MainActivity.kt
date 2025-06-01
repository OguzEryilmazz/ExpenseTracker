package com.example.expensetracker

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.expensetracker.databinding.ActivityMainBinding
import com.example.expensetracker.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    // Bildirim izni
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            createNotificationChannel(this)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        askNotificationPermission()
        createDatabase()

        val navController = (supportFragmentManager
            .findFragmentById(R.id.navHostFragment1) as NavHostFragment).navController
        binding.bottomNavView.setupWithNavController(navController)

        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.bildirimMenu -> {
                    navController.navigate(R.id.bildirimFragment)
                    true
                }

                R.id.ekleMenu -> {
                    navController.navigate(R.id.bottomSheetFragment)
                    true
                }

                else -> false
            }
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            val destinationId = destination.id
            when (destinationId) {
                R.id.anaSayfaFragment -> updateToolbarText("Expense Tracker")
                R.id.bildirimFragment -> updateToolbarText("Notifications")
                R.id.harcamalarFragment -> updateToolbarText("Expenses")
                R.id.hedefUrunFragment -> updateToolbarText("Goals")
                R.id.harcamaEkleFragment -> updateToolbarText("Add Expenses")
                R.id.birikimEkleFragment -> updateToolbarText("Add Savings")
                R.id.hedefEkleFragment -> updateToolbarText("Add Goals")
                R.id.bottomSheetFragment -> return@addOnDestinationChangedListener
                else -> updateToolbarText("Expense Tracker")
            }
        }
    }

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    // Zaten izin verilmişse
                    createNotificationChannel(this)
                }

                //!!!!!
                shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS) -> {
                        requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
                else -> {
                    // İlk defa soruluyor
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        } else {
            // Android 12 ve öncesi:
            createNotificationChannel(this)
        }
    }

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Genel Bildirimler"
            val descriptionText = "Uygulama bildirimleri"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel("kanal_id", name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun updateToolbarText(newText: String) {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val toolbarTextView = toolbar.findViewById<TextView>(R.id.baslik_ID)
        toolbarTextView.text = newText
    }

    private fun createDatabase() {
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                AppDatabase.invoke(applicationContext)
            }
        }
    }
}
