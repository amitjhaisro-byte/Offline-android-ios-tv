package com.amitjha.offlineairtv

/**
 * Hardware boundary for Offline AirTV.
 * Implement this interface after selecting the RF receiver hardware.
 */
interface ReceiverBackend {
    fun hardwareStatus(): String
    fun scan(startKhz: Int, endKhz: Int, stepKhz: Int): List<FoundService>
    fun tune(service: FoundService): PlaybackSource?
}

data class FoundService(
    val name: String,
    val frequencyKhz: Int,
    val standard: String,
    val signalLevel: Int
)

data class PlaybackSource(val description: String, val nativeHandle: Long? = null)

/** Safe placeholder: reports no receiver and never invents channels. */
class UnconfiguredReceiverBackend : ReceiverBackend {
    override fun hardwareStatus() =
        "No compatible TV receiver driver configured. An antenna alone is not a decoder."

    override fun scan(startKhz: Int, endKhz: Int, stepKhz: Int): List<FoundService> {
        require(startKhz > 0 && endKhz >= startKhz && stepKhz > 0) {
            "Invalid scan range"
        }
        return emptyList()
    }

    override fun tune(service: FoundService): PlaybackSource? = null
}
