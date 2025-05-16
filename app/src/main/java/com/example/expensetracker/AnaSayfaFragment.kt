package com.example.expensetracker

import SavesViewModel
import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding
import com.google.android.material.snackbar.Snackbar
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.GridLayoutManager
import com.example.expensetracker.ui.adapter.SavesAdapter
import com.example.expensetracker.viewmodel.GoalsViewModel

class AnaSayfaFragment : Fragment() {

    private lateinit var adapter : SavesAdapter
    private lateinit var binding: FragmentAnaSayfaBinding
    private lateinit var savesViewModel: SavesViewModel
    private lateinit var goalsViewModel: GoalsViewModel
    private var alreadyShown = false
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)

        // ViewModel'ları tanımlıyoruz
        savesViewModel = ViewModelProvider(requireActivity())[SavesViewModel::class.java]
        goalsViewModel = ViewModelProvider(requireActivity())[GoalsViewModel::class.java]

        adapter = SavesAdapter()
        adapter.onDeleteClick = { savesToDelete ->
            savesViewModel.deleteSave((savesToDelete))

        }

        savesViewModel.totalSaves.observe(viewLifecycleOwner) { totalSaves ->
            goalsViewModel.totalGoalsPrice.observe(viewLifecycleOwner) { totalGoals ->
                updateUI(totalSaves ?: 0, totalGoals ?: 1)
            }
        }
        binding.mainRv.layoutManager = GridLayoutManager(requireContext() ,2)
        binding.mainRv.adapter =adapter

        savesViewModel.allSaves.observe(viewLifecycleOwner) {savesList ->
            adapter.updateSaves(savesList)
        }

        return binding.root
    }

    private fun updateUI(saves: Int, goal: Int) {
        binding.textViewCash.text = "$saves ₺"

        val oran = ((saves.toDouble() / goal) * 100).toInt().coerceIn(0, 100)
        binding.progressBar.progress = oran

        if (oran >= 100 && !alreadyShown) {
            alreadyShown =true
            binding.textViewCash.setTextColor("#FFD600".toColorInt())
            Snackbar.make(
                binding.root, "CONGRATSS!! You reached all your goals",
                Snackbar.LENGTH_SHORT
            )
                .setBackgroundTint(Color.CYAN)
                .setTextColor(Color.BLUE)
                .show()
        }else if (oran < 100) {
            alreadyShown = false  // Yeni hedef eklendiyse tekrar gösterilebilir hale gelsin
            binding.textViewCash.setTextColor("#FB6785BA".toColorInt())
        }
    }
}
