package com.example.doannhom.adapters

import android.os.Bundle
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.doannhom.databinding.ItemHotelBinding
import com.example.doannhom.fragments.HotelDetailFragment
import com.example.doannhom.models.Hotel

class HotelAdapter(private val hotelList: List<Hotel>) :
    RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    class HotelViewHolder(val binding: ItemHotelBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val binding = ItemHotelBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HotelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = hotelList[position]

        holder.binding.txtHotelName.text = hotel.name
        holder.binding.txtHotelLocation.text = hotel.location

        holder.binding.root.setOnClickListener {
            val fragment = HotelDetailFragment()
            val args = Bundle()
            args.putInt("hotelId", hotel.id)
            fragment.arguments = args

            val activity = it.context as AppCompatActivity
            activity.supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }

    override fun getItemCount() = hotelList.size
}
