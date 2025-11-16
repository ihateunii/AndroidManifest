package com.example.doannhom.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doannhom.adapters.HotelAdapter
import com.example.doannhom.databinding.FragmentHotelListBinding
import com.example.doannhom.models.Hotel
import com.example.doannhom.utils.PrefsHelper

class HotelListFragment : Fragment() {

    private lateinit var binding: FragmentHotelListBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHotelListBinding.inflate(inflater, container, false)

        val hotels = PrefsHelper.getHotels(requireContext())

        binding.recyclerHotels.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerHotels.adapter = HotelAdapter(hotels)

        return binding.root
    }
}
