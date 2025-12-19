package com.carlos.android.mobiletest.data.remote

import android.content.Context
import com.carlos.android.mobiletest.data.datasource.BookingDataSource
import com.carlos.android.mobiletest.data.entity.Booking
import com.carlos.android.mobiletest.data.entity.Bookings
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader

class RemoteBookingDataSource(private val context: Context): BookingDataSource {
    private val gson = Gson()

    override suspend fun getBookings(): Bookings? {
        val data = readTextFile("booking.json")
        return data?.let {
            gson.fromJson(data, Bookings::class.java)
        }
    }

    override suspend fun saveBookings(src: Bookings) {
        // do nothing
    }

    private fun readTextFile(fileName: String): String? {
        return context.assets
            .open(fileName)
            .bufferedReader()
            .use { reader ->
                val stringBuilder = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    stringBuilder.append(line)
                }
                return stringBuilder.toString()
            }
    }

}