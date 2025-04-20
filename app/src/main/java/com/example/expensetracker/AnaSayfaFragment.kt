package com.example.expensetracker

import SavesViewModel
import android.graphics.Color
import android.os.Bundle
import android.provider.CalendarContract
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding
import com.google.android.material.snackbar.Snackbar
import androidx.core.graphics.toColorInt

class AnaSayfaFragment : Fragment() {
    private lateinit var binding: FragmentAnaSayfaBinding
    private lateinit var savesViewModel: SavesViewModel

    private val goal = 10000

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)

        // ViewModel tanımı
        savesViewModel = ViewModelProvider(requireActivity())[SavesViewModel::class.java]

        savesViewModel.totalSaves.observe(viewLifecycleOwner) { totalSaves ->
            val saves = totalSaves ?: 0

            this.binding.textViewCash.text = "$saves$"

            val oran = ((saves.toDouble() / goal) * 100).toInt()
            binding.progressBar.progress = oran.coerceIn(0, 100)

            if (oran >= 100) {
                binding.textViewCash.setTextColor("#FFD600".toColorInt())
                Snackbar.make(
                    binding.root, "CONGRATSS!! You reached your goal",
                    Snackbar.LENGTH_SHORT
                )
                    .setBackgroundTint(Color.CYAN)
                    .setTextColor(Color.BLUE)
                    .show()
            }

        }
        return binding.root
    }
}
