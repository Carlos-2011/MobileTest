package com.carlos.android.mobiletest.data.local

import android.content.Context
import android.content.SharedPreferences
import com.carlos.android.mobiletest.data.datasource.BookingDataSource
import com.carlos.android.mobiletest.data.entity.Booking
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit
import com.carlos.android.mobiletest.data.entity.Bookings

class LocalBookingDataSource(private val context: Context): BookingDataSource {

    private val sp: SharedPreferences = context.getSharedPreferences("cache", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        const val KEY_BOOKING_LIST_CACHE = "KEY_BOOKING_LIST_CACHE"
    }

    override suspend fun getBookings(): Bookings? {
        val data = sp.getString(KEY_BOOKING_LIST_CACHE, null)
        return data?.takeIf { it.isNotEmpty() }?.let {
            gson.fromJson(it, Bookings::class.java)
        }
    }

    override suspend fun saveBookings(src: Bookings) {
        sp.edit(commit = true) { putString(KEY_BOOKING_LIST_CACHE, gson.toJson(src)) }
    }

}