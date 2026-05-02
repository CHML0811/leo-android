package com.leo.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.leo.app.models.Goal
import com.leo.app.models.Milestone
import com.leo.app.models.Task
import com.leo.app.models.TimeBlock
import com.leo.app.models.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM user_profiles LIMIT 1")
    fun getUserProfile(): Flow<UserProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(profile: UserProfile)

    @Query("SELECT * FROM goals ORDER BY createdAt DESC")
    fun getGoals(): Flow<List<Goal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: Goal)

    @Query("SELECT * FROM milestones WHERE goalId = :goalId ORDER BY `order` ASC")
    fun getMilestonesForGoal(goalId: String): Flow<List<Milestone>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMilestone(milestone: Milestone)

    @Query("SELECT * FROM tasks WHERE goalId = :goalId OR milestoneId = :milestoneId")
    fun getTasks(goalId: String?, milestoneId: String?): Flow<List<Task>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)

    @Query("SELECT * FROM time_blocks ORDER BY startTime ASC")
    fun getTimeBlocks(): Flow<List<TimeBlock>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimeBlock(timeBlock: TimeBlock)
}
