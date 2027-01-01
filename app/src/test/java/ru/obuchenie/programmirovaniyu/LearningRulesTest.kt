package ru.obuchenie.programmirovaniyu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LearningRulesTest {
    @Test
    fun answerValidationTrimsWhitespaceAndIgnoresCase() {
        assertTrue(isAnswerCorrect("  CoNsT  ", "const"))
        assertTrue(isAnswerCorrect(" git commit ", "git commit"))
    }

    @Test
    fun answerValidationRejectsIncorrectAnswers() {
        assertFalse(isAnswerCorrect("let", "const"))
        assertFalse(isAnswerCorrect("", "type"))
    }

    @Test
    fun advancedLessonsHaveHigherOneTimeReward() {
        assertEquals(30, lessonReward("Rust"))
        assertEquals(30, lessonReward("C++"))
        assertEquals(15, lessonReward("Python"))
        assertEquals(15, lessonReward("Kotlin"))
    }

    @Test
    fun androidRoadmapContainsRoleRelevantTechnologies() {
        val roadmap = professionRoadmap("Android-разработчик")
        assertTrue(roadmap.contains("Jetpack Compose"))
        assertTrue(roadmap.contains("Room"))
    }

    @Test
    fun qaAutomationHasItsOwnLearningPath() {
        val roadmap = professionRoadmap("QA Automation Engineer")
        assertTrue(roadmap.contains("Page Object"))
        assertTrue(roadmap.contains("API-тесты"))
    }
}
