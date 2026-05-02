package com.leo.app.scheduler

import com.leo.app.models.Task
import com.leo.app.models.TimeBlock
import com.leo.app.models.TimeBlockType
import java.util.concurrent.TimeUnit

class OverloadedException(val overageMinutes: Int) : Exception("You are overloaded.")

object LeoScheduler {

    /**
     * Deterministically schedules tasks starting from [startTime].
     * Alternates between work (Lock In) and rest (Recover) if needed.
     * @param tasks the list of tasks to schedule
     * @param startTime the start time in milliseconds
     * @param maxAvailableMinutes the maximum allowed time. If exceeded, throws OverloadedException.
     * @return a list of TimeBlocks
     */
    fun schedule(
        tasks: List<Task>,
        startTime: Long,
        maxAvailableMinutes: Int = 8 * 60 // Default 8 hours
    ): List<TimeBlock> {
        val blocks = mutableListOf<TimeBlock>()
        var currentTime = startTime
        var totalScheduledMinutes = 0

        for (task in tasks) {
            if (totalScheduledMinutes + task.durationMinutes > maxAvailableMinutes) {
                val overage = totalScheduledMinutes + task.durationMinutes - maxAvailableMinutes
                throw OverloadedException(overage)
            }

            // Work Block
            val endTime = currentTime + TimeUnit.MINUTES.toMillis(task.durationMinutes.toLong())
            blocks.add(
                TimeBlock(
                    taskId = task.id,
                    title = task.title,
                    startTime = currentTime,
                    endTime = endTime,
                    type = TimeBlockType.WORK.name
                )
            )
            currentTime = endTime
            totalScheduledMinutes += task.durationMinutes

            // Mandatory Recover Block after work (e.g., 10 minutes)
            val restDuration = 10
            if (totalScheduledMinutes + restDuration <= maxAvailableMinutes) {
                val restEndTime = currentTime + TimeUnit.MINUTES.toMillis(restDuration.toLong())
                blocks.add(
                    TimeBlock(
                        taskId = null,
                        title = "Recover",
                        startTime = currentTime,
                        endTime = restEndTime,
                        type = TimeBlockType.REST.name
                    )
                )
                currentTime = restEndTime
                totalScheduledMinutes += restDuration
            }
        }

        return blocks
    }
}
