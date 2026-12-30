package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.ChemistryContainerDark
import com.example.ui.theme.ChemistryContainerLight
import com.example.ui.theme.ChemistryDeep
import com.example.ui.theme.ChemistryGlow
import com.example.ui.theme.ChemistryPrimary
import com.example.ui.theme.MathsContainerDark
import com.example.ui.theme.MathsContainerLight
import com.example.ui.theme.MathsDeep
import com.example.ui.theme.MathsGlow
import com.example.ui.theme.MathsPrimary
import com.example.ui.theme.PhysicsContainerDark
import com.example.ui.theme.PhysicsContainerLight
import com.example.ui.theme.PhysicsDeep
import com.example.ui.theme.PhysicsGlow
import com.example.ui.theme.PhysicsPrimary

enum class SubjectId(
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val chapterCount: Int,
    @DrawableRes val heroRes: Int,
    val accentDark: Color,
    val accentLight: Color,
    val glow: Color,
    val containerDark: Color,
    val containerLight: Color,
    val contentDescription: String,
) {
    PHYSICS(
        title = "Physics",
        shortTitle = "Phy",
        subtitle = "Mechanics, Energy, Fluids & Waves",
        chapterCount = 22,
        heroRes = R.drawable.img_subject_physics,
        accentDark = PhysicsPrimary,
        accentLight = PhysicsDeep,
        glow = PhysicsGlow,
        containerDark = PhysicsContainerDark,
        containerLight = PhysicsContainerLight,
        contentDescription = "Physics wave, orbital, and force illustration",
    ),
    CHEMISTRY(
        title = "Chemistry",
        shortTitle = "Chem",
        subtitle = "Physical, Organic & Inorganic Core",
        chapterCount = 17,
        heroRes = R.drawable.img_subject_chemistry,
        accentDark = ChemistryPrimary,
        accentLight = ChemistryDeep,
        glow = ChemistryGlow,
        containerDark = ChemistryContainerDark,
        containerLight = ChemistryContainerLight,
        contentDescription = "Chemistry molecular structure and flask illustration",
    ),
    MATHEMATICS(
        title = "Mathematics",
        shortTitle = "Maths",
        subtitle = "Algebra, Conics, Trig & Calculus",
        chapterCount = 22,
        heroRes = R.drawable.img_subject_maths,
        accentDark = MathsPrimary,
        accentLight = MathsDeep,
        glow = MathsGlow,
        containerDark = MathsContainerDark,
        containerLight = MathsContainerLight,
        contentDescription = "Mathematics conic sections and geometry illustration",
    ),
}

enum class DifficultyLevel(val label: String) {
    FOUNDATION("Foundation"),
    MHT_CET("MHT-CET"),
    JEE_MAIN("JEE Main"),
    JEE_ADVANCED("JEE Advanced"),
}

enum class RevisionStatus(val label: String) {
    UNREVIEWED("Unreviewed"),
    LEARNED("Learned"),
    NEEDS_REVISION("Needs Revision"),
    DIFFICULT("Difficult"),
}

enum class QuestionFormat(val label: String) {
    SINGLE_CORRECT("Single Correct MCQ"),
    MULTIPLE_CORRECT("Multiple Correct"),
    NUMERICAL("Numerical Value"),
    ASSERTION_REASON("Assertion & Reason"),
}

enum class RevisionMode(val label: String, val description: String) {
    QUICK("Quick Revision", "Core equations & key conditions"),
    DETAILED("Detailed Revision", "Full derivations, units & examples"),
    FORMULA("Formula Sprint", "Rapid swipeable flashcards"),
}

enum class SimulationType(val title: String, val subtitle: String, val subject: SubjectId) {
    PROJECTILE(
        title = "Projectile Motion Lab",
        subtitle = "Vary speed, launch angle & gravity to inspect trajectory & vectors",
        subject = SubjectId.PHYSICS
    ),
    INCLINED_PLANE(
        title = "Inclined Plane & Friction",
        subtitle = "Inspect FBD components, static threshold & slipping motion",
        subject = SubjectId.PHYSICS
    ),
    CIRCULAR_MOTION(
        title = "Uniform Circular Motion",
        subtitle = "Live velocity tangent and centripetal acceleration vectors",
        subject = SubjectId.PHYSICS
    ),
    BUOYANCY(
        title = "Hydrostatic & Buoyancy Lab",
        subtitle = "Compare fluid density and object density using Archimedes' principle",
        subject = SubjectId.PHYSICS
    ),
    THERMODYNAMICS_PV(
        title = "Gas Law & PV Diagram Lab",
        subtitle = "Explore isothermal, adiabatic, isobaric & isochoric processes",
        subject = SubjectId.PHYSICS
    ),
    SHM_WAVE(
        title = "SHM Oscillator & Wave Graph",
        subtitle = "Mass-spring motion synced to x(t), v(t), and a(t) curves",
        subject = SubjectId.PHYSICS
    ),
    VECTOR_ADDITION(
        title = "Vector Parallelogram Lab",
        subtitle = "Drag magnitudes and angle θ to see resultant R and direction α",
        subject = SubjectId.PHYSICS
    ),
    BOHR_ATOM(
        title = "Bohr Atom & Spectra Lab",
        subtitle = "Jump between energy levels n₁ → n₂ and compute emitted photons",
        subject = SubjectId.CHEMISTRY
    ),
    EQUILIBRIUM(
        title = "Le Chatelier Equilibrium Lab",
        subtitle = "Perturb temperature, pressure, or concentration & watch K shift",
        subject = SubjectId.CHEMISTRY
    ),
    UNIT_CIRCLE(
        title = "Trig Unit Circle & Waves",
        subtitle = "Synchronized projections for sin θ, cos θ, and tan θ",
        subject = SubjectId.MATHEMATICS
    ),
    CONIC_SECTIONS(
        title = "Conic Sections Locus Lab",
        subtitle = "Morph between parabola, ellipse, and hyperbola via eccentricity e",
        subject = SubjectId.MATHEMATICS
    ),
    QUADRATIC_DERIVATIVE(
        title = "Quadratic & Tangent Slope",
        subtitle = "Adjust a, b, c and slide x₀ to inspect vertex, Δ & f'(x₀)",
        subject = SubjectId.MATHEMATICS
    ),
}

data class ChapterIntro(
    val overview: String,
    val whatItStudies: String,
    val whyImportant: String,
    val applications: List<String>,
    val prerequisites: List<String>,
    val connections: List<String>,
)

data class ConceptDefinition(
    val id: String,
    val name: String,
    val simpleDefinition: String,
    val scientificDefinition: String,
    val explanation: String,
    val significance: String,
    val symbols: List<String> = emptyList(),
    val siUnit: String = "—",
    val dimension: String = "—",
    val example: String = "",
    val application: String,
    val misconception: String,
)

data class LawPrinciple(
    val id: String,
    val name: String,
    val scientist: String,
    val statement: String,
    val simpleExplanation: String,
    val expression: String,
    val conditions: List<String>,
    val limitations: List<String>,
    val applications: List<String>,
    val specialCase: String,
)

data class SpecialCaseItem(
    val name: String,
    val condition: String,
    val generalFormula: String,
    val simplifiedFormula: String,
    val explanation: String,
    val example: String = "",
)

data class SolvedExample(
    val question: String,
    val given: String,
    val required: String,
    val concept: String,
    val formulaSelected: String,
    val reason: String,
    val substitution: String,
    val calculation: List<String>,
    val finalAnswer: String,
    val unit: String,
    val commonMistake: String,
    val alternativeMethod: String? = null,
)

data class FormulaItem(
    val id: String,
    val chapterId: String,
    val subtopic: String,
    val name: String,
    val expression: String,
    val spokenText: String,
    val symbols: Map<String, String>,
    val siUnit: String,
    val dimension: String,
    val conditions: String,
    val application: String,
    val howToRecognize: String,
    val derivationTitle: String = "Step-by-Step Derivation",
    val derivationSteps: List<String>,
    val specialCases: List<SpecialCaseItem> = emptyList(),
    val solvedExample: SolvedExample,
    val commonMistake: String,
    val examTip: String,
    val difficulty: DifficultyLevel,
    val relatedFormulaIds: List<String> = emptyList(),
    val comparisonGroup: String? = null,
    val isRareOrShortcut: Boolean = false,
)

data class PracticeQuestion(
    val id: String,
    val chapterId: String,
    val format: QuestionFormat = QuestionFormat.SINGLE_CORRECT,
    val difficulty: DifficultyLevel,
    val isOriginal: Boolean = true,
    val sourceLabel: String = "Original Practice Question",
    val prompt: String,
    val options: List<String> = emptyList(),
    val correctOptionIndices: List<Int> = emptyList(),
    val numericalAnswer: String? = null,
    val numericalTolerance: Double = 0.05,
    val hint: String,
    val formulaUsed: String,
    val conceptTested: String,
    val solutionSteps: List<String>,
    val wrongOptionNotes: String = "",
    val alternativeMethod: String? = null,
)

data class Chapter(
    val id: String,
    val subjectId: SubjectId,
    val number: Int,
    val title: String,
    val subtopics: List<String>,
    val simulation: SimulationType? = null,
    val intro: ChapterIntro,
    val concepts: List<ConceptDefinition>,
    val laws: List<LawPrinciple>,
    val formulas: List<FormulaItem>,
    val questions: List<PracticeQuestion>,
    val keyShortcuts: List<String>,
    val commonMistakes: List<String>,
    val frequentlyTested: List<String>,
    val graphNote: String? = null,
)

data class FormulaComparisonGroup(
    val id: String,
    val subjectId: SubjectId,
    val title: String,
    val description: String,
    val entries: List<ComparisonEntry>,
)

data class ComparisonEntry(
    val name: String,
    val expression: String,
    val condition: String,
    val keyDifference: String,
)

sealed interface SearchResultItem {
    val key: String
    val title: String
    val subtitle: String
    val subjectId: SubjectId
    val chapterId: String

    data class ChapterHit(val chapter: Chapter) : SearchResultItem {
        override val key = "ch_${chapter.id}"
        override val title = "${chapter.number}. ${chapter.title}"
        override val subtitle = "${chapter.subjectId.title} • ${chapter.formulas.size} formulas • ${chapter.questions.size} questions"
        override val subjectId = chapter.subjectId
        override val chapterId = chapter.id
    }

    data class FormulaHit(val formula: FormulaItem, val chapterTitle: String, override val subjectId: SubjectId) : SearchResultItem {
        override val key = "fm_${formula.id}"
        override val title = formula.name
        override val subtitle = "${formula.expression}  •  $chapterTitle"
        override val chapterId = formula.chapterId
    }

    data class ConceptHit(val concept: ConceptDefinition, val chapterTitle: String, override val subjectId: SubjectId, override val chapterId: String) : SearchResultItem {
        override val key = "cp_${concept.id}"
        override val title = concept.name
        override val subtitle = "Concept • $chapterTitle"
    }

    data class LawHit(val law: LawPrinciple, val chapterTitle: String, override val subjectId: SubjectId, override val chapterId: String) : SearchResultItem {
        override val key = "lw_${law.id}"
        override val title = law.name
        override val subtitle = "Law (${law.scientist}) • $chapterTitle"
    }

    data class QuestionHit(val question: PracticeQuestion, val chapterTitle: String, override val subjectId: SubjectId) : SearchResultItem {
        override val key = "q_${question.id}"
        override val title = question.prompt.take(72) + if (question.prompt.length > 72) "…" else ""
        override val subtitle = "${question.difficulty.label} • $chapterTitle"
        override val chapterId = question.chapterId
    }
}
