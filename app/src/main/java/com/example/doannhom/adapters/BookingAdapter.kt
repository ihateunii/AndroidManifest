package com.example.doannhom.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.doannhom.databinding.ItemBookingBinding
import com.example.doannhom.models.Booking

class BookingAdapter(private val list: List<Booking>) :
    RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    class BookingViewHolder(val binding: ItemBookingBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val item = list[position]
        holder.binding.txtHotelId.text = "Hotel ID: ${item.hotelId}"
        holder.binding.txtRoom.text = "Phòng: ${item.roomType}"
        holder.binding.txtPrice.text = "Giá: ${item.price}"
    }

    override fun getItemCount() = list.size
}
