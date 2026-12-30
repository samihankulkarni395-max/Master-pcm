package com.example.content

import com.example.content.chemistry.chemistryPart1
import com.example.content.chemistry.chemistryPart2
import com.example.content.chemistry.chemistryPart3
import com.example.content.maths.mathsPart1
import com.example.content.maths.mathsPart2
import com.example.content.maths.mathsPart3
import com.example.content.maths.mathsPart4
import com.example.content.physics.physicsPart1
import com.example.content.physics.physicsPart2
import com.example.content.physics.physicsPart3
import com.example.content.physics.physicsPart4
import com.example.model.Chapter
import com.example.model.ComparisonEntry
import com.example.model.FormulaComparisonGroup
import com.example.model.FormulaItem
import com.example.model.PracticeQuestion
import com.example.model.SearchResultItem
import com.example.model.SubjectId

object PcmCurriculum {
    val physicsChapters: List<Chapter> by lazy {
        physicsPart1 + physicsPart2 + physicsPart3 + physicsPart4
    }

    val chemistryChapters: List<Chapter> by lazy {
        chemistryPart1 + chemistryPart2 + chemistryPart3
    }

    val mathsChapters: List<Chapter> by lazy {
        mathsPart1 + mathsPart2 + mathsPart3 + mathsPart4
    }

    val allChapters: List<Chapter> by lazy {
        physicsChapters + chemistryChapters + mathsChapters
    }

    private val chapterMap: Map<String, Chapter> by lazy {
        allChapters.associateBy { it.id }
    }

    val allFormulas: List<FormulaItem> by lazy {
        allChapters.flatMap { it.formulas }
    }

    val allQuestions: List<PracticeQuestion> by lazy {
        allChapters.flatMap { it.questions }
    }

    fun chaptersFor(subjectId: SubjectId): List<Chapter> = when (subjectId) {
        SubjectId.PHYSICS -> physicsChapters
        SubjectId.CHEMISTRY -> chemistryChapters
        SubjectId.MATHEMATICS -> mathsChapters
    }

    fun chapterById(chapterId: String): Chapter? = chapterMap[chapterId]

    fun formulaById(formulaId: String): Pair<Chapter, FormulaItem>? {
        for (ch in allChapters) {
            val fm = ch.formulas.find { it.id == formulaId }
            if (fm != null) return ch to fm
        }
        return null
    }

    val comparisonGroups: List<FormulaComparisonGroup> by lazy {
        listOf(
            FormulaComparisonGroup(
                id = "kinematics_1d",
                subjectId = SubjectId.PHYSICS,
                title = "1D Kinematic Equations",
                description = "Pick the right constant-acceleration equation instantly based on which variable is missing.",
                entries = listOf(
                    ComparisonEntry("Velocity–Time", "v = u + at", "Displacement s not given", "Linear link between v and t"),
                    ComparisonEntry("Position–Time", "s = ut + ½at²", "Final velocity v not given", "Quadratic in t; area under v–t"),
                    ComparisonEntry("Time-Independent", "v² = u² + 2as", "Time t not given", "Fastest for stopping distances"),
                    ComparisonEntry("nth Second", "sₙ = u + (a/2)(2n−1)", "Interval [n−1, n] only", "Fails if body reverses inside interval"),
                )
            ),
            FormulaComparisonGroup(
                id = "vector_ops",
                subjectId = SubjectId.PHYSICS,
                title = "Vector Dot vs Cross Product",
                description = "Avoid mixing scalar outputs with vector outputs and cos vs sin angles.",
                entries = listOf(
                    ComparisonEntry("Resultant", "R = √(A²+B²+2ABcosθ)", "Tail-to-tail angle θ", "Vector sum magnitude"),
                    ComparisonEntry("Dot Product", "A · B = AB cos θ", "A ⊥ B ⇔ A·B = 0", "Returns SCALAR (work, power)"),
                    ComparisonEntry("Cross Product", "|A × B| = AB sin θ", "A ∥ B ⇔ A×B = 0", "Returns VECTOR (torque, area)"),
                )
            ),
            FormulaComparisonGroup(
                id = "rotational_analogs",
                subjectId = SubjectId.PHYSICS,
                title = "Linear ↔ Rotational Analogs",
                description = "Translate any straight-line mechanics law straight into rotation in one second.",
                entries = listOf(
                    ComparisonEntry("Inertia", "Mass m  ↔  I = ∑mr²", "Axis-dependent for I", "Ring MR² > Disc ½MR² > Sphere 2/5 MR²"),
                    ComparisonEntry("Force / Torque", "F = ma  ↔  τ = Iα", "About fixed axis or COM", "τ = r × F"),
                    ComparisonEntry("Momentum", "p = mv  ↔  L = Iω", "Conserved when net τ_ext=0", "Skater pulling arms boosts KE"),
                    ComparisonEntry("Kinetic Energy", "½mv²  ↔  ½Iω²", "Pure rolling adds both", "K_roll = ½Mv²(1 + I/MR²)"),
                )
            ),
            FormulaComparisonGroup(
                id = "thermo_processes",
                subjectId = SubjectId.PHYSICS,
                title = "Thermodynamic Processes",
                description = "Side-by-side summary of work, ΔU, and heat across the four core ideal-gas paths.",
                entries = listOf(
                    ComparisonEntry("Isobaric (P=const)", "W = PΔV = nRΔT", "Horizontal PV line", "Q = nC_pΔT"),
                    ComparisonEntry("Isochoric (V=const)", "W = 0", "Vertical PV line", "Q = ΔU = nC_vΔT"),
                    ComparisonEntry("Isothermal (T=const)", "W = nRT ln(V₂/V₁)", "PV = const (ΔU = 0)", "Q = W entirely"),
                    ComparisonEntry("Adiabatic (Q=0)", "W = (P₁V₁−P₂V₂)/(γ−1)", "PV^γ = const (steeper ×γ)", "ΔU = −W"),
                )
            ),
            FormulaComparisonGroup(
                id = "conics_compare",
                subjectId = SubjectId.MATHEMATICS,
                title = "Conic Sections Master Matrix",
                description = "Compare Circle, Parabola, Ellipse & Hyperbola side-by-side to spot sign flips immediately.",
                entries = listOf(
                    ComparisonEntry("Circle", "x² + y² = r²", "e = 0", "Director: x²+y² = 2r²"),
                    ComparisonEntry("Parabola", "y² = 4ax", "e = 1, LR = 4a", "⊥ tangents meet on x = −a"),
                    ComparisonEntry("Ellipse", "x²/a² + y²/b² = 1", "0<e<1, b²=a²(1−e²)", "LR = 2b²/a | Director: a²+b²"),
                    ComparisonEntry("Hyperbola", "x²/a² − y²/b² = 1", "e>1, b²=a²(e²−1)", "LR = 2b²/a | Director: a²−b²"),
                )
            ),
            FormulaComparisonGroup(
                id = "trig_identities",
                subjectId = SubjectId.MATHEMATICS,
                title = "Trig Compound & Product Laws",
                description = "Prevent sign errors across double/triple angles and C–D transformations.",
                entries = listOf(
                    ComparisonEntry("sin 2A", "2 sin A cos A", "All A", "2 tan A / (1 + tan²A)"),
                    ComparisonEntry("cos 2A", "cos²A − sin²A", "All A", "2cos²A−1 = 1−2sin²A"),
                    ComparisonEntry("cos C − cos D", "2 sin((C+D)/2)sin((D−C)/2)", "Watch D − C order!", "Only C–D formula that flips order"),
                    ComparisonEntry("sin θ sin(60±θ)", "¼ sin 3θ", "All θ", "Cosine version = ¼ cos 3θ"),
                )
            ),
        )
    }

    fun search(query: String, subjectFilter: SubjectId? = null): List<SearchResultItem> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        val results = mutableListOf<SearchResultItem>()
        val pool = if (subjectFilter != null) chaptersFor(subjectFilter) else allChapters
        for (ch in pool) {
            if (ch.title.lowercase().contains(q) || ch.subtopics.any { it.lowercase().contains(q) }) {
                results.add(SearchResultItem.ChapterHit(ch))
            }
            for (fm in ch.formulas) {
                if (fm.name.lowercase().contains(q) ||
                    fm.expression.lowercase().contains(q) ||
                    fm.subtopic.lowercase().contains(q) ||
                    fm.application.lowercase().contains(q) ||
                    fm.howToRecognize.lowercase().contains(q) ||
                    fm.symbols.keys.any { it.lowercase().contains(q) } ||
                    fm.symbols.values.any { it.lowercase().contains(q) }
                ) {
                    results.add(SearchResultItem.FormulaHit(fm, ch.title, ch.subjectId))
                }
            }
            for (cp in ch.concepts) {
                if (cp.name.lowercase().contains(q) || cp.simpleDefinition.lowercase().contains(q)) {
                    results.add(SearchResultItem.ConceptHit(cp, ch.title, ch.subjectId, ch.id))
                }
            }
            for (lw in ch.laws) {
                if (lw.name.lowercase().contains(q) || lw.scientist.lowercase().contains(q) || lw.statement.lowercase().contains(q)) {
                    results.add(SearchResultItem.LawHit(lw, ch.title, ch.subjectId, ch.id))
                }
            }
            for (pq in ch.questions) {
                if (pq.prompt.lowercase().contains(q) || pq.conceptTested.lowercase().contains(q)) {
                    results.add(SearchResultItem.QuestionHit(pq, ch.title, ch.subjectId))
                }
            }
        }
        return results.take(80)
    }

    fun buildFormulaSheetText(chapter: Chapter): String = buildString {
        appendLine("PCM MASTER — CLASS 11 FORMULA SHEET")
        appendLine("${chapter.subjectId.title.uppercase()} • Chapter ${chapter.number}: ${chapter.title}")
        appendLine("=".repeat(44))
        appendLine()
        appendLine("KEY LAWS & PRINCIPLES")
        chapter.laws.forEach { lw ->
            appendLine("• ${lw.name} (${lw.scientist})")
            appendLine("  ${lw.expression}")
            appendLine("  ${lw.statement}")
        }
        appendLine()
        appendLine("FORMULA LIBRARY (${chapter.formulas.size} formulas)")
        chapter.formulas.forEachIndexed { idx, fm ->
            appendLine("${idx + 1}. ${fm.name} [${fm.difficulty.label}]")
            appendLine("   Equation: ${fm.expression}")
            appendLine("   SI Unit: ${fm.siUnit}   |   Dim: ${fm.dimension}")
            appendLine("   Valid when: ${fm.conditions}")
            appendLine("   Exam tip: ${fm.examTip}")
            appendLine()
        }
        if (chapter.keyShortcuts.isNotEmpty()) {
            appendLine("SHORTCUTS & TRICKS")
            chapter.keyShortcuts.forEach { appendLine("• $it") }
            appendLine()
        }
        if (chapter.commonMistakes.isNotEmpty()) {
            appendLine("COMMON MISTAKES TO AVOID")
            chapter.commonMistakes.forEach { appendLine("• $it") }
        }
    }
}
