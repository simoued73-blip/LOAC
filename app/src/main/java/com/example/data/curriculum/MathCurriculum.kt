package com.example.data.curriculum

import com.example.model.ExampleBox
import com.example.model.ExerciseItem
import com.example.model.FlashcardItem
import com.example.model.KeyTerm
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.PuzzleMode
import com.example.model.QuizQuestion
import com.example.model.RuleBox
import com.example.model.SequenceOrBlankItem

object MathCurriculum {
    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "math_1",
            subjectId = "math",
            semester = 1,
            orderIndex = 1,
            title = "الأعداد الجذرية: الجمع والطرح",
            subtitle = "توحيد المقامات وتبسيط المجموع والفرق",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "العدد الجذري يُكتب على شكل كسر a/b حيث a عدد صحيح نسبي و b عدد صحيح نسبي غير منعدم.",
                "لجمع أو طرح عددين جذريين لهما نفس المقام نحتفظ بالمقام ونجمع أو نطرح البسطين.",
                "إذا كان المقامان مختلفين نوحد المقامات أولاً بالبحث عن مضاعف مشترك."
            ),
            rules = listOf(
                RuleBox("نفس المقام", "a/b + c/b = (a + c) / b   |   a/b - c/b = (a - c) / b", true),
                RuleBox("مقامان مختلفان", "a/b + c/d = (a×d + b×c) / (b×d)", true),
                RuleBox("العدد المقابل", "-(a/b) = (-a)/b = a/(-b)", true)
            ),
            examples = listOf(
                ExampleBox("احسب: 2/3 + 5/6", "2/3 + 5/6 = 4/6 + 5/6 = 9/6 = 3/2", true),
                ExampleBox("احسب: 7/4 - 2/3", "7/4 - 2/3 = 21/12 - 8/12 = 13/12", true)
            ),
            keyTerms = listOf(
                KeyTerm("عدد جذري", "Nombre rationnel", "كل عدد يمكن كتابته على شكل كسر a/b حيث b ≠ 0."),
                KeyTerm("مقام موحد", "Dénominateur commun", "مضاعف مشترك لمقامات الكسور المراد جمعها."),
                KeyTerm("اختزال", "Simplification", "قسمة البسط والمقام على نفس القاسم المشترك غير المنعدم.")
            ),
            commonMistake = "انتبه! لا نجمع المقامات أبداً: 1/2 + 1/3 لا يساوي 2/5، بل نوحد المقامات فنحصل على 5/6.",
            exercises = listOf(
                ExerciseItem("m1_e1", "ما ناتج: 3/5 + 1/5 ؟", "لهما نفس المقام، اجمع البسطين فقط.", listOf("4/10", "4/5", "3/25", "2/5"), 1, "نحتفظ بالمقام 5 ونجمع 3 + 1 = 4 إذن الناتج 4/5."),
                ExerciseItem("m1_e2", "ما ناتج: 1/2 + 1/4 ؟", "المقام الموحد هو 4.", listOf("2/6", "3/4", "1/8", "2/4"), 1, "1/2 = 2/4، ثم 2/4 + 1/4 = 3/4."),
                ExerciseItem("m1_e3", "بسط الكسر 12/18 إلى أبسط صورة:", "اقسم البسط والمقام على القاسم الأكبر 6.", listOf("2/3", "3/4", "6/9", "4/6"), 0, "12 ÷ 6 = 2 و 18 ÷ 6 = 3 إذن الجواب 2/3.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m1_q1", "1/3 + 1/6 = ؟", listOf("2/9", "1/2", "2/6", "1/9"), 1, "1/3 = 2/6، ثم 2/6 + 1/6 = 3/6 = 1/2."),
                QuizQuestion("m1_q2", "مقابل العدد الجذري -5/7 هو:", listOf("-5/7", "7/5", "5/7", "-7/5"), 2, "مقابل عدد سالب هو نفسه بإشارة موجبة: 5/7."),
                QuizQuestion("m1_q3", "5/4 - 3/4 = ؟", listOf("1/2", "2/0", "8/4", "1/4"), 0, "5/4 - 3/4 = 2/4 = 1/2."),
                QuizQuestion("m1_q4", "أي عدد غير مسموح به في المقام؟", listOf("1", "-1", "0", "2"), 2, "القسمة على 0 غير معرفة في الرياضيات.")
            ),
            matchPairs = listOf(
                MatchPair("m1_p1", "1/2 + 1/2", "1", true),
                MatchPair("m1_p2", "مقابل 3/5", "-3/5"),
                MatchPair("m1_p3", "اختزال 6/9", "2/3"),
                MatchPair("m1_p4", "المقام المشترك لـ 2 و 3", "6")
            ),
            flashcards = listOf(
                FlashcardItem("m1_f1", "العدد الجذري", "عدد يُكتب على شكل a/b حيث a∈ℤ و b∈ℤ*."),
                FlashcardItem("m1_f2", "a/b + c/b", "(a + c) / b", true),
                FlashcardItem("m1_f3", "جمع عدد جذري مع مقابله", "يساوي دائماً الصفر (0)."),
                FlashcardItem("m1_f4", "Dénominateur", "المقام (العدد السفلي في الكسر).", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m1_z1", "لجمع عددين جذريين مختلفي المقام نقوم أولاً بـ ________ المقامات.", PuzzleMode.FILL_BLANK, listOf("توحيد", "حذف", "ضرب البسطين", "عكس"), listOf(0), "توحيد المقامات شرط أساسي قبل الجمع أو الطرح."),
                SequenceOrBlankItem("m1_z2", "رتب خطوات حساب 1/2 + 1/3:", PuzzleMode.ORDER_STEPS, listOf("جمع البسطين لنحصل على 5/6", "إيجاد المقام الموحد 6", "تحويل الكسرين إلى 3/6 و 2/6"), listOf(1, 2, 0), "نبدأ بالمقام الموحد، ثم نحوّل الكسرين، ثم نجمع البسطين.")
            )
        ),
        Lesson(
            id = "math_2",
            subjectId = "math",
            semester = 1,
            orderIndex = 2,
            title = "الأعداد الجذرية: الجداء والخارج",
            subtitle = "ضرب الكسور، المقلوب وقسمة الأعداد الجذرية",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "جداء عددين جذريين يساوي جداء البسطين على جداء المقامين، دون حاجة لتوحيد المقامات.",
                "قاعدة الإشارات: جداء عددين لهما نفس الإشارة موجب، ومختلفي الإشارة سالب.",
                "لقسمة عدد جذري على آخر غير منعدم، نضرب الأول في مقلوب الثاني."
            ),
            rules = listOf(
                RuleBox("الجداء", "(a/b) × (c/d) = (a × c) / (b × d)", true),
                RuleBox("المقلوب", "Inverse(a/b) = b/a   (a ≠ 0, b ≠ 0)", true),
                RuleBox("الخارج", "(a/b) ÷ (c/d) = (a/b) × (d/c)", true)
            ),
            examples = listOf(
                ExampleBox("احسب: (2/5) × (-3/7)", "(2×(-3)) / (5×7) = -6/35", true),
                ExampleBox("احسب: (4/3) ÷ (2/9)", "(4/3) × (9/2) = 36/6 = 6", true)
            ),
            keyTerms = listOf(
                KeyTerm("جداء", "Produit", "نتيجة عملية الضرب."),
                KeyTerm("مقلوب", "Inverse", "مقلوب الكسر a/b هو b/a وجداؤهما يساوي 1."),
                KeyTerm("خارج", "Quotient", "نتيجة عملية القسمة.")
            ),
            commonMistake = "لا تضرب الكسر الأول في الثاني دون قلب الكسر الثاني عند القسمة!",
            exercises = listOf(
                ExerciseItem("m2_e1", "احسب: (3/4) × (2/3)", "اختزل العدد 3 مع 3 قبل الضرب.", listOf("1/2", "5/7", "6/7", "1/3"), 0, "(3×2)/(4×3) = 6/12 = 1/2."),
                ExerciseItem("m2_e2", "ما هو مقلوب العدد -4/5 ؟", "اقلب البسط والمقام مع الاحتفاظ بالإشارة.", listOf("4/5", "-5/4", "5/4", "-4/5"), 1, "مقلوب -4/5 هو -5/4 لأن جداءهما يساوي 1."),
                ExerciseItem("m2_e3", "احسب: (5/2) ÷ (5/4)", "اضرب 5/2 في مقلوب 5/4.", listOf("2", "1/2", "25/8", "4"), 0, "(5/2) × (4/5) = 20/10 = 2.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m2_q1", "(-2/3) × (-3/2) = ؟", listOf("-1", "1", "0", "4/9"), 1, "سالب × سالب = موجب، ومقلوب الكسر في الكسر = 1."),
                QuizQuestion("m2_q2", "هل يحتاج ضرب الكسور لتوحيد المقام؟", listOf("نعم دائماً", "لا", "أحياناً", "عند الطرح فقط"), 1, "في الجداء نضرب البسط في البسط والمقام في المقام مباشرة."),
                QuizQuestion("m2_q3", "مقلوب العدد 7 هو:", listOf("-7", "1/7", "7/1", "0"), 1, "العدد 7 = 7/1 إذن مقلوبه 1/7."),
                QuizQuestion("m2_q4", "(1/2) ÷ (1/4) = ؟", listOf("1/8", "2", "1/2", "4"), 1, "(1/2) × (4/1) = 4/2 = 2.")
            ),
            matchPairs = listOf(
                MatchPair("m2_p1", "مقلوب 2/5", "5/2"),
                MatchPair("m2_p2", "سالب × سالب", "موجب"),
                MatchPair("m2_p3", "a/b × b/a", "1", true),
                MatchPair("m2_p4", "سالب × موجب", "سالب")
            ),
            flashcards = listOf(
                FlashcardItem("m2_f1", "Inverse d'un rationnel", "مقلوب a/b هو b/a حيث a, b ≠ 0.", true),
                FlashcardItem("m2_f2", "قاعدة القسمة", "نضرب الكسر الأول في مقلوب الكسر الثاني."),
                FlashcardItem("m2_f3", "جداء الإشارتين (-) × (-)", "ناتج موجب (+) دائماً."),
                FlashcardItem("m2_f4", "الاختزال قبل الضرب", "يجعل الحساب أسرع وأقل عرضة للخطأ.")
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m2_z1", "لقسمة عدد جذري على آخر غير منعدم، نضرب الأول في ________ الثاني.", PuzzleMode.FILL_BLANK, listOf("مقلوب", "مقابل", "نصف", "مربع"), listOf(0), "القسمة هي الضرب في المقلوب."),
                SequenceOrBlankItem("m2_z2", "رتب خطوات حساب (2/3) ÷ (4/9):", PuzzleMode.ORDER_STEPS, listOf("الاختزال لنحصل على 3/2", "تحويل القسمة إلى ضرب في المقلوب: (2/3)×(9/4)", "ضرب البسطين والمقامين: 18/12"), listOf(1, 2, 0), "نقلب أولاً، ثم نضرب، ثم نختزل الناتج.")
            )
        ),
        Lesson(
            id = "math_3",
            subjectId = "math",
            semester = 1,
            orderIndex = 3,
            title = "القوى (Les puissances)",
            subtitle = "الأس الصحيح، خواص القوى والكتابة العلمية",
            estimatedMinutes = 14,
            summaryPoints = listOf(
                "القوة aⁿ تعني ضرب العدد a في نفسه n مرة (مع a ≠ 0 فإن a⁰ = 1).",
                "في ضرب قوتين لهما نفس الأساس نجمع الأسين، وفي قسمتهما نطرح الأسين.",
                "الكتابة العلمية لعدد عشري موجب هي a × 10ⁿ حيث 1 ≤ a < 10."
            ),
            rules = listOf(
                RuleBox("ضرب نفس الأساس", "aᵐ × aⁿ = aᵐ⁺ⁿ", true),
                RuleBox("خارج نفس الأساس", "aᵐ / aⁿ = aᵐ⁻ⁿ", true),
                RuleBox("قوة القوة", "(aᵐ)ⁿ = aᵐˣⁿ   |   a⁻ⁿ = 1/aⁿ", true)
            ),
            examples = listOf(
                ExampleBox("بسط: 2³ × 2⁴", "2³⁺⁴ = 2⁷ = 128", true),
                ExampleBox("الكتابة العلمية للعدد 4500", "4.5 × 10³", true)
            ),
            keyTerms = listOf(
                KeyTerm("أساس", "Base", "العدد الذي يتكرر ضربه في نفسه."),
                KeyTerm("أس", "Exposant", "عدد مرات تكرار الأساس."),
                KeyTerm("كتابة علمية", "Écriture scientifique", "كتابة عدد على شكل a × 10ⁿ مع 1 ≤ a < 10.")
            ),
            commonMistake = "احذر! (2³)² = 2⁶ وليس 2⁵، وأيضاً (-3)² = 9 بينما -3² = -9.",
            exercises = listOf(
                ExerciseItem("m3_e1", "ما قيمة 5⁰ ؟", "أي عدد غير منعدم أسه صفر يساوي...", listOf("0", "1", "5", "-1"), 1, "حسب القاعدة: a⁰ = 1 لكل a ≠ 0."),
                ExerciseItem("m3_e2", "بسط التعبير: 3⁴ × 3²", "اجمع الأسين.", listOf("3⁶", "3⁸", "9⁶", "3²"), 0, "3⁴ × 3² = 3⁴⁺² = 3⁶."),
                ExerciseItem("m3_e3", "الكتابة العلمية للعدد 0.0072 هي:", "حرك الفاصلة 3 مرات نحو اليمين.", listOf("7.2 × 10³", "7.2 × 10⁻³", "72 × 10⁻⁴", "0.72 × 10⁻²"), 1, "لأن 1 ≤ 7.2 < 10 وحركنا الفاصلة لليمين بـ 3 مراتب.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m3_q1", "(-2)³ = ؟", listOf("6", "-6", "8", "-8"), 3, "(-2)×(-2)×(-2) = -8 لأن الأس فردي."),
                QuizQuestion("m3_q2", "10⁵ ÷ 10² = ؟", listOf("10³", "10⁷", "10¹⁰", "10²·⁵"), 0, "نطرح الأسين: 5 - 2 = 3."),
                QuizQuestion("m3_q3", "(-1)¹⁰⁰ = ؟", listOf("-1", "1", "100", "-100"), 1, "الأس 100 زوجي إذن الناتج موجب: 1."),
                QuizQuestion("m3_q4", "في الكتابة العلمية a × 10ⁿ يكون a:", listOf("0 ≤ a < 1", "1 ≤ a < 10", "a > 10", "a سالب"), 1, "شرط الكتابة العلمية هو 1 ≤ a < 10.")
            ),
            matchPairs = listOf(
                MatchPair("m3_p1", "a⁰ (a≠0)", "1", true),
                MatchPair("m3_p2", "a² × a³", "a⁵", true),
                MatchPair("m3_p3", "a⁻²", "1 / a²", true),
                MatchPair("m3_p4", "10³", "1000", true)
            ),
            flashcards = listOf(
                FlashcardItem("m3_f1", "قوة أساسها سالب وأسها زوجي", "تكون دائماً موجبة."),
                FlashcardItem("m3_f2", "(aᵐ)ⁿ", "aᵐˣⁿ", true),
                FlashcardItem("m3_f3", "10⁻³", "0.001", true),
                FlashcardItem("m3_f4", "Écriture scientifique", "a × 10ⁿ مع 1 ≤ a < 10.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m3_z1", "عند ضرب قوتين لهما نفس الأساس نحتفظ بالأساس و________ الأسين.", PuzzleMode.FILL_BLANK, listOf("نجمع", "نطرح", "نضرب", "نقسم"), listOf(0), "aᵐ × aⁿ = aᵐ⁺ⁿ."),
                SequenceOrBlankItem("m3_z2", "رتب القوى التالية من الأصغر إلى الأكبر:", PuzzleMode.ORDER_STEPS, listOf("2⁴ = 16", "2⁰ = 1", "2³ = 8", "2² = 4"), listOf(1, 3, 2, 0), "1 < 4 < 8 < 16.")
            )
        ),
        Lesson(
            id = "math_4",
            subjectId = "math",
            semester = 1,
            orderIndex = 4,
            title = "المستقيمات الهامة في المثلث",
            subtitle = "الواسطات، المنصفات، المتوسطات والارتفاعات",
            estimatedMinutes = 13,
            summaryPoints = listOf(
                "واسطات أضلاع المثلث تتلاقى في مركز الدائرة المحيطة بالمثلث.",
                "منصفات زوايا المثلث تتلاقى في مركز الدائرة المحاطة بالمثلث.",
                "المتوسطات تتلاقى في مركز ثقل المثلث، والارتفاعات تتلاقى في المركز العمودي."
            ),
            rules = listOf(
                RuleBox("الواسط", "يمر من منتصف الضلع ويكون عمودياً عليه (Médiatrice)."),
                RuleBox("المنصف", "يقسم الزاوية إلى زاويتين متقايستين (Bissectrice)."),
                RuleBox("الارتفاع", "يمر من رأس المثلث وعمودي على الضلع المقابل (Hauteur).")
            ),
            examples = listOf(
                ExampleBox("كيف ننشئ الدائرة المحيطة بمثلث؟", "نرسم واسطين على الأقل، نقطة تقاطعهما هي المركز O والشعاع هو OA."),
                ExampleBox("موقع مركز ثقل المثلث G", "يوجد دائماً داخل المثلث ويحقق AG = 2/3 AA'.")
            ),
            keyTerms = listOf(
                KeyTerm("واسط", "Médiatrice", "المستقيم العمودي على القطعة في منتصفها."),
                KeyTerm("مركز الثقل", "Centre de gravité", "نقطة تلاقي متوسطات المثلث."),
                KeyTerm("المركز العمودي", "Orthocentre", "نقطة تلاقي ارتفاعات المثلث.")
            ),
            commonMistake = "لا تخلط بين الواسط والارتفاع: الواسط يمر من المنتصف وعمودي، أما الارتفاع فيمر من الرأس المقابل وعمودي.",
            exercises = listOf(
                ExerciseItem("m4_e1", "ما اسم نقطة تلاقي منصفات زوايا المثلث؟", "هي مركز دائرة تمس الأضلاع من الداخل.", listOf("مركز الدائرة المحاطة", "مركز الدائرة المحيطة", "مركز الثقل", "المركز العمودي"), 0, "المنصفات تتلاقى في مركز الدائرة المحاطة بالمثلث."),
                ExerciseItem("m4_e2", "المستقيم الذي يربط بين رأس المثلث ومنتصف الضلع المقابل هو:", "يسمى Médiane بالفرنسية.", listOf("ارتفاع", "متوسط", "واسط", "منصف"), 1, "هذا هو تعريف المتوسط (Médiane)."),
                ExerciseItem("m4_e3", "إذا كان G مركز ثقل المثلث و AA' متوسط طوله 9cm فكم طول AG؟", "AG يساوي ثلثي المتوسط.", listOf("3 cm", "4.5 cm", "6 cm", "9 cm"), 2, "AG = (2/3) × 9 = 6 cm.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m4_q1", "الواسطات تتلاقى في:", listOf("مركز الدائرة المحيطة", "مركز الدائرة المحاطة", "المركز العمودي", "منتصف وتر"), 0, "تبتعد بنفس المسافة عن رؤوس المثلث الثلاثة."),
                QuizQuestion("m4_q2", "الارتفاع يكون عمودياً على:", listOf("المنصف", "الضلع المقابل", "الزاوية", "نفسه"), 1, "الارتفاع يمر من رأس ويكون عمودياً على حاملة الضلع المقابل."),
                QuizQuestion("m4_q3", "نقطة تلاقي المتوسطات تسمى:", listOf("مركز الثقل", "المركز العمودي", "المنتصف", "القطر"), 0, "وتُرمز غالباً بالحرف G."),
                QuizQuestion("m4_q4", "مجموع زوايا أي مثلث هو:", listOf("90°", "180°", "270°", "360°"), 1, "مجموع قياسات زوايا المثلث ثابت = 180°.")
            ),
            matchPairs = listOf(
                MatchPair("m4_p1", "الواسطات", "مركز الدائرة المحيطة"),
                MatchPair("m4_p2", "المنصفات", "مركز الدائرة المحاطة"),
                MatchPair("m4_p3", "المتوسطات", "مركز الثقل"),
                MatchPair("m4_p4", "الارتفاعات", "المركز العمودي")
            ),
            flashcards = listOf(
                FlashcardItem("m4_f1", "Médiatrice", "الواسط: عمودي على القطعة في منتصفها.", true),
                FlashcardItem("m4_f2", "Bissectrice", "المنصف: يقسم الزاوية لنصفين متساويين.", true),
                FlashcardItem("m4_f3", "Hauteur", "الارتفاع: يمر من الرأس وعمودي على الضلع المقابل.", true),
                FlashcardItem("m4_f4", "خاصية مركز الثقل G", "AG = 2/3 AA' دائماً.")
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m4_z1", "تتلاقى متوسطات المثلث في نقطة واحدة تسمى مركز ________.", PuzzleMode.FILL_BLANK, listOf("الثقل", "التماثل", "المحيطة", "القائمة"), listOf(0), "نقطة تلاقي المتوسطات هي مركز الثقل G."),
                SequenceOrBlankItem("m4_z2", "رتب خطوات رسم الدائرة المحيطة بمثلث ABC:", PuzzleMode.ORDER_STEPS, listOf("رسم الدائرة التي مركزها O وشعاعها OA", "إنشاء واسط الضلع [AB] وواسط [AC]", "تحديد نقطة التقاطع O"), listOf(1, 2, 0), "ننشئ واسطين، ثم نحدد تقاطعهما O، ثم نرسم الدائرة.")
            )
        ),
        Lesson(
            id = "math_5",
            subjectId = "math",
            semester = 2,
            orderIndex = 1,
            title = "الحساب الحرفي: النشر والتعميل",
            subtitle = "تحويل الجداء إلى مجموع والعكس والمتطابقات",
            estimatedMinutes = 13,
            summaryPoints = listOf(
                "النشر (Développement) هو تحويل جداء إلى مجموع أو فرق.",
                "التعميل (Factorisation) هو تحويل مجموع أو فرق إلى جداء بالبحث عن عامل مشترك.",
                "المتطابقة الهامة الأولى تساعد في نشر مربع مجموع بسرعة."
            ),
            rules = listOf(
                RuleBox("التوزيعية", "k(a + b) = ka + kb", true),
                RuleBox("النشر المزدوج", "(a + b)(c + d) = ac + ad + bc + bd", true),
                RuleBox("المتطابقة الهامة", "(a + b)² = a² + 2ab + b²", true)
            ),
            examples = listOf(
                ExampleBox("انشر: 3(2x - 5)", "3×2x - 3×5 = 6x - 15", true),
                ExampleBox("عمل: 4x + 12", "4(x + 3)", true)
            ),
            keyTerms = listOf(
                KeyTerm("نشر", "Développement", "كتابة جداء على شكل مجموع أو فرق."),
                KeyTerm("تعميل", "Factorisation", "كتابة مجموع على شكل جداء."),
                KeyTerm("عامل مشترك", "Facteur commun", "عدد أو حرف يتكرر في جميع حدود المجموع.")
            ),
            commonMistake = "انتبه! (x + 3)² = x² + 6x + 9 وليس x² + 9 (لا تنسَ الحد الأوسط 2ab!).",
            exercises = listOf(
                ExerciseItem("m5_e1", "نشر التعبير 5(x + 2) يساوي:", "اضرب 5 في x وفي 2.", listOf("5x + 2", "5x + 10", "x + 10", "7x"), 1, "5×x + 5×2 = 5x + 10."),
                ExerciseItem("m5_e2", "تعميل 6x - 9 هو:", "العامل المشترك بين 6 و 9 هو 3.", listOf("3(2x - 3)", "6(x - 3)", "3(2x + 3)", "2(3x - 9)"), 0, "6x - 9 = 3×2x - 3×3 = 3(2x - 3)."),
                ExerciseItem("m5_e3", "بسط: 4x + 7x - 3x", "اجمع المعاملات فقط.", listOf("8x", "14x", "8", "11x"), 0, "(4 + 7 - 3)x = 8x.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m5_q1", "2(x - 4) = ؟", listOf("2x - 4", "2x - 8", "2x + 8", "-6x"), 1, "2×x - 2×4 = 2x - 8."),
                QuizQuestion("m5_q2", "العامل المشترك في 5a + 5b هو:", listOf("a", "b", "5", "ab"), 2, "العدد 5 مشترك في الحدين معاً."),
                QuizQuestion("m5_q3", "تحويل مجموع إلى جداء يسمى:", listOf("النشر", "التعميل", "التقريب", "الإحصاء"), 1, "التعميل هو عكس النشر."),
                QuizQuestion("m5_q4", "(x + 1)² = ؟", listOf("x² + 1", "x² + 2x + 1", "2x + 1", "x² + x + 1"), 1, "حسب المتطابقة: x² + 2(x)(1) + 1².")
            ),
            matchPairs = listOf(
                MatchPair("m5_p1", "k(a + b)", "ka + kb", true),
                MatchPair("m5_p2", "النشر", "جداء ← مجموع"),
                MatchPair("m5_p3", "التعميل", "مجموع ← جداء"),
                MatchPair("m5_p4", "x + x + x", "3x", true)
            ),
            flashcards = listOf(
                FlashcardItem("m5_f1", "Développer", "النشر: تحويل الجداء إلى مجموع أو فرق.", true),
                FlashcardItem("m5_f2", "Factoriser", "التعميل: تحويل المجموع إلى جداء.", true),
                FlashcardItem("m5_f3", "(a - b)²", "a² - 2ab + b²", true),
                FlashcardItem("m5_f4", "تبسيط الحدود المتشابهة", "نجمع معاملات الحرف نفسه فقط.")
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m5_z1", "تحويل مجموع أو فرق إلى جداء يسمى ________.", PuzzleMode.FILL_BLANK, listOf("التعميل", "النشر", "الاختزال", "القسمة"), listOf(0), "التعميل هو إخراج العامل المشترك لتحويل المجموع إلى جداء."),
                SequenceOrBlankItem("m5_z2", "رتب خطوات تعميل 10x + 15:", PuzzleMode.ORDER_STEPS, listOf("كتابة النتيجة: 5(2x + 3)", "إيجاد القاسم المشترك 5", "كتابة 5×2x + 5×3"), listOf(1, 2, 0), "نجد العامل المشترك أولاً ثم نبرزه ثم نضعه خارج الأقواس.")
            )
        ),
        Lesson(
            id = "math_6",
            subjectId = "math",
            semester = 2,
            orderIndex = 2,
            title = "المعادلات من الدرجة الأولى",
            subtitle = "إيجاد قيمة المجهول x وحل المسائل",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "المعادلة هي متساوية تحتوي على مجهول x نبحث عن قيمته.",
                "عند نقل حد من طرف إلى آخر نغير إشارته.",
                "لحل ax = b (مع a ≠ 0) نقسم الطرفين على a فنحصل على x = b/a."
            ),
            rules = listOf(
                RuleBox("الجمع والطرح", "x + a = b  ⇒  x = b - a", true),
                RuleBox("الضرب والقسمة", "ax = b  ⇒  x = b / a  (a ≠ 0)", true)
            ),
            examples = listOf(
                ExampleBox("حل: 2x - 3 = 7", "2x = 7 + 3 ⇒ 2x = 10 ⇒ x = 5", true),
                ExampleBox("حل: 3x + 4 = x + 10", "3x - x = 10 - 4 ⇒ 2x = 6 ⇒ x = 3", true)
            ),
            keyTerms = listOf(
                KeyTerm("معادلة", "Équation", "متساوية تضم مجهولاً أو أكثر."),
                KeyTerm("حل المعادلة", "Solution", "القيمة التي تجعل المتساوية صحيحة."),
                KeyTerm("مجهول", "Inconnue", "الحرف المطلوب إيجاد قيمته (غالباً x).")
            ),
            commonMistake = "عند نقل +4 إلى الطرف الآخر تصبح -4، وليس +4!",
            exercises = listOf(
                ExerciseItem("m6_e1", "حل المعادلة: x + 6 = 14", "انقل +6 إلى الطرف الآخر.", listOf("x = 20", "x = 8", "x = -8", "x = 6"), 1, "x = 14 - 6 = 8."),
                ExerciseItem("m6_e2", "حل المعادلة: 4x = 28", "اقسم الطرفين على 4.", listOf("x = 7", "x = 24", "x = 32", "x = 6"), 0, "x = 28 / 4 = 7."),
                ExerciseItem("m6_e3", "حل المعادلة: 3x - 2 = 10", "أضف 2 ثم اقسم على 3.", listOf("x = 4", "x = 8/3", "x = 3", "x = 6"), 0, "3x = 12 ⇒ x = 4.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m6_q1", "إذا كان x - 5 = 9 فإن x =", listOf("4", "14", "-4", "45"), 1, "x = 9 + 5 = 14."),
                QuizQuestion("m6_q2", "حل 5x = -15 هو:", listOf("3", "-3", "-10", "10"), 1, "x = -15 ÷ 5 = -3."),
                QuizQuestion("m6_q3", "هل x = 2 حل لـ 3x + 1 = 7 ؟", listOf("نعم", "لا", "غير محدد", "أحياناً"), 0, "3(2) + 1 = 6 + 1 = 7 صحيح."),
                QuizQuestion("m6_q4", "عند نقل -7 للطرف الآخر تصبح:", listOf("-7", "+7", "÷7", "×7"), 1, "تغيير الطرف يغير الإشارة.")
            ),
            matchPairs = listOf(
                MatchPair("m6_p1", "x + 3 = 10", "x = 7", true),
                MatchPair("m6_p2", "2x = 18", "x = 9", true),
                MatchPair("m6_p3", "x - 4 = 4", "x = 8", true),
                MatchPair("m6_p4", "3x = 0", "x = 0", true)
            ),
            flashcards = listOf(
                FlashcardItem("m6_f1", "القاعدة الذهبية للمعادلات", "كل ما تفعله بطرف يجب فعله بالطرف الآخر."),
                FlashcardItem("m6_f2", "التحقق من الحل", "نعوّض قيمة x في المعادلة الأصلية."),
                FlashcardItem("m6_f3", "x / 3 = 4", "x = 3 × 4 = 12", true),
                FlashcardItem("m6_f4", "Équation", "معادلة من الدرجة الأولى بمجهول واحد.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m6_z1", "عند نقل عدد مضاف من طرف إلى آخر في المعادلة، ________ إشارته.", PuzzleMode.FILL_BLANK, listOf("نغيّر", "نترك", "نضاعف", "نربع"), listOf(0), "نغيّر الجمع إلى طرح والطرح إلى جمع."),
                SequenceOrBlankItem("m6_z2", "رتب خطوات حل مسألة بمعادلة:", PuzzleMode.ORDER_STEPS, listOf("التحقق من النتيجة والعودة للمسألة", "اختيار المجهول x", "صياغة المعادلة وحلها"), listOf(1, 2, 0), "اختيار المجهول ← صياغة وحل المعادلة ← التحقق.")
            )
        ),
        Lesson(
            id = "math_7",
            subjectId = "math",
            semester = 2,
            orderIndex = 3,
            title = "المثلث القائم: فيثاغورس وجيب التمام",
            subtitle = "حساب الأطوال والزوايا في المثلث القائم",
            estimatedMinutes = 14,
            summaryPoints = listOf(
                "في مثلث قائم الزاوية، الوتر هو أطول ضلع ويقابل الزاوية القائمة.",
                "مبرهنة فيثاغورس: مربع طول الوتر يساوي مجموع مربعي طولي الضلعين الآخرين.",
                "جيب تمام زاوية حادة (cos) هو نسبة الضلع المحاذي على الوتر (دائماً بين 0 و 1)."
            ),
            rules = listOf(
                RuleBox("مبرهنة فيثاغورس (ABC قائم في A)", "BC² = AB² + AC²", true),
                RuleBox("جيب تمام زاوية حادة", "cos(B) = الضلع المحاذي / الوتر = AB / BC", true)
            ),
            examples = listOf(
                ExampleBox("AB = 3 cm و AC = 4 cm، احسب BC", "BC² = 3² + 4² = 9 + 16 = 25 ⇒ BC = 5 cm", true),
                ExampleBox("إذا كان AB = 3 و BC = 5 فاحسب cos(B)", "cos(B) = 3 / 5 = 0.6", true)
            ),
            keyTerms = listOf(
                KeyTerm("وتر", "Hypoténuse", "أطول ضلع في المثلث القائم، مقابل للزاوية 90°."),
                KeyTerm("جيب التمام", "Cosinus", "نسبة الضلع المحاذي للزاوية على الوتر."),
                KeyTerm("مربع طول", "Carré", "حاصل ضرب الطول في نفسه.")
            ),
            commonMistake = "مبرهنة فيثاغورس لا تطبق إلا على المثلث القائم الزاوية، وقيمة cos زاوية حادة لا تتجاوز 1 أبداً!",
            exercises = listOf(
                ExerciseItem("m7_e1", "في مثلث قائم، ضلعا الزاوية القائمة 6 و 8، كم طول الوتر؟", "6² + 8² = 36 + 64 = 100.", listOf("10", "14", "12", "9"), 0, "BC² = 100 ⇒ BC = 10."),
                ExerciseItem("m7_e2", "أي قيمة يمكن أن تكون جيب تمام (cos) لزاوية حادة؟", "يجب أن تكون محصورة بين 0 و 1.", listOf("1.5", "0.7", "-0.4", "2"), 1, "دائماً 0 < cos(α) < 1."),
                ExerciseItem("m7_e3", "أطول ضلع في المثلث القائم يسمى:", "يقابل الزاوية القائمة.", listOf("الوتر", "المحاذي", "المقابل", "الارتفاع"), 0, "الوتر (Hypoténuse) هو أطول أضلاع المثلث القائم.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m7_q1", "إذا كان ABC قائماً في B، ما هو الوتر؟", listOf("[AB]", "[BC]", "[AC]", "غير موجود"), 2, "الضلع المقابل للزاوية B هو [AC]."),
                QuizQuestion("m7_q2", "في مثلث قائم 3-4-5، طول الوتر هو:", listOf("3", "4", "5", "7"), 2, "لأن 5² = 3² + 4²."),
                QuizQuestion("m7_q3", "cos(α) = ؟", listOf("المحاذي / الوتر", "الوتر / المحاذي", "الوتر × المحاذي", "المقابل + الوتر"), 0, "نسبة الضلع المحاذي على طول الوتر."),
                QuizQuestion("m7_q4", "محيط مثلث أضلاعه 3 و 4 و 5 هو:", listOf("12", "6", "60", "20"), 0, "3 + 4 + 5 = 12.")
            ),
            matchPairs = listOf(
                MatchPair("m7_p1", "الوتر", "أطول ضلع مقابل لـ 90°"),
                MatchPair("m7_p2", "cos(α)", "المحاذي / الوتر", true),
                MatchPair("m7_p3", "3² + 4²", "5² = 25", true),
                MatchPair("m7_p4", "شرط فيثاغورس", "مثلث قائم الزاوية")
            ),
            flashcards = listOf(
                FlashcardItem("m7_f1", "Théorème de Pythagore", "في مثلث قائم: الوتر² = الضلع₁² + الضلع₂²", true),
                FlashcardItem("m7_f2", "حصر cos زاوية حادة", "0 < cos(α) < 1 دائماً."),
                FlashcardItem("m7_f3", "المثلث 3 - 4 - 5", "أشهر مثلث قائم الزاوية."),
                FlashcardItem("m7_f4", "Hypoténuse", "الوتر.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m7_z1", "في المثلث القائم، مربع ________ يساوي مجموع مربعي الضلعين الآخرين.", PuzzleMode.FILL_BLANK, listOf("الوتر", "المحيط", "الزاوية", "المتوسط"), listOf(0), "هذا هو نص مبرهنة فيثاغورس المباشرة."),
                SequenceOrBlankItem("m7_z2", "رتب خطوات حساب الوتر BC إذا كان AB=6 و AC=8:", PuzzleMode.ORDER_STEPS, listOf("إيجاد BC = 10", "كتابة BC² = AB² + AC²", "حساب BC² = 36 + 64 = 100"), listOf(1, 2, 0), "نكتب القاعدة، ثم نعوّض ونجمع، ثم نأخذ الجذر.")
            )
        ),
        Lesson(
            id = "math_8",
            subjectId = "math",
            semester = 2,
            orderIndex = 4,
            title = "التناسبية والإحصاء",
            subtitle = "النسبة المئوية، السلم، الحصيص والمعدل الحسابي",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "يكون الجدول جدول تناسبية إذا كان حاصل قسمة كل قيمة من السطر الثاني على نظيرتها في السطر الأول ثابتاً.",
                "السلم هو المسافة على التصميم مقسومة على المسافة الحقيقية بنفس الوحدة.",
                "المعدل الحسابي يُحسب بقسمة مجموع القيم (مضروبة في حصيصاتها) على الحصيص الإجمالي."
            ),
            rules = listOf(
                RuleBox("السلم", "e = المسافة على التصميم / المسافة الحقيقية", true),
                RuleBox("التردد", "f = الحصيص / الحصيص الإجمالي", true),
                RuleBox("المعدل الحسابي", "M = Σ(xᵢ × nᵢ) / N", true)
            ),
            examples = listOf(
                ExampleBox("احسب معدل النقط: 10، 12، 14", "(10 + 12 + 14) ÷ 3 = 36 ÷ 3 = 12", true),
                ExampleBox("25% من 200 درهم", "200 × (25/100) = 50 درهم", true)
            ),
            keyTerms = listOf(
                KeyTerm("الحصيص", "Effectif", "عدد تكرار قيمة معينة."),
                KeyTerm("التردد", "Fréquence", "نسبة الحصيص من الحصيص الإجمالي."),
                KeyTerm("معامل التناسب", "Coeff. de proportionnalité", "العدد الثابت الذي نضرب فيه للانتقال بين سطري الجدول.")
            ),
            commonMistake = "في حساب السلم، يجب توحيد وحدة القياس (كلاهما بالسنتيمتر مثلاً) قبل القسمة!",
            exercises = listOf(
                ExerciseItem("m8_e1", "ما هي 20% من 150 ؟", "20% = 20/100 = 0.2.", listOf("20", "30", "35", "25"), 1, "150 × 20 ÷ 100 = 30."),
                ExerciseItem("m8_e2", "مجموع الترددات في أي متسلسلة إحصائية يساوي:", "هو الكل.", listOf("10", "1", "0", "100 فقط"), 1, "مجموع الترددات يساوي دائماً 1 (أو 100%)."),
                ExerciseItem("m8_e3", "معدل الأعداد 8 و 12 و 16 هو:", "اجمع واقسم على 3.", listOf("10", "12", "14", "13"), 1, "(8 + 12 + 16) ÷ 3 = 36 ÷ 3 = 12.")
            ),
            quizQuestions = listOf(
                QuizQuestion("m8_q1", "إذا كان 50% من عدد هو 40، فما هو العدد؟", listOf("20", "60", "80", "100"), 2, "50% هو النصف إذن العدد هو 40 × 2 = 80."),
                QuizQuestion("m8_q2", "الحصيص الإجمالي هو:", listOf("أكبر قيمة", "مجموع جميع الحصيصات", "الوسيط", "الفرق بين قيمتين"), 1, "مجموع عدد جميع أفراد الساكنة الإحصائية."),
                QuizQuestion("m8_q3", "السلم 1/100 يعني أن 1 cm على الرسم يمثل:", listOf("1 m حقيقياً", "100 m", "10 cm", "1 km"), 0, "100 cm = 1 m."),
                QuizQuestion("m8_q4", "التردد يكون دائماً:", listOf("أكبر من 1", "بين 0 و 1", "سالباً", "يساوي 0"), 1, "لأن الحصيص أصغر أو يساوي الحصيص الإجمالي.")
            ),
            matchPairs = listOf(
                MatchPair("m8_p1", "مجموع الترددات", "1"),
                MatchPair("m8_p2", "50%", "النصف (1/2)"),
                MatchPair("m8_p3", "25%", "الربع (1/4)"),
                MatchPair("m8_p4", "100 cm", "1 m", true)
            ),
            flashcards = listOf(
                FlashcardItem("m8_f1", "Effectif", "الحصيص: عدد مرات ظهور الميزة.", true),
                FlashcardItem("m8_f2", "Moyenne", "المعدل الحسابي: مجموع القيم مقسوم على عددها.", true),
                FlashcardItem("m8_f3", "الرابع المتناسب", "في a/b = c/x فإن x = (b × c) / a."),
                FlashcardItem("m8_f4", "شرط حساب السلم", "توحيد وحدة الطولين قبل القسمة.")
            ),
            puzzles = listOf(
                SequenceOrBlankItem("m8_z1", "مجموع ________ في كل متسلسلة إحصائية يساوي 1.", PuzzleMode.FILL_BLANK, listOf("الترددات", "المعدلات", "الأسماء", "المسافات"), listOf(0), "مجموع الترددات يساوي 1 ومجموع النسب المئوية يساوي 100%."),
                SequenceOrBlankItem("m8_z2", "رتب خطوات حساب المعدل الحسابي:", PuzzleMode.ORDER_STEPS, listOf("القسمة على الحصيص الإجمالي", "جمع نتائج الضرب كلها", "ضرب كل قيمة في حصيصها"), listOf(2, 1, 0), "نضرب كل قيمة في حصيصها، نجمعها، ثم نقسم على المجموع.")
            )
        )
    )
}
