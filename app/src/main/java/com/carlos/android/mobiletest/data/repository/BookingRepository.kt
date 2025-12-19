package com.carlos.android.mobiletest.data.repository

import android.util.Log
import com.carlos.android.mobiletest.data.datasource.BookingDataSource
import com.carlos.android.mobiletest.data.entity.Booking
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class BookingRepository(
    private val localSource: BookingDataSource,
    private val remoteSource: BookingDataSource,
) {

    private val gson = Gson()

    fun getBookings(): Flow<List<Booking>> {
        return flow {
            var data = localSource.getBookings()
            val now = System.currentTimeMillis() / 1000
            data?.let {
                if (now < it.expiryTime.toInt()) { // 仅显示未过期数据
                    emit(it.segments)
                }
            }
            Log.d("MobileTest", "data from local: ${gson.toJson(data)}")

            data = remoteSource.getBookings()
            data?.let {
                it.expiryTime = (it.expiryTime.toInt() + 10).toString() // For test
                localSource.saveBookings(it)
            }
            emit(data?.segments ?: emptyList())
            Log.d("MobileTest", "data from remote: ${gson.toJson(data)}")
        }
    }

}