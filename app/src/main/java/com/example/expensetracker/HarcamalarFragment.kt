package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.expensetracker.databinding.FragmentHarcamalarBinding

class HarcamalarFragment : Fragment() {

    private lateinit var binding: FragmentHarcamalarBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentHarcamalarBinding.inflate(inflater, container, false)
       return binding.root
    }

}