package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager

import com.example.expensetracker.databinding.FragmentBildirimBinding
import com.example.expensetracker.ui.adapter.NotificationsAdapter
import com.example.expensetracker.viewmodel.NotificationsViewModel

class BildirimFragment : Fragment() {

    private lateinit var binding: FragmentBildirimBinding
    private lateinit var adapter: NotificationsAdapter
    private lateinit var viewModel: NotificationsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentBildirimBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(requireActivity())[NotificationsViewModel::class.java]

        adapter = NotificationsAdapter ()
        adapter.onDeleteClick = { notificationsToDelete ->
            viewModel.deleteNotifications(notificationsToDelete)
        }

        binding.rvNotifications.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotifications.adapter =adapter

        viewModel.allNotifications.observe(viewLifecycleOwner) {notificationsList ->
            adapter.updateNotifications(notificationsList)
        }







        return binding.root
    }
}
