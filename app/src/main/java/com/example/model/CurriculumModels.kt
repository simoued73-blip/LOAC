package com.example.model

data class Subject(
    val id: String,
    val nameAr: String,
    val nameFr: String,
    val description: String,
    val iconKey: String
)

data class RuleBox(
    val title: String,
    val content: String,
    val isLtrFormula: Boolean = false
)

data class ExampleBox(
    val problem: String,
    val solution: String,
    val isLtrFormula: Boolean = false
)

data class KeyTerm(
    val termAr: String,
    val termFr: String,
    val definition: String
)

data class ExerciseItem(
    val id: String,
    val question: String,
    val hint: String,
    val options: List<String>,
    val correctIndex: Int,
    val stepByStepSolution: String,
    val isLtrContent: Boolean = false
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val isLtrContent: Boolean = false
)

data class MatchPair(
    val id: String,
    val left: String,
    val right: String,
    val isLeftLtr: Boolean = false
)

data class FlashcardItem(
    val id: String,
    val front: String,
    val back: String,
    val isFrontLtr: Boolean = false
)

enum class PuzzleMode {
    FILL_BLANK,
    ORDER_STEPS
}

data class SequenceOrBlankItem(
    val id: String,
    val prompt: String,
    val mode: PuzzleMode,
    /** For FILL_BLANK: selectable word bank; for ORDER_STEPS: steps in shuffled display order or logical order */
    val items: List<String>,
    /** For FILL_BLANK: exact correct word(s) index list (single or multiple blanks); for ORDER_STEPS: indices of `items` in the right order */
    val correctIndices: List<Int>,
    val explanation: String
)

enum class GameType(
    val titleAr: String,
    val subtitleAr: String,
    val xpReward: Int
) {
    QUIZ_SPEED("تحدي السرعة", "أسئلة سريعة مع المؤقت", 40),
    MATCHING("ربط المصطلحات", "صل كل مفهوم بتعريفه الصحيح", 35),
    FLASHCARDS("بطاقات الذاكرة", "اقلب البطاقة واختبر حفظك", 25),
    BLANK_ORDER("املأ ورتّب", "أكمل الفراغات ورتّب الخطوات", 35)
}

data class Lesson(
    val id: String,
    val subjectId: String,
    val semester: Int,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val estimatedMinutes: Int,
    val summaryPoints: List<String>,
    val rules: List<RuleBox>,
    val examples: List<ExampleBox>,
    val keyTerms: List<KeyTerm>,
    val commonMistake: String,
    val exercises: List<ExerciseItem>,
    val quizQuestions: List<QuizQuestion>,
    val matchPairs: List<MatchPair>,
    val flashcards: List<FlashcardItem>,
    val puzzles: List<SequenceOrBlankItem>
)

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val isUnlocked: Boolean,
    val iconKey: String
)

enum class LessonFilter(val label: String) {
    ALL("الكل"),
    NEW("جديد"),
    LEARNING("قيد الإتقان"),
    MASTERED("متقن")
}

enum class LessonTab(val label: String) {
    EXPLAIN("الشرح"),
    EXERCISES("التمارين"),
    GAMES("الألعاب"),
    TUTOR("المساعد")
}
