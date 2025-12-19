package com.carlos.android.mobiletest.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.carlos.android.mobiletest.data.entity.Booking
import com.carlos.android.mobiletest.databinding.ItemBookingInfoBinding

class BookingInfoAdapter : ListAdapter<Booking, BookingInfoAdapter.BookingInfoViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingInfoViewHolder {
        val binding = ItemBookingInfoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookingInfoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingInfoViewHolder, position: Int) {
        val bookingInfo = getItem(position)
        holder.binding.originCityInfo = bookingInfo.originAndDestinationPair.origin
        holder.binding.destCityInfo = bookingInfo.originAndDestinationPair.destination
        holder.binding.executePendingBindings()
    }

    inner class BookingInfoViewHolder(val binding: ItemBookingInfoBinding) : RecyclerView.ViewHolder(binding.root)

    class DiffCallback : DiffUtil.ItemCallback<Booking>() {
        override fun areItemsTheSame(oldItem: Booking, newItem: Booking): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Booking, newItem: Booking): Boolean {
            return oldItem == newItem
        }
    }
}