package com.example.expensetracker

import android.content.Context
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.expensetracker.viewmodel.GoalsViewModel
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.databinding.FragmentHedefEkleBinding
import com.google.android.material.snackbar.Snackbar

class HedefEkleFragment : Fragment() {

    private lateinit var binding: FragmentHedefEkleBinding
    private lateinit var goalsViewModel: GoalsViewModel
    private var selectedImageUri: Uri? = null

    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            binding.imageGoal.setImageURI(it)  // Resmi ImageView'a yükle
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHedefEkleBinding.inflate(inflater, container, false)
        goalsViewModel = ViewModelProvider(requireActivity())[GoalsViewModel::class.java]

        binding.saveGoals.setOnClickListener {
            val name = binding.editTextName.text.toString()
            val price = binding.editTextPrice.text.toString()

            if (name.isNotEmpty() && price.isNotEmpty() && selectedImageUri != null) {
                val imageBytes = uriToByteArray(selectedImageUri!!, requireContext())

                Snackbar.make(
                    binding.root,
                    "New goal has been added",
                    Snackbar.LENGTH_SHORT
                ).setBackgroundTint(Color.CYAN)
                    .setTextColor(Color.BLUE)
                    .addCallback(object : Snackbar.Callback() {
                        override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
                            // Snackbar kapanınca navigasyon yap
                            findNavController().navigate(R.id.goalsDonusGecis)
                        }
                    })
                    .show()


                val newGoal = Goals(
                    goals_name = name,
                    goals_price = price.toInt(),
                    goals_dollar = 100,
                    goals_euro = 100,
                    goals_pic = imageBytes
                )

                goalsViewModel.insertGoal(newGoal)

                // Kaydedildiğinde UI'da bir şeyler yapabilirsin (örneğin, bir Toast veya SnackBar)
            } else {
                Snackbar.make(
                    binding.root, R.string.goalsWarning,
                    Snackbar.LENGTH_SHORT
                )
                    .setBackgroundTint(Color.WHITE)
                    .setTextColor(Color.RED)
                    .show()
            }
        }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Resim seç
        binding.imageGoal.setOnClickListener {
            imagePickerLauncher.launch("image/*")  // Kullanıcıya galeri açılır
        }
    }

    // URI'yi ByteArray'e
    private fun uriToByteArray(uri: Uri, context: Context): ByteArray {
        val inputStream = context.contentResolver.openInputStream(uri)
        return inputStream?.readBytes() ?: ByteArray(0)
    }
}
