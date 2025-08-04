package com.goodu.allo.features.call.outgoing

import android.telecom.Call
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConferenceManager @Inject constructor() {
    private val activeCalls = mutableListOf<Call>()

    fun addCallToConference(call: Call) {
        if (activeCalls.size >= 2) {
            call.conference(activeCalls.first())
        }
        activeCalls.add(call)
    }

    fun endAllCalls() {
        activeCalls.forEach { it.disconnect() }
        activeCalls.clear()
    }

    fun getActiveCallsCount(): Int = activeCalls.size
}