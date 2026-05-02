package com.leo.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.leo.app.models.Goal
import com.leo.app.models.Milestone
import com.leo.app.models.Task
import com.leo.app.models.TimeBlock
import com.leo.app.models.UserProfile

@Database(
    entities = [
        UserProfile::class,
        Goal::class,
        Milestone::class,
        Task::class,
        TimeBlock::class
    ],
    version = 1,
    exportSchema = false
)
abstract class LeoDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: LeoDatabase? = null

        fun getDatabase(context: Context): LeoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LeoDatabase::class.java,
                    "leo_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
