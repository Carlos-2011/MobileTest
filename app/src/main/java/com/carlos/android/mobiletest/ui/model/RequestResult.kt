package com.carlos.android.mobiletest.ui.model

import kotlin.random.Random


data class RequestResult(
    val tips: String,
    val loading: Boolean,
    val success: Boolean
) {
    override fun equals(other: Any?): Boolean {
        return false
    }

    override fun hashCode(): Int {
        return Random.nextInt()
    }
}