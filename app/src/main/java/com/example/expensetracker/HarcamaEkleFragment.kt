package com.example.expensetracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.animation.AnimatorSet
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.graphics.Color
import android.widget.ArrayAdapter
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.databinding.FragmentHarcamaEkleBinding
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.Locale
import com.example.expensetracker.viewmodel.ExpensesViewModel


class HarcamaEkleFragment : Fragment() {
    private lateinit var binding: FragmentHarcamaEkleBinding
    private lateinit var expensesViewModel: ExpensesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHarcamaEkleBinding.inflate(inflater, container, false)

        expensesViewModel = ViewModelProvider(this).get(ExpensesViewModel::class.java)

        val expensesType = listOf("Food", "Fun", "Bills", "Rent", "Other")
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            expensesType
        )
        binding.editTip.setAdapter(adapter)
        binding.editTip.setOnClickListener {
            binding.editTip.showDropDown()
        }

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
        binding.saveButton.isActivated = true

        binding.saveButton.setOnClickListener {
            saveExpense()
        }

        binding.buttonDateExpenses.setOnClickListener {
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


        expensesViewModel.allExpenses.observe(viewLifecycleOwner, { expensesList ->
            // Burada expensesList'i kullanarak UI'yi güncelle
        })

        return binding.root
    }

    fun saveExpense() {

        val alinanTarih = binding.editDate.text.toString()
        val alinanDeger = binding.editPrice.text.toString()
        val alinanTip = binding.editTip.text.toString()

        if (alinanTip.isEmpty() || alinanDeger.isEmpty() || alinanTarih.isEmpty()) {
            Snackbar.make(binding.root, R.string.expensesWarning, Snackbar.LENGTH_SHORT)
                .setBackgroundTint(Color.WHITE)
                .setTextColor(Color.RED)
                .show()
        } else {
            Snackbar.make(
                binding.root,
                "Date: ${alinanTarih} - Price: ${alinanDeger} - Type: ${alinanTip} saved",
                Snackbar.LENGTH_SHORT
            )
                .setBackgroundTint(Color.CYAN)
                .setTextColor(Color.BLUE)
                .show()
            binding.saveButton.isActivated = false
            val newExpenses = Expenses(
                expenses_price = alinanDeger.toInt(),
                expenses_date = alinanTarih,
                expenses_type = alinanTip,
                expenses_euro = 100,
                expenses_dollar = 100
            )

            expensesViewModel.insertExpense(newExpenses)

            val dollarImage: ImageView = binding.dollarImage
            animateDollarImage(dollarImage)
        }
    }

    private fun animateDollarImage(dollarImage: ImageView) {
        dollarImage.visibility = View.VISIBLE
        dollarImage.alpha = 1f
        dollarImage.translationY = 0f

        val jumpUp = ObjectAnimator.ofFloat(dollarImage, "translationY", 0f, -200f).apply {
            duration = 300
        }
        val hold = ObjectAnimator.ofFloat(dollarImage, "translationY", -200f, -200f).apply {
            duration = 500
        }
        val fadeOut = ObjectAnimator.ofFloat(dollarImage, "alpha", 1f, 0f).apply {
            duration = 300
        }

        AnimatorSet().apply {
            playSequentially(jumpUp, hold, fadeOut)
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    binding.saveButton.isActivated = true
                    parentFragmentManager.popBackStack()
                    super.onAnimationEnd(animation)
                    dollarImage.visibility = View.GONE
                }
            })
            start()
        }

    }
}

