package com.leo.app.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import com.leo.app.models.Goal
import com.leo.app.models.Milestone
import com.leo.app.models.Task
import com.leo.app.models.TimeBlock
import com.leo.app.models.UserProfile
import kotlinx.coroutines.tasks.await

class FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun saveUserProfile(profile: UserProfile) {
        db.collection("users").document(profile.id).set(profile).await()
    }

    suspend fun getUserProfile(userId: String): UserProfile? {
        val snapshot = db.collection("users").document(userId).get().await()
        return snapshot.toObject(UserProfile::class.java)
    }

    suspend fun saveGoal(goal: Goal) {
        db.collection("goals").document(goal.id).set(goal).await()
    }

    suspend fun getGoals(userId: String): List<Goal> {
        val snapshot = db.collection("goals").whereEqualTo("userId", userId).get().await()
        return snapshot.toObjects(Goal::class.java)
    }

    // Similar methods for Milestone, Task, TimeBlock can be implemented here
    // as per cloud sync logic, but in V1.0 TimeBlock might be device-local only.
    // The brief mentioned "TimeBlock sync is deferred to V1.1", so we will omit it.

    suspend fun saveMilestone(milestone: Milestone) {
        db.collection("milestones").document(milestone.id).set(milestone).await()
    }

    suspend fun saveTask(task: Task) {
        db.collection("tasks").document(task.id).set(task).await()
    }
}
