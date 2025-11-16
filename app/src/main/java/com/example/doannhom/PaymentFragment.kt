package com.example.doannhom.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.doannhom.databinding.FragmentPaymentBinding
import com.example.doannhom.models.Booking
import com.example.doannhom.utils.PrefsHelper

class PaymentFragment : Fragment() {

    private lateinit var binding: FragmentPaymentBinding
    private lateinit var booking: Booking

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        booking = arguments?.getSerializable("booking") as Booking
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPaymentBinding.inflate(inflater, container, false)

        binding.txtPaymentInfo.text =
            "Khách sạn ID: ${booking.hotelId}\nLoại phòng: ${booking.roomType}\nGiá: ${booking.price}"

        binding.btnPay.setOnClickListener {
            Toast.makeText(requireContext(), "Thanh toán thành công!", Toast.LENGTH_LONG).show()
        }

        return binding.root
    }
}
