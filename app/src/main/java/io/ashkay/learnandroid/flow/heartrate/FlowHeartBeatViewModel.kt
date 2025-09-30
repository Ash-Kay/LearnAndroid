package io.ashkay.learnandroid.flow.heartrate

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.reduce
import kotlin.random.Random

data class UiState(
    val heartRate: List<HeartRate>,
)

data class SensorPulse(
    val sensorId: Int,
)

class FlowHeartBeatViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState(emptyList()))
    val uiState = _uiState.asStateFlow()

    val startTime = System.currentTimeMillis()

    val sensorStream = flow {
        repeat(1000) {
            emit(
                SensorPulse(
                    sensorId = Random.nextInt(1, 100)
                )
            )
            delay(Random.nextLong(20, 1000))
        }
    }

//    val heartRateStream = flow {
//        val windowDurationMillis = 1000L // 1 second window
//        val userPulses = mutableMapOf<Int, MutableList<SensorPulse>>()
//
//        sensorStream.collect { pulse ->
//            val sensorId = pulse.sensorId
//            val pulses = userPulses.getOrPut(sensorId) { mutableListOf() }
//            pulses.add(pulse)
//
//            // Emit heart rate for each user every second
//            if (pulses.size >= windowDurationMillis) {
//                val bpm = pulses.size * 60 // Convert to BPM
//                emit(HeartRate(
//                    heartRate = bpm,
//                    timeStamp = System.currentTimeMillis(),
//                    state = HeartRateState.ONLINE,
//                    sensorId = sensorId
//                ))
//                pulses.clear() // Reset for the next window
//            }
//        }
//
//        while (true) {
//            sensorStream.
//            emit(sensorStream.)
//            delay(period.inWholeMilliseconds)
//        }
//    }
}