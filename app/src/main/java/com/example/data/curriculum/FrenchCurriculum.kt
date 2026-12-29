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

object FrenchCurriculum {
    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "fr_1",
            subjectId = "french",
            semester = 1,
            orderIndex = 1,
            title = "النص السردي (Le texte narratif)",
            subtitle = "الخطاطة السردية وعناصر القصة الأساسية",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "النص السردي يحكي قصة حقيقية أو خيالية تضم شخصيات وأحداثاً في زمان ومكان محددين.",
                "تمر القصة بـ 5 مراحل تسمى الخطاطة السردية (Schéma narratif).",
                "في البداية نجد الوضع الهادئ ثم يطرأ عنصر مغير يطلق سلسلة الأحداث."
            ),
            rules = listOf(
                RuleBox("مراحل الخطاطة السردية", "1. Situation initiale  2. Élément perturbateur  3. Péripéties  4. Dénouement  5. Situation finale", true),
                RuleBox("أدوات مؤشرة", "Un jour, soudain, tout à coup, enfin, finalement", true)
            ),
            examples = listOf(
                ExampleBox("Il était une fois un berger...", "وضعية البداية (Situation initiale) تُقدّم الشخصية والمكان والزمان.", true),
                ExampleBox("Soudain, un loup apparut.", "العنصر المغير (Élément perturbateur).", true)
            ),
            keyTerms = listOf(
                KeyTerm("راوٍ", "Narrateur", "الشخص الذي يحكي القصة."),
                KeyTerm("عنصر مغير", "Élément perturbateur", "الحدث المفاجئ الذي يكسر هدوء البداية."),
                KeyTerm("العقدة / الأحداث", "Péripéties", "مجموعة الأفعال والمغامرات لحل المشكل.")
            ),
            commonMistake = "لا تخلط بين الكاتب (Auteur — الشخص الحقيقي) والراوي (Narrateur — الصوت الذي يحكي داخل النص)!",
            exercises = listOf(
                ExerciseItem("f1_e1", "أي عبارة تناسب العنصر المغير؟", "تدل على المفاجأة.", listOf("Il était une fois", "Soudain, tout à coup", "Enfin, ils vécurent heureux", "Autrefois"), 1, "Soudain / tout à coup تقدمان حدثاً مفاجئاً."),
                ExerciseItem("f1_e2", "في أي مرحلة يُقدَّم المكان والزمان والشخصيات؟", "أول خطوة.", listOf("Dénouement", "Situation initiale", "Péripéties", "Situation finale"), 1, "الوضع الأولي (Situation initiale)."),
                ExerciseItem("f1_e3", "نهاية القصة وتوازنها الجديد يسميان:", "المرحلة الخامسة.", listOf("Situation finale", "Narrateur", "Élément perturbateur", "Décor"), 0, "Situation finale.")
            ),
            quizQuestions = listOf(
                QuizQuestion("f1_q1", "كم عدد مراحل الخطاطة السردية؟", listOf("3", "5", "7", "2"), 1, "خمس مراحل أساسية."),
                QuizQuestion("f1_q2", "الشخص الذي يروي الأحداث داخل القصة:", listOf("Le narrateur", "Le lecteur", "L'éditeur", "Le titre"), 0, "Le narrateur."),
                QuizQuestion("f1_q3", "«Enfin» تستعمل غالباً في:", listOf("بداية القصة", "نهاية القصة", "العنصر المغير", "الحوار"), 1, "تدل على الخاتمة أو الحل."),
                QuizQuestion("f1_q4", "كلمة (Péripéties) تعني:", listOf("الأحداث والمغامرات", "العنوان", "الشخصية", "الزمن"), 0, "الأفعال المتتالية خلال القصة.")
            ),
            matchPairs = listOf(
                MatchPair("f1_m1", "Situation initiale", "وضعية البداية الهادئة", true),
                MatchPair("f1_m2", "Soudain", "مؤشر العنصر المغير", true),
                MatchPair("f1_m3", "Dénouement", "حل العقدة", true),
                MatchPair("f1_m4", "Narrateur", "الراوي", true)
            ),
            flashcards = listOf(
                FlashcardItem("f1_f1", "Situation initiale", "تقديم الشخصيات والزمان والمكان في هدوء.", true),
                FlashcardItem("f1_f2", "Élément perturbateur", "الحدث المفاجئ الذي يبدأ المشكل.", true),
                FlashcardItem("f1_f3", "Auteur ≠ Narrateur", "الكاتب حقيقي، الراوي صوت داخل النص.", true),
                FlashcardItem("f1_f4", "Dénouement", "لحظة حل المشكل قبل الوضعية النهائية.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f1_z1", "يسمى الحدث المفاجئ الذي يكسر هدوء البداية ________.", PuzzleMode.FILL_BLANK, listOf("Élément perturbateur", "Situation finale", "Dénouement", "Titre"), listOf(0), "Soudain, tout à coup تفتتح العنصر المغير."),
                SequenceOrBlankItem("f1_z2", "رتب مراحل الخطاطة السردية:", PuzzleMode.ORDER_STEPS, listOf("Péripéties", "Situation initiale", "Situation finale", "Élément perturbateur"), listOf(1, 3, 0, 2), "البداية ← العنصر المغير ← الأحداث ← النهاية.")
            )
        ),
        Lesson(
            id = "fr_2",
            subjectId = "french",
            semester = 1,
            orderIndex = 2,
            title = "أزمنة السرد (Imparfait / Passé simple)",
            subtitle = "متى نستعمل كل زمن في القصة والتصريف الأساسي",
            estimatedMinutes = 13,
            summaryPoints = listOf(
                "في النص السردي بالماضي نستعمل زمنين رئيسيين: L'imparfait و Le passé simple.",
                "يُستعمل Imparfait للوصف، العادة، والأفعال الطويلة المستمرة في الخلفية.",
                "يُستعمل Passé simple للأفعال المفاجئة، القصيرة، والمتتابعة التي تقدم القصة."
            ),
            rules = listOf(
                RuleBox("نهايات Imparfait", "-ais, -ais, -ait, -ions, -iez, -aient", true),
                RuleBox("نهايات Passé simple (1er gr.)", "-ai, -as, -a, -âmes, -âtes, -èrent", true)
            ),
            examples = listOf(
                ExampleBox("Il marchait quand il tomba.", "marchait (Imparfait = مستمر) • tomba (Passé simple = مفاجئ).", true),
                ExampleBox("Le soleil brillait et les oiseaux chantaient.", "وصف هادئ في الماضي ← Imparfait.", true)
            ),
            keyTerms = listOf(
                KeyTerm("فعل وصفي / مستمر", "Imparfait", "يصف المكان والشخصيات والأعمال المتكررة."),
                KeyTerm("فعل مفاجئ", "Passé simple", "يعبر عن حدث قصير ومتسلسل في القصة."),
                KeyTerm("زمن القصة", "Temps du récit", "الأزمنة المستخدمة لسرد الأحداث الماضية.")
            ),
            commonMistake = "انتبه: نهايات Imparfait هي نفسها لجميع المجموعات الثلاث من الأفعال!",
            exercises = listOf(
                ExerciseItem("f2_e1", "اختر الزمن المناسب للوصف: «La nuit ____ (être) calme.»", "الوصف يأخذ Imparfait.", listOf("fut", "était", "sera", "est"), 1, "était (Imparfait) لوصف الجو الهادئ."),
                ExerciseItem("f2_e2", "بعد «Soudain» نستعمل غالباً:", "فعل مفاجئ.", listOf("Imparfait", "Passé simple", "Futur", "Présent"), 1, "Passé simple يعبر عن الحدث المفاجئ."),
                ExerciseItem("f2_e3", "نهاية الفعل مع (nous) في Imparfait هي:", "موحدة في كل الأفعال.", listOf("-ons", "-ions", "-âmes", "-ez"), 1, "مثال: nous parlions / nous finissions.")
            ),
            quizQuestions = listOf(
                QuizQuestion("f2_q1", "أي جملة في زمن Imparfait؟", listOf("Il partit", "Il parlait", "Il parla", "Il parlera"), 1, "النهاية -ait مميزة لـ Imparfait."),
                QuizQuestion("f2_q2", "يُستعمل Passé simple لـ:", listOf("الأفعال المتتابعة والمفاجئة", "الوصف الطويل", "العادة", "المستقبل"), 0, "يدفع القصة للأمام."),
                QuizQuestion("f2_q3", "«Soudain, la porte s'ouvrit.» الفعل هنا في:", listOf("Imparfait", "Passé simple", "Présent", "Futur"), 1, "s'ouvrit فعل مفاجئ في Passé simple."),
                QuizQuestion("f2_q4", "نهاية «ils» في Passé simple للفعل parler:", listOf("-aient", "-èrent", "-ont", "-iront"), 1, "ils parlèrent.")
            ),
            matchPairs = listOf(
                MatchPair("f2_m1", "وصف وحالة هادئة", "Imparfait"),
                MatchPair("f2_m2", "فعل مفاجئ ومتتابع", "Passé simple"),
                MatchPair("f2_m3", "je march___ (imparfait)", "-ais", true),
                MatchPair("f2_m4", "il march___ (passé simple)", "-a", true)
            ),
            flashcards = listOf(
                FlashcardItem("f2_f1", "Imparfait (الاستعمال)", "الوصف، العادة، الفعل الطويل في الخلفية.", true),
                FlashcardItem("f2_f2", "Passé simple (الاستعمال)", "الأحداث المفاجئة والقصيرة والمتتابعة.", true),
                FlashcardItem("f2_f3", "Terminaisons Imparfait", "-ais, -ais, -ait, -ions, -iez, -aient", true),
                FlashcardItem("f2_f4", "Terminaisons P.S (ER)", "-ai, -as, -a, -âmes, -âtes, -èrent", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f2_z1", "نستعمل زمن ________ لوصف الشخصيات والمكان والعادات في الماضي.", PuzzleMode.FILL_BLANK, listOf("Imparfait", "Passé simple", "Impératif", "Futur"), listOf(0), "Imparfait هو زمن الوصف والمدة."),
                SequenceOrBlankItem("f2_z2", "رتب الجملة التي تجمع الزمنين معاً:", PuzzleMode.ORDER_STEPS, listOf("quand il entendit un bruit.", "Il dormait tranquillement", "Soudain, il se leva."), listOf(1, 0, 2), "فعل مستمر ← مقاطعة مفاجئة ← فعل متتابع.")
            )
        ),
        Lesson(
            id = "fr_3",
            subjectId = "french",
            semester = 1,
            orderIndex = 3,
            title = "أنواع الجمل (Les types de phrases)",
            subtitle = "الإخبارية، الاستفهامية، الأمرية والتعجبية",
            estimatedMinutes = 10,
            summaryPoints = listOf(
                "توجد أربعة أنواع رئيسية للجمل في الفرنسية: déclarative, interrogative, impérative, exclamative.",
                "تُعرف كل جملة من خلال هدفها وعلامة الترقيم في نهايتها.",
                "يمكن أن تكون كل جملة في صيغة الإثبات (affirmative) أو النفي (négative)."
            ),
            rules = listOf(
                RuleBox("الأنواع الأربعة", "Déclarative (.)  |  Interrogative (?)  |  Impérative (. / !)  |  Exclamative (!)", true),
                RuleBox("صيغة النفي", "ne ... pas   |   ne ... jamais   |   ne ... plus", true)
            ),
            examples = listOf(
                ExampleBox("Quelle belle journée !", "Phrase exclamative (تعجبية).", true),
                ExampleBox("Ferme la porte.", "Phrase impérative (أمرية بدون فاعل ظاهر).", true)
            ),
            keyTerms = listOf(
                KeyTerm("جملة إخبارية", "Déclarative", "تُقدّم معلومة وتنتهي بنقطة."),
                KeyTerm("جملة استفهامية", "Interrogative", "تطرح سؤالاً وتنتهي بـ ?."),
                KeyTerm("جملة أمرية", "Impérative", "تعبر عن أمر أو نصيحة أو منع.")
            ),
            commonMistake = "الجملة الأمرية ليس فيها فاعل ظاهر (Sujet) وتنتهي بنقطة أو علامة تعجب!",
            exercises = listOf(
                ExerciseItem("f3_e1", "ما نوع الجملة: «Où habites-tu ?»", "تنتهي بـ ?", listOf("Déclarative", "Interrogative", "Impérative", "Exclamative"), 1, "تطرح سؤالاً فهي استفهامية."),
                ExerciseItem("f3_e2", "«Ne parle pas !» صيغتها:", "تحتوي على ne ... pas.", listOf("Affirmative", "Négative", "Interrogative", "Passive"), 1, "وجود ne ... pas يعني أنها منفية."),
                ExerciseItem("f3_e3", "«Comme il est gentil !» نوعها:", "تعبر عن شعور.", listOf("Exclamative", "Interrogative", "Impérative", "Déclarative"), 0, "تبدأ بـ Comme وتنتهي بـ !.")
            ),
            quizQuestions = listOf(
                QuizQuestion("f3_q1", "الجملة التي تعطي معلومة تسمى:", listOf("Déclarative", "Interrogative", "Impérative", "Exclamative"), 0, "Déclarative تنتهي بنقطة."),
                QuizQuestion("f3_q2", "«Écoutez bien.» نوعها:", listOf("Impérative", "Interrogative", "Exclamative", "Négative"), 0, "أمر موجه بدون فاعل."),
                QuizQuestion("f3_q3", "لتحويل الجملة إلى النفي نستعمل:", listOf("et ... ou", "ne ... pas", "si ... mais", "car ... donc"), 1, "ne...pas تحيط بالفعل."),
                QuizQuestion("f3_q4", "علامة نهاية الجملة الاستفهامية:", listOf(".", "?", "!", ","), 1, "Point d'interrogation (?).")
            ),
            matchPairs = listOf(
                MatchPair("f3_m1", "Déclarative", "تقديم معلومة (.)", true),
                MatchPair("f3_m2", "Interrogative", "طرح سؤال (?)", true),
                MatchPair("f3_m3", "Impérative", "أمر أو نصيحة", true),
                MatchPair("f3_m4", "Exclamative", "شعور وتعجب (!)", true)
            ),
            flashcards = listOf(
                FlashcardItem("f3_f1", "Est-ce que... ?", "صيغة لطرح سؤال مغلق (نعم/لا).", true),
                FlashcardItem("f3_f2", "Forme négative", "ne + verbe + pas (أو jamais / plus).", true),
                FlashcardItem("f3_f3", "Phrase impérative", "فعل مصرف بدون فاعل ظاهر.", true),
                FlashcardItem("f3_f4", "Quel / Quelle ... !", "تستعمل في الجمل التعجبية.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f3_z1", "الجملة التي تعبر عن أمر أو نصيحة بدون فاعل ظاهر تسمى ________.", PuzzleMode.FILL_BLANK, listOf("Impérative", "Déclarative", "Interrogative", "Exclamative"), listOf(0), "Impérative تعطي أمراً أو نصيحة."),
                SequenceOrBlankItem("f3_z2", "رتب الكلمات للحصول على جملة استفهامية:", PuzzleMode.ORDER_STEPS, listOf("tu ?", "Est-ce que", "viens"), listOf(1, 2, 0), "Est-ce que tu viens ?")
            )
        ),
        Lesson(
            id = "fr_4",
            subjectId = "french",
            semester = 2,
            orderIndex = 1,
            title = "المسرح والحوار (Le théâtre)",
            subtitle = "الريبليك، الإرشادات المسرحية وبنية المسرحية",
            estimatedMinutes = 11,
            summaryPoints = listOf(
                "النص المسرحي يُكتب لكي يُمثَّل على الخشبة ويتكون أساساً من حوارات (Répliques).",
                "تسمى الإرشادات المكتوبة بخط مائل (حركة، صوت، ديكور) بـ Didascalies.",
                "تنقسم المسرحية إلى فصول (Actes) وكل فصل ينقسم إلى مشاهد (Scènes)."
            ),
            rules = listOf(
                RuleBox("بنية المسرحية", "Acte (فصل)  >  Scène (مشهد)  >  Réplique (حوار)", true),
                RuleBox("الـ Didascalies", "إرشادات الكاتب للممثلين (لا تُقرأ بصوت عالٍ فوق الخشبة)")
            ),
            examples = ExampleBox("KARIM (en souriant) : Bonjour !", "KARIM = المتكلم • (en souriant) = didascalie • Bonjour ! = réplique.", true).let { listOf(it) },
            keyTerms = listOf(
                KeyTerm("حوار مسرحي", "Réplique", "الكلام الذي يقوله الممثل فوق الخشبة."),
                KeyTerm("إرشاد مسرحي", "Didascalie", "توجيهات الحركة والمشاعر والديكور."),
                KeyTerm("مونولوج", "Monologue", "حديث شخصية واحدة مع نفسها بصوت مرتفع.")
            ),
            commonMistake = "الـ Didascalies لا ينطق بها الممثل بل ينفذها بحركته وتعابير وجهه!",
            exercises = listOf(
                ExerciseItem("f4_e1", "ما اسم التوجيه المكتوب بين قوسين مثل (en colère)؟", "يصف كيف يتكلم الممثل.", listOf("Réplique", "Didascalie", "Acte", "Scène"), 1, "تسمى didascalie."),
                ExerciseItem("f4_e2", "عندما تتكلم شخصية وحدها على المسرح يسمى:", "كلمة تعني واحد.", listOf("Dialogue", "Monologue", "Acte", "Titre"), 1, "Monologue."),
                ExerciseItem("f4_e3", "ينقسم كل فصل (Acte) إلى:", "يتغير بدخول أو خروج شخصية.", listOf("Scènes", "Chapitres", "Vers", "Lignes"), 0, "Scènes (مشاهد).")
            ),
            quizQuestions = listOf(
                QuizQuestion("f4_q1", "علامة تغيير المشهد (Scène) في المسرح غالباً:", listOf("دخول أو خروج شخصية", "إغلاق الكتاب", "نهاية القصة", "الترقيم"), 0, "تغير وجود الشخصيات يصنع مشهداً جديداً."),
                QuizQuestion("f4_q2", "الكلام المتبادل بين شخصيتين:", listOf("Un dialogue", "Une description", "Une lettre", "Un poème"), 0, "Dialogue."),
                QuizQuestion("f4_q3", "هل تُقرأ الـ Didascalies بصوت عالٍ؟", listOf("نعم دائماً", "لا، تُنفَّذ فقط", "أحياناً", "في البداية فقط"), 1, "هي توجيهات للممثل والمخرج."),
                QuizQuestion("f4_q4", "كلام قصير يقوله ممثل لنفسه ولا يسمعه الآخرون:", listOf("Aparté", "Acte", "Didascalie", "Titre"), 0, "Aparté.")
            ),
            matchPairs = listOf(
                MatchPair("f4_m1", "Réplique", "كلام الممثل", true),
                MatchPair("f4_m2", "Didascalie", "إرشاد مسرحي", true),
                MatchPair("f4_m3", "Acte", "فصل مسرحي", true),
                MatchPair("f4_m4", "Monologue", "حديث فردي مع النفس", true)
            ),
            flashcards = listOf(
                FlashcardItem("f4_f1", "Didascalie", "إرشادات حول الصوت والحركة والديكور.", true),
                FlashcardItem("f4_f2", "Tirade", "رد طويل جداً لشخصية واحدة.", true),
                FlashcardItem("f4_f3", "Scène d'exposition", "المشهد الأول الذي يقدم القصة.", true),
                FlashcardItem("f4_f4", "Acte > Scène", "الفصل أكبر من المشهد.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f4_z1", "تسمى الإرشادات المسرحية المكتوبة بين قوسين وبخط مائل ________.", PuzzleMode.FILL_BLANK, listOf("Didascalies", "Répliques", "Actes", "Scènes"), listOf(0), "Didascalies توجه الممثلين."),
                SequenceOrBlankItem("f4_z2", "رتب مكونات المسرحية من الأكبر إلى الأصغر:", PuzzleMode.ORDER_STEPS, listOf("La réplique", "La pièce de théâtre", "La scène", "L'acte"), listOf(1, 3, 2, 0), "المسرحية ← الفصل ← المشهد ← الحوار.")
            )
        ),
        Lesson(
            id = "fr_5",
            subjectId = "french",
            semester = 2,
            orderIndex = 2,
            title = "المكملات الظرفية (Les C.C.)",
            subtitle = "CC de lieu, de temps, de manière et de cause",
            estimatedMinutes = 11,
            summaryPoints = listOf(
                "المكملات الظرفية (Compléments circonstanciels) تضيف معلومات حول ظروف الفعل.",
                "غالباً ما يمكن حذفها أو نقلها داخل الجملة دون إفساد المعنى الأساسي.",
                "نحدد نوعها بالسؤال: Où? (مكان)، Quand? (زمان)، Comment? (كيفية)، Pourquoi? (سبب)."
            ),
            rules = listOf(
                RuleBox("الأسئلة المفتاحية", "CCL: Où?  |  CCT: Quand?  |  CCM: Comment?  |  CCC: Pourquoi?", true)
            ),
            examples = listOf(
                ExampleBox("Chaque matin, il court dans le parc.", "Chaque matin (CCT) • dans le parc (CCL).", true),
                ExampleBox("Elle parle avec courage.", "avec courage = CCM (Comment?).", true)
            ),
            keyTerms = listOf(
                KeyTerm("ظرف مكان", "CCL", "يجيب عن سؤال Où ?."),
                KeyTerm("ظرف زمان", "CCT", "يجيب عن سؤال Quand ?."),
                KeyTerm("ظرف كيفية", "CCM", "يجيب عن سؤال Comment ?.")
            ),
            commonMistake = "المكمل الظرفي قابل للنقل والحذف، عكس المفعول به المباشر (COD)!",
            exercises = listOf(
                ExerciseItem("f5_e1", "في «Il lit dans la bibliothèque.» نوع المكمل:", "يجيب عن Où?", listOf("CCT", "CCL", "CCM", "CCC"), 1, "dans la bibliothèque يدل على مكان (CCL)."),
                ExerciseItem("f5_e2", "في «Hier, il a plu.» الكلمة (Hier):", "تجيب عن Quand?", listOf("CCL", "CCT", "CCM", "COD"), 1, "Hier مكمل ظرفي للزمان (CCT)."),
                ExerciseItem("f5_e3", "«Il travaille lentement.» نوع (lentement):", "يجيب عن Comment?", listOf("CCM", "CCL", "CCT", "Sujet"), 0, "lentement ظرف كيفية (CCM).")
            ),
            quizQuestions = listOf(
                QuizQuestion("f5_q1", "السؤال المناسب لـ CC de temps:", listOf("Où ?", "Quand ?", "Comment ?", "Qui ?"), 1, "Quand? تعني متى."),
                QuizQuestion("f5_q2", "السؤال المناسب لـ CC de manière:", listOf("Comment ?", "Où ?", "Combien ?", "Quand ?"), 0, "Comment? تعني كيف."),
                QuizQuestion("f5_q3", "«Parce qu'il était malade» هو:", listOf("CC de cause", "CC de lieu", "CC de temps", "Sujet"), 0, "يبين السبب (Pourquoi?)."),
                QuizQuestion("f5_q4", "هل يمكن نقل CC داخل الجملة؟", listOf("نعم غالباً", "لا أبداً", "عند النفي فقط", "في السؤال فقط"), 0, "نستطيع وضعه في البداية أو النهاية.")
            ),
            matchPairs = listOf(
                MatchPair("f5_m1", "CCL (Lieu)", "Où ?", true),
                MatchPair("f5_m2", "CCT (Temps)", "Quand ?", true),
                MatchPair("f5_m3", "CCM (Manière)", "Comment ?", true),
                MatchPair("f5_m4", "CCC (Cause)", "Pourquoi ?", true)
            ),
            flashcards = listOf(
                FlashcardItem("f5_f1", "CCL", "Complément circonstanciel de lieu (Où ?).", true),
                FlashcardItem("f5_f2", "CCT", "Complément circonstanciel de temps (Quand ?).", true),
                FlashcardItem("f5_f3", "CCM", "Complément circonstanciel de manière (Comment ?).", true),
                FlashcardItem("f5_f4", "ميزة الـ C.C.", "قابل للحذف والنقل في الجملة.")
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f5_z1", "لتحديد المكمل الظرفي للمكان (CCL) نطرح السؤال ________.", PuzzleMode.FILL_BLANK, listOf("Où ?", "Quand ?", "Comment ?", "Qui ?"), listOf(0), "Où تعني أين."),
                SequenceOrBlankItem("f5_z2", "رتب عناصر الجملة «Demain, Sarah ira à Rabat.»:", PuzzleMode.ORDER_STEPS, listOf("à Rabat (CCL)", "Demain (CCT)", "Sarah ira (noyau)"), listOf(1, 2, 0), "CCT ← النواة ← CCL.")
            )
        ),
        Lesson(
            id = "fr_6",
            subjectId = "french",
            semester = 2,
            orderIndex = 3,
            title = "توافق اسم المفعول (Participe passé)",
            subtitle = "القاعدة مع المساعد être والمساعد avoir",
            estimatedMinutes = 12,
            summaryPoints = listOf(
                "مع المساعد (être)، يتوافق الـ participe passé في الجنس والعدد مع الفاعل (Sujet).",
                "مع المساعد (avoir)، لا يتوافق مع الفاعل أبداً.",
                "يتوافق مع (avoir) فقط إذا جاء المفعول به المباشر (COD) قبل الفعل."
            ),
            rules = listOf(
                RuleBox("مع être", "Elle est arrivée.  |  Ils sont partis.", true),
                RuleBox("مع avoir (عادي)", "Elle a mangé une pomme. (بدون توافق)", true)
            ),
            examples = listOf(
                ExampleBox("Les filles sont allées.", "allées (+es) لأن الفاعل جمع مؤنث مع être.", true),
                ExampleBox("Les pommes qu'elle a mangées.", "mangées (+es) لأن COD جاء قبل avoir.", true)
            ),
            keyTerms = listOf(
                KeyTerm("فعل مساعد", "Auxiliaire", "être أو avoir لتكوين الأزمنة المركبة."),
                KeyTerm("اسم المفعول", "Participe passé", "مثال: mangé, fini, parti."),
                KeyTerm("توافق", "Accord", "إضافة e للمؤنث و s للجمع.")
            ),
            commonMistake = "مع المساعد avoir لا نضيف e أو s لمجرد أن الفاعل مؤنث أو جمع: (Elles ont parlé) وليس parlées!",
            exercises = listOf(
                ExerciseItem("f6_e1", "اختر الشكل الصحيح: «Amina est ____ (aller) à l'école.»", "المساعد هو être و Amina مؤنث.", listOf("allé", "allée", "allés", "allées"), 1, "نضيف e للمؤنث المفرد: allée."),
                ExerciseItem("f6_e2", "اختر الشكل الصحيح: «Elles ont ____ (chanter).»", "المساعد avoir ولا يوجد COD قبل الفعل.", listOf("chanté", "chantée", "chantées", "chantés"), 0, "لا توافق مع الفاعل عند وجود avoir."),
                ExerciseItem("f6_e3", "«Les élèves sont ____ (partir).»", "être + جمع.", listOf("parti", "partie", "partis", "partit"), 2, "نضيف s للجمع: partis.")
            ),
            quizQuestions = listOf(
                QuizQuestion("f6_q1", "مع المساعد être، اسم المفعول يتوافق مع:", listOf("الفاعل (Sujet)", "لا يتوافق", "المكان", "الزمان"), 0, "في الجنس (e) والعدد (s)."),
                QuizQuestion("f6_q2", "«Elle a fini.» الصيغة صحيحة؟", listOf("نعم", "لا (finie)", "لا (finis)", "لا (finir)"), 0, "مع avoir بدون COD سابق لا يوجد توافق."),
                QuizQuestion("f6_q3", "علامة التأنيث والجمع هي:", listOf("s", "e", "es", "x"), 2, "e للمؤنث + s للجمع = es."),
                QuizQuestion("f6_q4", "«La lettre qu'il a écrit__»:", listOf("rien", "e", "s", "es"), 1, "COD (La lettre) جاء قبل avoir فهو مؤنث ← écrite.")
            ),
            matchPairs = listOf(
                MatchPair("f6_m1", "être + جمع مذكر", "+s", true),
                MatchPair("f6_m2", "être + مفرد مؤنث", "+e", true),
                MatchPair("f6_m3", "être + جمع مؤنث", "+es", true),
                MatchPair("f6_m4", "avoir + فاعل مؤنث فقط", "لا توافق", true)
            ),
            flashcards = listOf(
                FlashcardItem("f6_f1", "القاعدة مع être", "يتوافق مع الفاعل دائماً.", true),
                FlashcardItem("f6_f2", "القاعدة مع avoir", "لا يتوافق مع الفاعل، فقط مع COD إذا سبق الفعل.", true),
                FlashcardItem("f6_f3", "Elles sont revenues", "أضفنا es لأن الفاعل جمع مؤنث.", true),
                FlashcardItem("f6_f4", "Ils ont gagné", "بدون s لأن المساعد avoir.", true)
            ),
            puzzles = listOf(
                SequenceOrBlankItem("f6_z1", "مع المساعد ________ يتوافق اسم المفعول دائماً مع الفاعل في الجنس والعدد.", PuzzleMode.FILL_BLANK, listOf("être", "avoir", "aller", "faire"), listOf(0), "être يفرض التوافق مع الفاعل."),
                SequenceOrBlankItem("f6_z2", "رتب خطوات اختيار نهاية اسم المفعول:", PuzzleMode.ORDER_STEPS, listOf("إضافة العلامة المناسبة (e / s / es)", "تحديد المساعد (être أو avoir)", "التأكد من موقع الفاعل أو الـ COD"), listOf(1, 2, 0), "نحدد المساعد ← نفحص الفاعل/COD ← نضيف النهاية.")
            )
        )
    )
}
