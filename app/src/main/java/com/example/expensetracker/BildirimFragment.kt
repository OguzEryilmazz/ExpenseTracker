package com.example.expensetracker

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.navArgs
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding
import com.example.expensetracker.databinding.FragmentBildirimBinding

class BildirimFragment : Fragment() {
    private lateinit var binding: FragmentBildirimBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        binding= FragmentBildirimBinding.inflate(inflater, container, false)


        val bundle:BildirimFragmentArgs by navArgs()

        val mesaj1Tarih= bundle.mesaj.tarih
        val mesaj1Mesaj= bundle.mesaj.mesaj
        binding.textView5.text ="$mesaj1Mesaj - $mesaj1Tarih"


        return binding.root
    }
}