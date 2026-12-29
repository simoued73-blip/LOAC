package com.example.data

import com.example.model.Lesson
import kotlinx.coroutines.delay

data class TutorChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val isSampleNotice: Boolean = false
)

interface AiTutorRepository {
    val isLiveAiEnabled: Boolean
    suspend fun askTutor(
        lesson: Lesson,
        question: String,
        history: List<TutorChatMessage>
    ): String
}

/**
 * Fallback sample tutor used when Firebase AI Logic is not enabled.
 * Generates clearly labeled sample guidance strictly from the bundled lesson content.
 */
class SampleAiTutorRepository : AiTutorRepository {
    override val isLiveAiEnabled: Boolean = false

    override suspend fun askTutor(
        lesson: Lesson,
        question: String,
        history: List<TutorChatMessage>
    ): String {
        delay(350L)
        val q = question.lowercase()
        val firstRule = lesson.rules.firstOrNull()
        val firstExample = lesson.examples.firstOrNull()
        val firstTerm = lesson.keyTerms.firstOrNull()

        return buildString {
            appendLine("رد نموذجي تجريبي (يتطلب تفعيل Firebase للذكاء الاصطناعي المباشر):")
            appendLine()
            when {
                q.contains("دارج") || q.contains("بسط") || q.contains("شرح") -> {
                    appendLine("باش تفهم درس \"${lesson.title}\" بالزربة:")
                    lesson.summaryPoints.take(3).forEachIndexed { idx, pt ->
                        appendLine("${idx + 1}. $pt")
                    }
                    if (firstRule != null) {
                        appendLine()
                        appendLine("القاعدة الذهبية: ${firstRule.title} ← ${firstRule.content}")
                    }
                }
                q.contains("مثال") || q.contains("تمرين") -> {
                    if (firstExample != null) {
                        appendLine("ها هو مثال تطبيقي من الدرس:")
                        appendLine("• المعطى: ${firstExample.problem}")
                        appendLine("• الحل: ${firstExample.solution}")
                    }
                    val firstEx = lesson.exercises.firstOrNull()
                    if (firstEx != null) {
                        appendLine()
                        appendLine("جرب تحل هذا التمرين: ${firstEx.question}")
                        appendLine("تلميح: ${firstEx.hint}")
                    }
                }
                q.contains("خطأ") || q.contains("صعيب") || q.contains("نصيح") -> {
                    appendLine("انتبه لهذا الخطأ الشائع:")
                    appendLine(lesson.commonMistake)
                }
                else -> {
                    appendLine("في درس \"${lesson.title}\" أهم فكرة هي:")
                    appendLine(lesson.summaryPoints.firstOrNull() ?: lesson.subtitle)
                    if (firstTerm != null) {
                        appendLine()
                        appendLine("مصطلح أساسي: ${firstTerm.termAr} (${firstTerm.termFr}) — ${firstTerm.definition}")
                    }
                }
            }
        }.trim()
    }
}
