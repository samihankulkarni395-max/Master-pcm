package com.example.content

import com.example.model.ChapterIntro
import com.example.model.ConceptDefinition
import com.example.model.DifficultyLevel
import com.example.model.FormulaItem
import com.example.model.LawPrinciple
import com.example.model.PracticeQuestion
import com.example.model.QuestionFormat
import com.example.model.SolvedExample
import com.example.model.SpecialCaseItem

internal fun intro(
    overview: String,
    whatItStudies: String,
    whyImportant: String,
    applications: List<String>,
    prerequisites: List<String>,
    connections: List<String>,
) = ChapterIntro(overview, whatItStudies, whyImportant, applications, prerequisites, connections)

internal fun concept(
    id: String,
    name: String,
    simple: String,
    scientific: String,
    explanation: String,
    significance: String,
    siUnit: String = "—",
    dimension: String = "—",
    symbols: List<String> = emptyList(),
    example: String,
    application: String,
    misconception: String,
) = ConceptDefinition(
    id = id,
    name = name,
    simpleDefinition = simple,
    scientificDefinition = scientific,
    explanation = explanation,
    significance = significance,
    symbols = symbols,
    siUnit = siUnit,
    dimension = dimension,
    example = example,
    application = application,
    misconception = misconception,
)

internal fun law(
    id: String,
    name: String,
    scientist: String,
    statement: String,
    simple: String,
    expression: String,
    conditions: List<String>,
    limitations: List<String>,
    applications: List<String>,
    specialCase: String,
) = LawPrinciple(id, name, scientist, statement, simple, expression, conditions, limitations, applications, specialCase)

internal fun law(
    id: String,
    name: String,
    scientist: String,
    statement: String,
    simple: String,
    expression: String,
    conditions: String,
    limitations: List<String>,
    applications: List<String>,
    specialCase: String,
) = LawPrinciple(id, name, scientist, statement, simple, expression, listOf(conditions), limitations, applications, specialCase)

internal fun example(
    q: String,
    given: String,
    req: String,
    concept: String,
    formula: String,
    reason: String,
    sub: String,
    calc: List<String>,
    ans: String,
    unit: String,
    mistake: String,
    alt: String? = null,
) = SolvedExample(q, given, req, concept, formula, reason, sub, calc, ans, unit, mistake, alt)

internal fun formula(
    id: String,
    chapterId: String,
    subtopic: String,
    name: String,
    expr: String,
    spoken: String = "$name: $expr",
    symbols: Map<String, String>,
    unit: String,
    dim: String,
    conditions: String,
    application: String,
    recognize: String,
    derivation: List<String>,
    specialCases: List<SpecialCaseItem> = emptyList(),
    example: SolvedExample,
    mistake: String,
    tip: String,
    diff: DifficultyLevel = DifficultyLevel.JEE_MAIN,
    related: List<String> = emptyList(),
    comparisonGroup: String? = null,
    rare: Boolean = false,
) = FormulaItem(
    id = id,
    chapterId = chapterId,
    subtopic = subtopic,
    name = name,
    expression = expr,
    spokenText = spoken,
    symbols = symbols,
    siUnit = unit,
    dimension = dim,
    conditions = conditions,
    application = application,
    howToRecognize = recognize,
    derivationSteps = derivation,
    specialCases = specialCases,
    solvedExample = example,
    commonMistake = mistake,
    examTip = tip,
    difficulty = diff,
    relatedFormulaIds = related,
    comparisonGroup = comparisonGroup,
    isRareOrShortcut = rare,
)

internal fun mcq(
    id: String,
    chapterId: String,
    diff: DifficultyLevel,
    prompt: String,
    options: List<String>,
    correctIdx: Int,
    hint: String,
    formulaUsed: String,
    conceptTested: String,
    steps: List<String>,
    wrongNotes: String = "",
    alt: String? = null,
) = PracticeQuestion(
    id = id,
    chapterId = chapterId,
    format = QuestionFormat.SINGLE_CORRECT,
    difficulty = diff,
    isOriginal = true,
    sourceLabel = "Original Practice Question",
    prompt = prompt,
    options = options,
    correctOptionIndices = listOf(correctIdx),
    hint = hint,
    formulaUsed = formulaUsed,
    conceptTested = conceptTested,
    solutionSteps = steps,
    wrongOptionNotes = wrongNotes,
    alternativeMethod = alt,
)

internal fun numerical(
    id: String,
    chapterId: String,
    diff: DifficultyLevel,
    prompt: String,
    answer: String,
    tolerance: Double = 0.05,
    hint: String,
    formulaUsed: String,
    conceptTested: String,
    steps: List<String>,
) = PracticeQuestion(
    id = id,
    chapterId = chapterId,
    format = QuestionFormat.NUMERICAL,
    difficulty = diff,
    isOriginal = true,
    sourceLabel = "Original Practice Question",
    prompt = prompt,
    numericalAnswer = answer,
    numericalTolerance = tolerance,
    hint = hint,
    formulaUsed = formulaUsed,
    conceptTested = conceptTested,
    solutionSteps = steps,
)

internal fun assertionReason(
    id: String,
    chapterId: String,
    diff: DifficultyLevel,
    assertion: String,
    reason: String,
    correctIdx: Int,
    hint: String,
    formulaUsed: String,
    conceptTested: String,
    steps: List<String>,
) = PracticeQuestion(
    id = id,
    chapterId = chapterId,
    format = QuestionFormat.ASSERTION_REASON,
    difficulty = diff,
    isOriginal = true,
    sourceLabel = "Original Practice Question",
    prompt = "Assertion (A): $assertion\nReason (R): $reason",
    options = listOf(
        "Both A and R are true, and R is the correct explanation of A.",
        "Both A and R are true, but R is NOT the correct explanation of A.",
        "A is true, but R is false.",
        "A is false, but R is true."
    ),
    correctOptionIndices = listOf(correctIdx),
    hint = hint,
    formulaUsed = formulaUsed,
    conceptTested = conceptTested,
    solutionSteps = steps,
)
