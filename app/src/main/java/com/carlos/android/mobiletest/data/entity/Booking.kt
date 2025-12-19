package com.carlos.android.mobiletest.data.entity


data class Bookings (
    val shipReference: String,
    val shipToken: String,
    val canIssueTicketChecking: Boolean,
    var expiryTime: String,
    val duration: Int?,
    val segments: List<Booking>
)

data class Booking(
    val id: Int,
    val originAndDestinationPair: OriginDestinationPair
)


data class OriginDestinationPair(
    val destination: CityInfo,
    val destinationCity: String,
    val origin: CityInfo,
    val originCity: String
)

data class CityInfo(
    val code: String,
    val displayName: String,
    val url: String
)