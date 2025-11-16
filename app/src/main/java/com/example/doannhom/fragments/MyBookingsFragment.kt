package com.example.doannhom.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doannhom.adapters.BookingAdapter
import com.example.doannhom.databinding.FragmentMyBookingsBinding
import com.example.doannhom.utils.PrefsHelper

class MyBookingsFragment : Fragment() {

    private lateinit var binding: FragmentMyBookingsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMyBookingsBinding.inflate(inflater, container, false)

        val username = PrefsHelper.getLoggedInUser(requireContext())
        val bookings = PrefsHelper.getUserBookings(requireContext(), username)

        binding.recyclerBookings.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerBookings.adapter = BookingAdapter(bookings)

        return binding.root
    }
}
