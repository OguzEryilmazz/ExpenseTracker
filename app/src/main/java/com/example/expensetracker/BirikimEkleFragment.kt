package com.example.expensetracker

import SavesViewModel
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.expensetracker.databinding.FragmentBirikimEkleBinding
import android.animation.AnimatorSet
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.graphics.Color
import android.widget.ImageView
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.data.entity.Saves
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.Locale

class BirikimEkleFragment : Fragment() {

    private lateinit var binding: FragmentBirikimEkleBinding
    private lateinit var savesViewModel: SavesViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentBirikimEkleBinding.inflate(inflater, container, false)
        savesViewModel = ViewModelProvider(requireActivity())[SavesViewModel::class.java]

        binding.editDate.isFocusable = false
        binding.editDate.isFocusableInTouchMode = false
        binding.editDate.setOnClickListener {
            val dp1 = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select the Date")
                .build()

            dp1.show(parentFragmentManager, "date_picker")

            dp1.addOnPositiveButtonClickListener {
                val df1 = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val date = df1.format(it)
                binding.editDate.setText(date)
            }
        }

        binding.buttonDate.setOnClickListener {
            val dp = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select the Date")
                .build()

            dp.show(parentFragmentManager, "date_picker")

            dp.addOnPositiveButtonClickListener {
                val df = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val date = df.format(it)
                binding.editDate.setText(date)
            }
        }
        binding.saveButton.isActivated = true

        binding.saveButton.setOnClickListener {
            saveSaves()
        }

        return binding.root
    }

    fun saveSaves() {
        val alinanTarih = binding.editDate.text.toString()
        val alinanDeger = binding.editPrice.text.toString()

        if (alinanDeger.isEmpty() || alinanTarih.isEmpty()) {
            Snackbar.make(
                binding.root, R.string.addWarning,
                Snackbar.LENGTH_SHORT
            )
                .setBackgroundTint(Color.WHITE)
                .setTextColor(Color.RED)
                .show()
        } else {
            Snackbar.make(
                binding.root, "Date : $alinanTarih - Price: $alinanDeger saved ",
                Snackbar.LENGTH_SHORT
            )
                .setBackgroundTint(Color.CYAN)
                .setTextColor(Color.BLUE)
                .show()
            binding.saveButton.isActivated = false
            val newSaves = Saves(
                saves_price = alinanDeger.toInt(),
                saves_date = alinanTarih,
                saves_dollar = 100,
                saves_euro = 100
            )

            savesViewModel.insertSave(newSaves)

            val coinImage: ImageView = binding.coinImage.also {
                animateCoin(it)
            }
        }
    }

    private fun animateCoin(coinImage: ImageView) {
        coinImage.visibility = View.VISIBLE
        coinImage.alpha = 1f
        coinImage.translationY = 0f

        val jumpUp = ObjectAnimator.ofFloat(coinImage, "translationY", 0f, -200f).apply {
            duration = 300
        }
        val hold = ObjectAnimator.ofFloat(coinImage, "translationY", -200f, -200f).apply {
            duration = 500
        }
        val fadeOut = ObjectAnimator.ofFloat(coinImage, "alpha", 1f, 0f).apply {
            duration = 300
        }

        AnimatorSet().apply {
            playSequentially(jumpUp, hold, fadeOut)
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    binding.saveButton.isActivated = true
                    parentFragmentManager.popBackStack()
                    super.onAnimationEnd(animation)
                    coinImage.visibility = View.GONE
                }
            })
            start()
        }


        }
    }


