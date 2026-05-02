package com.leo.app.services

class CurriculumService {
    // In production, this uses an LLM (Claude/Gemini) to break down a topic
    // into its fundamental "first principles" to populate knowledge cards during rest.

    suspend fun decomposeGoal(topic: String): List<String> {
        // Mock generation
        return listOf(
            "What is the absolute core foundation of $topic?",
            "What are the irreducible parts that make up $topic?",
            "How do these parts interact to create the whole?",
            "What assumptions are we making about $topic that can be challenged?"
        )
    }
}
