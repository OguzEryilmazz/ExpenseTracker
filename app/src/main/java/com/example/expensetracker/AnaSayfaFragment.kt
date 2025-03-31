package com.example.expensetracker

import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.expensetracker.databinding.FragmentAnaSayfaBinding

class AnaSayfaFragment : Fragment() {
    private var originalText: String = "Expense Tracker"
    private lateinit var binding: FragmentAnaSayfaBinding
    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)

        navController = findNavController()

        navController.addOnDestinationChangedListener { _, destination, _ ->
            val destinationId = destination.id
            when (destinationId) {
                R.id.anaSayfaFragment -> updateToolbarText(originalText)
                R.id.bildirimFragment -> updateToolbarText("Notifications")
                R.id.harcamalarFragment->updateToolbarText("Expenses")
                R.id.hedefUrunFragment ->updateToolbarText("Goals")
                else -> updateToolbarText("Expense Tracker")
            }
        }

        binding.buttonBildirim.setOnClickListener {
            val mesaj = Mesajlar(19, "Mesaj gönderildi.")
            val gecis = AnaSayfaFragmentDirections.bildirimGecis(mesaj = mesaj)
            Navigation.findNavController(it).navigate(gecis)
        }

        return binding.root


    }

    private fun updateToolbarText(newText: String) {
        val activity = activity as MainActivity
        val toolbar = activity.findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        val toolbarTextView = toolbar.findViewById<TextView>(R.id.baslik_ID)

        toolbarTextView.text = newText
    }

    override fun onResume() {
        super.onResume()
        updateToolbarText(originalText)
    }



}
