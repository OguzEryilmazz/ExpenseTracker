package com.example.expensetracker

import SavesViewModel
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding
import com.example.expensetracker.data.model.CurrencyDataStore
import com.example.expensetracker.ui.adapter.SavesAdapter
import com.example.expensetracker.viewmodel.GoalsViewModel
import com.example.expensetracker.viewmodel.NotificationsViewModel
import com.example.expensetracker.viewmodel.SharedCurrencyViewModel
import com.google.android.material.snackbar.Snackbar
import androidx.core.graphics.toColorInt
import kotlinx.coroutines.launch


class AnaSayfaFragment : Fragment() {

    private lateinit var binding: FragmentAnaSayfaBinding
    private lateinit var savesViewModel: SavesViewModel
    private lateinit var goalsViewModel: GoalsViewModel
    private lateinit var notificationsViewModel: NotificationsViewModel
    private lateinit var adapter: SavesAdapter
    private lateinit var currencyDataStore: CurrencyDataStore
    private var usdRN: Double = 0.0
    private var euroRN: Double = 0.0

    private val sharedCurrencyViewModel by activityViewModels<SharedCurrencyViewModel>()

    private var alreadyShown = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)

        // ViewModel'ları al
        savesViewModel = ViewModelProvider(requireActivity())[SavesViewModel::class.java]
        goalsViewModel = ViewModelProvider(requireActivity())[GoalsViewModel::class.java]
        notificationsViewModel = ViewModelProvider(requireActivity())[NotificationsViewModel::class.java]

        currencyDataStore = CurrencyDataStore(requireContext())


        adapter = SavesAdapter()
        adapter.onDeleteClick = { savesToDelete ->
            savesViewModel.deleteSave(savesToDelete)
        }
        binding.mainRv.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.mainRv.adapter = adapter

        // Kur değerlerini al
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    currencyDataStore.usdRateFlow.collect { usd ->
                        usdRN = usd
                        updateDisplayedAmount()
                    }
                }
                launch {
                    currencyDataStore.eurRateFlow.collect { eur ->
                        euroRN = eur
                        updateDisplayedAmount()
                    }
                }
            }
        }

        // Döviz birimi değişimini dinle
        sharedCurrencyViewModel.currentCurrencyState.observe(viewLifecycleOwner) { state ->
            updateDisplayedAmount()
            adapter.setCurrency(state , usdRN ,euroRN)
        }

        // Toplam tutar değişimini dinle ve ViewModel'deki son TL tutar ile senkronize et
        savesViewModel.totalSaves.observe(viewLifecycleOwner) { totalSaves ->
            val currentTl = sharedCurrencyViewModel.getLastTlAmount()
            if (totalSaves != null && totalSaves != currentTl) {
                sharedCurrencyViewModel.setLastAmount(totalSaves)
            }
            updateDisplayedAmount()
        }

        // Kayıtları gözle
        savesViewModel.allSaves.observe(viewLifecycleOwner) { savesList ->
            adapter.updateSaves(savesList)
            val saveCount = savesList.size
            resetMilestoneIfNeeded(saveCount)
            checkAndSendSaveNotification(saveCount)
        }

        binding.changeDollarImage.setOnClickListener {
            val currentState = sharedCurrencyViewModel.getCurrencyState()
            val nextState = (currentState + 1) % 3
            sharedCurrencyViewModel.setCurrencyState(nextState)
        }

        // Hedef değişimlerini gözle
        goalsViewModel.totalGoalsPrice.observe(viewLifecycleOwner) { totalGoals ->
            savesViewModel.totalSaves.value?.let { totalSaves ->
                updateProgress(totalSaves, totalGoals ?: 1)
            }
        }

        return binding.root
    }

    private fun updateDisplayedAmount() {
        val state = sharedCurrencyViewModel.getCurrencyState()
        val tlValue = sharedCurrencyViewModel.getLastTlAmount()

        val (symbol, convertedAmount) = when (state) {
            1 -> "$" to usdRN * tlValue
            2 -> "€" to euroRN * tlValue
            else -> "₺" to tlValue.toDouble()
        }

        binding.textViewCash.text = String.format("%.2f", convertedAmount)
        binding.mainCurrencyTextView.text = symbol
    }

    private fun updateProgress(saves: Int, goal: Int) {
        val oran = ((saves.toDouble() / goal) * 100).toInt().coerceIn(0, 100)
        binding.progressBar.progress = oran

        if (oran >= 100 && !alreadyShown) {
            alreadyShown = true
            binding.textViewCash.setTextColor("#FFD600".toColorInt())
            Snackbar.make(
                binding.root,
                "CONGRATSS!! You reached all your goals",
                Snackbar.LENGTH_SHORT
            )
                .setBackgroundTint(Color.CYAN)
                .setTextColor(Color.BLUE)
                .show()
        } else if (oran < 100) {
            alreadyShown = false
            binding.textViewCash.setTextColor("#FB6785BA".toColorInt())
        }
    }

    private fun resetMilestoneIfNeeded(saveCount: Int) {
        val prefs = requireContext().getSharedPreferences("save_notifications", Context.MODE_PRIVATE)
        val milestones = listOf(5, 10, 15, 20, 100, 200, 300, 400, 500)
        milestones.forEach { milestone ->
            if (saveCount < milestone) {
                prefs.edit().putBoolean("shown_$milestone", false).apply()
            }
        }
    }

    private fun checkAndSendSaveNotification(saveCount: Int) {
        if (saveCount == 0 || saveCount % 5 != 0) return

        val prefs = requireContext().getSharedPreferences("save_notifications", Context.MODE_PRIVATE)
        val milestoneKey = "shown_$saveCount"
        val alreadyShown = prefs.getBoolean(milestoneKey, false)

        if (!alreadyShown) {
            val title = when {
                saveCount % 100 == 0 -> "Legendary Streak!"
                saveCount % 20 == 0 -> "Master Saver!"
                else -> "Keep it up!"
            }

            val message = "You have saved $saveCount times! 🎯"

            notificationsViewModel.sendSaveNotification(title, message)
            prefs.edit().putBoolean(milestoneKey, true).apply()
        }
    }
}
