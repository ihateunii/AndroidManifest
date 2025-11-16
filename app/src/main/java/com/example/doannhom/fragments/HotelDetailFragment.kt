package com.example.doannhom.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.doannhom.databinding.FragmentHotelDetailBinding
import com.example.doannhom.models.Booking
import com.example.doannhom.models.RoomType
import com.example.doannhom.utils.PrefsHelper

class HotelDetailFragment : Fragment() {

    private lateinit var binding: FragmentHotelDetailBinding
    private var hotelId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHotelDetailBinding.inflate(inflater, container, false)

        hotelId = arguments?.getInt("hotelId") ?: -1
        val hotel = PrefsHelper.getHotelById(requireContext(), hotelId)

        if (hotel != null) {
            binding.txtHotelName.text = hotel.name
            binding.txtHotelAddress.text = hotel.location

            // Danh sách loại phòng
            val roomTypes = RoomType.defaultRoomTypes()

            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_list_item_1,
                roomTypes.map { it.name + " - " + it.description }
            )
            binding.listRoomTypes.adapter = adapter

            binding.listRoomTypes.setOnItemClickListener { _, _, pos, _ ->
                openBookingDialog(roomTypes[pos])
            }
        }

        return binding.root
    }

    private fun openBookingDialog(roomType: RoomType) {
        val dialog = AlertDialog.Builder(requireContext())
        dialog.setTitle("Đặt phòng: ${roomType.name}")
        dialog.setMessage("Mô tả: ${roomType.description}\nGiá: ${roomType.price} VND")

        dialog.setPositiveButton("Xác nhận") { _, _ ->
            val username = PrefsHelper.getLoggedInUser(requireContext())

            val booking = Booking(
                hotelId = hotelId,
                username = username,
                roomType = roomType.name,
                price = roomType.price
            )

            PrefsHelper.addBooking(requireContext(), booking)
            Toast.makeText(requireContext(), "Đặt phòng thành công!", Toast.LENGTH_SHORT).show()
        }

        dialog.setNegativeButton("Hủy", null)
        dialog.show()
    }
}
