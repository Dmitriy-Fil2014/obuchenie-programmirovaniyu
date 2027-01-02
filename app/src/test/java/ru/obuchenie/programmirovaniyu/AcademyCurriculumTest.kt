package ru.obuchenie.programmirovaniyu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AcademyCurriculumTest {
    @Test
    fun coreLanguageCoursesContainAtLeastOneHundredLessons() {
        listOf("Python", "Java", "C++", "C#", "Kotlin", "JavaScript").forEach { language ->
            assertTrue("$language must have at least 100 lessons", academyCourseCount(language) >= 100)
            assertEquals("$language lesson sequence must not contain duplicate titles",
                academyLessonTitles(language).size, academyLessonTitles(language).distinct().size)
        }
    }

    @Test
    fun beginnerFoundationComesBeforeVariables() {
        listOf("Python", "Java", "C++", "C#", "Kotlin", "JavaScript").forEach { language ->
            val titles = academyLessonTitles(language)
            val variablesIndex = titles.indexOfFirst { it.contains("Переменные") }
            assertTrue("$language must introduce computer and file basics first", variablesIndex >= 3)
            assertTrue(titles.take(variablesIndex).any { it.contains("Что такое программа") || it.contains("Первый проект") })
        }
    }

    @Test
    fun firstLessonsHaveACompleteLearningStructure() {
        val lesson = academyLesson("Python", 0)
        assertEquals(20, lesson.durationMinutes)
        assertTrue(lesson.goal.isNotBlank())
        assertTrue(lesson.explanation.length > 300)
        assertTrue(lesson.guidedPractice.isNotBlank())
        assertTrue(lesson.independentPractice.isNotBlank())
        assertTrue(lesson.commonMistakes.isNotBlank())
        assertTrue(lesson.knowledgeCheck.isNotBlank())
    }
    @Test
    fun everyLessonHasAnEndOfLessonMultipleChoiceQuiz() {
        listOf("Python", "Java", "C++", "C#", "Kotlin", "JavaScript").forEach { language ->
            val quiz = academyQuiz(language, 0)
            assertTrue(quiz.question.isNotBlank())
            assertTrue(quiz.options.size >= 3)
            assertTrue(quiz.correctIndexes.isNotEmpty())
            assertTrue(quiz.correctIndexes.all { it in quiz.options.indices })
            val laterQuiz = academyQuiz(language, 25)
            assertTrue(laterQuiz.question.isNotBlank())
            assertTrue(laterQuiz.options.size >= 3)
            assertTrue(laterQuiz.correctIndexes.isNotEmpty())
        }
    }

}
