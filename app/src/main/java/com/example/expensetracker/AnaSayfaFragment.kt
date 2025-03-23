package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import com.example.expensetracker.databinding.ActivityMainBinding
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding

class AnaSayfaFragment : Fragment() {
private lateinit var binding: FragmentAnaSayfaBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? { // Inflate the layout for this fragment
       binding =FragmentAnaSayfaBinding.inflate(inflater,container,false)

           binding.buttonBildirim.setOnClickListener{it

               val mesaj =Mesajlar(19 , "Mesaj gönderildi.")
               val gecis =AnaSayfaFragmentDirections.bildirimGecis(mesaj=mesaj)
           Navigation.findNavController(it).navigate(gecis)
           }

        return binding.root
    }
}

