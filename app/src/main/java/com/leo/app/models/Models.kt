package com.leo.app.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "user_profiles")
data class UserProfile(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val email: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val targetDate: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val isCompleted: Boolean = false
)

@Entity(tableName = "milestones")
data class Milestone(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val goalId: String = "",
    val title: String = "",
    val isCompleted: Boolean = false,
    val order: Int = 0
)

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val milestoneId: String? = null,
    val goalId: String? = null,
    val title: String = "",
    val durationMinutes: Int = 30,
    val isCompleted: Boolean = false
)

@Entity(tableName = "time_blocks")
data class TimeBlock(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val taskId: String? = null,
    val title: String = "",
    val startTime: Long = 0L,
    val endTime: Long = 0L,
    val type: String = TimeBlockType.WORK.name
)

enum class TimeBlockType {
    WORK, REST, SLEEP
}
