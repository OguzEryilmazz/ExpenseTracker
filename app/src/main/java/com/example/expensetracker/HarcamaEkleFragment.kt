    package com.example.expensetracker

    import android.os.Bundle
    import androidx.fragment.app.Fragment
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.animation.AnimatorSet
    import android.animation.Animator
    import android.animation.AnimatorListenerAdapter
    import android.animation.ObjectAnimator
    import android.annotation.SuppressLint
    import android.graphics.Color
    import android.widget.ArrayAdapter
    import android.widget.ImageView
    import com.example.expensetracker.data.entity.Expenses
    import com.example.expensetracker.databinding.FragmentHarcamaEkleBinding
    import com.example.expensetracker.room.AppDatabase
    import com.google.android.material.datepicker.MaterialDatePicker
    import com.google.android.material.snackbar.Snackbar
    import kotlinx.coroutines.Dispatchers
    import kotlinx.coroutines.GlobalScope
    import kotlinx.coroutines.launch
    import java.text.SimpleDateFormat
    import java.util.Locale
    import com.example.expensetracker.room.ExpensesDao
    import kotlinx.coroutines.withContext


    class HarcamaEkleFragment : Fragment() {
        private lateinit var binding: FragmentHarcamaEkleBinding
        @SuppressLint("ResourceAsColor")
        override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
            binding =FragmentHarcamaEkleBinding.inflate(inflater, container, false)

            val expensesType = listOf("Food", "Fun", "Bills", "Rent", "Other" )
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, expensesType)
            binding.editTip.setAdapter(adapter)
            binding.editTip.setOnClickListener {
                binding.editTip.showDropDown()
            }

            binding.saveButton.setOnClickListener {
                val alinanTarih =binding.editDate.text.toString()
                val alinanDeger =binding.editPrice.text.toString()
                val alinanTip =binding.editTip.text.toString()


                if(alinanTip.isEmpty()||alinanDeger.isEmpty()||alinanTip.isEmpty()){
                    Snackbar.make(binding.root,R.string.expensesWarning, Snackbar.LENGTH_SHORT)
                        .setBackgroundTint(Color.WHITE)
                        .setTextColor(Color.RED)
                        .show()
                }else   {
                    Snackbar.make(
                        binding.root, "Date : ${alinanTarih} - Price: ${alinanDeger} - Type: ${alinanTip} saved ",
                        Snackbar.LENGTH_SHORT)
                        .setBackgroundTint(Color.CYAN)
                        .setTextColor(Color.BLUE)
                        .show()




                    GlobalScope.launch(Dispatchers.IO) {
                       val newExpenses = Expenses(
                           expenses_price = alinanDeger.toInt(),
                           expenses_date = alinanTarih,
                           expenses_type = alinanTip,
                           expenses_euro = 100,
                           expenses_dollar = 100)


                        val expensesDao: ExpensesDao = AppDatabase.invoke(requireContext()).expensesDao()
                        expensesDao.insertExpense(newExpenses)


                        kotlinx.coroutines.delay(2000)

                        withContext(Dispatchers.Main) {
                            requireActivity().onBackPressedDispatcher.onBackPressed()
                        }
                    }




                    val dollarImage : ImageView = binding.dollarImage.also{

                        animateDollarImage(it)

                    }
                }

            }

            binding.buttonDateExpenses.setOnClickListener {
                val dp1 = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select the Date")
                    .build()

                dp1.show(parentFragmentManager,"date_picker")

                dp1.addOnPositiveButtonClickListener {
                    val df1 = SimpleDateFormat("dd/MM/yyyy" , Locale.getDefault())
                    val date = df1.format(it)
                    binding.editDate.setText(date)
                }
            }
            return binding.root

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
                    super.onAnimationEnd(animation)
                    dollarImage.visibility = View.GONE
                }
            })
            start()
        }
    }
