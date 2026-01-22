package org.acme.subscription.deprecated

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class IntervalTimer(
    private val scope: CoroutineScope
) {
    private var job: Job? = null

    /**
     * Starts the timer at the next full hour, then repeats every intervalH hours.
     */
    fun start(intervalH: Int, block: suspend () -> Unit) {
        job?.cancel()

        job = scope.launch {
            // Compute next full hour
            val now = LocalDateTime.now()
            // var startTime = now.withMinute(0).withSeconds(0).withNano(0).plusHours(1)

            // ####### Test code #######################
             val startTime = now.withMinute(0).plusSeconds(10).withNano(0).plusHours(0)
            // ####### Test code #######################

            // initial delay until next full hour
            val initialDelayMillis = ChronoUnit.MILLIS.between(now, startTime)
            delay(initialDelayMillis)

            while (isActive) {
                block()

                // ####### Test code #######################
                delay(intervalH.toLong() * 1000)  // repeat every intervalH SECONDS
                // ####### Test code #######################

            // delay(intervalH.toLong() * 3600 * 1000)  // repeat every intervalH hours
            }
        }
    }

    fun stop() {
        job?.cancel()
    }
}