package org.swi.universal

import android.os.Build
import android.os.SystemClock

object Diagnostics {
    const val TARGET_MS = 4700L
    const val HARD_LIMIT_MS = 9400L

    data class Result(
        val device: String,
        val android: String,
        val abi: String,
        val sentinel: String,
        val evidence: String,
        val authority: String,
        val elapsedMs: Long,
        val withinTarget: Boolean,
        val withinLimit: Boolean,
        val overall: String
    )

    fun run(): Result {
        val start = SystemClock.elapsedRealtime()

        // Bounded local observations only. No network calls,
        // external application launches, or blocking file scans.
        val device = "${Build.MANUFACTURER} ${Build.MODEL}"
        val android = Build.VERSION.RELEASE ?: "UNKNOWN"
        val abi = Build.SUPPORTED_ABIS.firstOrNull() ?: "UNKNOWN"

        // Termux private storage is not accessible to this APK.
        // Do not fabricate Sentinel or evidence verification.
        val sentinel = "UNKNOWN - NOT CONNECTED"
        val evidence = "UNKNOWN - NOT CONNECTED"
        val authority = "NOT GRANTED"

        val elapsed = SystemClock.elapsedRealtime() - start
        val target = elapsed <= TARGET_MS
        val limit = elapsed <= HARD_LIMIT_MS

        val overall = if (limit) "DEGRADED" else "UNKNOWN"

        return Result(
            device, android, abi, sentinel, evidence,
            authority, elapsed, target, limit, overall
        )
    }
}
