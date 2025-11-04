package com.example.expensetracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.example.expensetracker.databinding.FragmentBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class BottomSheetFragment : BottomSheetDialogFragment() {
    lateinit var binding: FragmentBottomSheetBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentBottomSheetBinding.inflate(inflater, container, false)


        binding.imageViewSell.setOnClickListener {
            this.dismiss()
            findNavController().navigate(R.id.harcamaEkleGecis)
        }

        binding.imageViewAdd.setOnClickListener {
            dismiss()
            findNavController().navigate(R.id.birikimEkleGecis)
        }

        return binding.root
    }
}
