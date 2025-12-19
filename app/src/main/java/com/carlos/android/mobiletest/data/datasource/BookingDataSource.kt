package com.carlos.android.mobiletest.data.datasource

import com.carlos.android.mobiletest.data.entity.Bookings

interface BookingDataSource {

    suspend fun getBookings(): Bookings?

    suspend fun saveBookings(src: Bookings)
}