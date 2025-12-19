package com.carlos.android.mobiletest.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.carlos.android.mobiletest.data.entity.Booking
import com.carlos.android.mobiletest.data.local.LocalBookingDataSource
import com.carlos.android.mobiletest.data.remote.RemoteBookingDataSource
import com.carlos.android.mobiletest.data.repository.BookingRepository
import com.carlos.android.mobiletest.ui.model.RequestResult
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class MainViewModel(application: Application): AndroidViewModel(application) {
    private val _data = MutableSharedFlow<List<Booking>>()
    val data: SharedFlow<List<Booking>> = _data.asSharedFlow()

    private val _result = MutableSharedFlow<RequestResult>()
    val result: SharedFlow<RequestResult> = _result.asSharedFlow()

    private var repository: BookingRepository = BookingRepository(
        LocalBookingDataSource(application),
        RemoteBookingDataSource(application)
    )

    fun loadData() {
        viewModelScope.launch {
            _result.emit(RequestResult("Loading", true, true))
            repository.getBookings().catch { e ->
                _result.emit(RequestResult(e.message ?: "Error", false, false))
            }.collect {
                _result.emit(RequestResult("success", false, true))
                _data.emit(it)
            }
        }
    }

}