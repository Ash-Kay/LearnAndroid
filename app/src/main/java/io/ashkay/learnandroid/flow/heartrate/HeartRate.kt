package io.ashkay.learnandroid.flow.heartrate

data class HeartRate(
    val sensorId: Int,
    val heartRate: Int,
    val timeStamp: Long,
    val state: HeartRateState,
)

enum class HeartRateState {
    OFFLINE,
    ONLINE,
    ACTIVE,
}