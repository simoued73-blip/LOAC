package com.example.data.curriculum

import com.example.model.Subject

object SubjectsCatalog {
    val allSubjects: List<Subject> = listOf(
        Subject(
            id = "math",
            nameAr = "الرياضيات",
            nameFr = "Mathématiques",
            description = "الأعداد الجذرية، القوى، الهندسة، المعادلات وفيثاغورس",
            iconKey = "math"
        ),
        Subject(
            id = "physics",
            nameAr = "الفيزياء والكيمياء",
            nameFr = "Physique-Chimie",
            description = "الهواء، الذرات، الاحتراقات، الضوء والتيار المتناوب",
            iconKey = "physics"
        ),
        Subject(
            id = "svt",
            nameAr = "علوم الحياة والأرض",
            nameFr = "SVT",
            description = "تكتونية الصفائح، الزلازل، البراكين والتوالد",
            iconKey = "svt"
        ),
        Subject(
            id = "arabic",
            nameAr = "اللغة العربية",
            nameFr = "Langue Arabe",
            description = "الدرس اللغوي، الإعراب، المفاعيل والتوابع",
            iconKey = "arabic"
        ),
        Subject(
            id = "french",
            nameAr = "اللغة الفرنسية",
            nameFr = "Français",
            description = "Récit, dialogue, théâtre, temps et grammaire",
            iconKey = "french"
        ),
        Subject(
            id = "social",
            nameAr = "الاجتماعيات",
            nameFr = "Histoire-Géo",
            description = "الدول المغربية، الجغرافيا والدستور والمواطنة",
            iconKey = "social"
        ),
        Subject(
            id = "islamic",
            nameAr = "التربية الإسلامية",
            nameFr = "Éducation Islamique",
            description = "سورة الصف، السيرة، الصيام، الزكاة والقيم",
            iconKey = "islamic"
        )
    )
}
