package com.example.expensetracker

import android.content.Context
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.expensetracker.viewmodel.GoalsViewModel
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.databinding.FragmentHedefEkleBinding
import com.google.android.material.snackbar.Snackbar
import android.content.pm.PackageManager

class HedefEkleFragment : Fragment() {

    private lateinit var binding: FragmentHedefEkleBinding
    private lateinit var goalsViewModel: GoalsViewModel
    private var selectedImageUri: Uri? = null

    private val imagePickerLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.imageGoal.setImageURI(it)
            }
        }

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                launchImagePicker() // izin verildiyse galeri aç
                Toast.makeText(requireContext(), "All permissions granted", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Please check permissions and allow them.", Toast.LENGTH_LONG).show()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHedefEkleBinding.inflate(inflater, container, false)
        goalsViewModel = ViewModelProvider(requireActivity())[GoalsViewModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.saveGoals.setOnClickListener {
            val name = binding.editTextName.text.toString()
            val price = binding.editTextPrice.text.toString()

            if (name.isNotEmpty() && price.isNotEmpty() && selectedImageUri != null) {
                val imageBytes = uriToByteArray(selectedImageUri!!, requireContext())

                val newGoal = Goals(
                    goals_name = name,
                    goals_price = price.toInt(),
                    goals_dollar = 100,
                    goals_euro = 100,
                    goals_pic = imageBytes
                )

                goalsViewModel.insertGoal(newGoal)

                Snackbar.make(binding.root, "Yeni hedef eklendi", Snackbar.LENGTH_SHORT)
                    .setBackgroundTint(Color.CYAN)
                    .setTextColor(Color.BLUE)
                    .addCallback(object : Snackbar.Callback() {
                        override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
                            findNavController().navigate(R.id.goalsDonusGecis)
                        }
                    })
                    .show()
            } else {
                Snackbar.make(binding.root, R.string.goalsWarning, Snackbar.LENGTH_SHORT)
                    .setBackgroundTint(Color.WHITE)
                    .setTextColor(Color.RED)
                    .show()
            }
        }

        binding.imageGoal.setOnClickListener {
            checkPermissionAndLaunchPicker()
        }
    }

    // İzin kontrolü
    private fun checkPermissionAndLaunchPicker() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    requireContext(),
                    android.Manifest.permission.READ_MEDIA_IMAGES
                ) == PackageManager.PERMISSION_GRANTED -> {
                    launchImagePicker()
                }
                else -> {
                    requestPermissionLauncher.launch(android.Manifest.permission.READ_MEDIA_IMAGES)
                }
            }
        } else {
            when {
                ContextCompat.checkSelfPermission(
                    requireContext(),
                    android.Manifest.permission.READ_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED -> {
                    launchImagePicker()
                }
                else -> {
                    requestPermissionLauncher.launch(android.Manifest.permission.READ_EXTERNAL_STORAGE)
                }
            }
        }
    }

    // Galeriyi aç
    private fun launchImagePicker() {
        imagePickerLauncher.launch("image/*")
    }

    // ✅ URI → ByteArray dönüşüm fonksiyonu
    private fun uriToByteArray(uri: Uri, context: Context): ByteArray {
        val inputStream = context.contentResolver.openInputStream(uri)
        return inputStream?.readBytes() ?: ByteArray(0)
    }
}
