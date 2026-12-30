package com.example.content.maths

import com.example.content.concept
import com.example.content.example
import com.example.content.formula
import com.example.content.intro
import com.example.content.law
import com.example.content.mcq
import com.example.content.numerical
import com.example.model.Chapter
import com.example.model.DifficultyLevel
import com.example.model.SimulationType
import com.example.model.SubjectId

val mathsPart1: List<Chapter> = listOf(
    // 1. Basic Mathematics
    Chapter(
        id = "math_01", subjectId = SubjectId.MATHEMATICS, number = 1, title = "Basic Mathematics",
        subtopics = listOf("Number System & Algebraic Identities", "Intervals & Wavy Curve Method", "Modulus Inequalities", "Componendo–Dividendo"),
        simulation = null,
        intro = intro(
            overview = "Sharp algebraic fluency turns tricky JEE equations into quick 30-second wins. The wavy curve method and modulus splitting appear everywhere in calculus!",
            whatItStudies = "Factor identities, inequality solving, rational sign schemes, and absolute value equations.",
            whyImportant = "Prerequisite for finding domain & range of functions, monotonicity, and limits.",
            applications = listOf("Domain checks", "Sign analysis of derivatives", "Modulus geometry"),
            prerequisites = listOf("School algebra"),
            connections = listOf("Logarithms", "Sets", "Relations & Functions", "Limits & Differentiation")
        ),
        concepts = listOf(
            concept(
                id = "math_01_c1", name = "Wavy Curve Method (Sign Scheme)",
                simple = "Mark all roots on a number line and flip signs from + to − only across ODD-power factors!",
                scientific = "Evaluates signs of rational expressions P(x)/Q(x) using critical points where numerator or denominator vanishes.",
                explanation = "Always keep leading coefficients of every (x − r) factor positive before starting with '+' on the extreme right!",
                significance = "Solves any polynomial or rational inequality in seconds.",
                example = "(x−1)(x−2)²/(x−3) ≤ 0: sign bounces at double root x=2 and excludes x=3.",
                application = "Finding function domains involving √(rational).",
                misconception = "Including denominator zeros inside closed brackets [ ]!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_01_l1", name = "Triangle Inequality for Modulus", scientist = "Standard Real Analysis",
                statement = "For all real x, y: |x + y| ≤ |x| + |y| and ||x| − |y|| ≤ |x − y|.",
                simple = "Absolute value of a sum never exceeds the sum of absolute values.",
                expression = "|x + y| = |x| + |y|  ⇔  x · y ≥ 0",
                conditions = listOf("Real numbers (holds for complex numbers too!)"),
                limitations = listOf("Square both sides only when both sides are known non-negative"),
                applications = listOf("Finding minimum values of |x − a| + |x − b|"),
                specialCase = "For real x, y: |x − y| = |x| + |y| ⇔ xy ≤ 0."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_01_f1", chapterId = "math_01", subtopic = "Identities",
                name = "Essential Algebraic & Modulus Identities",
                expr = "a³+b³+c³−3abc = (a+b+c)(a²+b²+c²−ab−bc−ca) | |x|<a ⇔ −a<x<a",
                symbols = mapOf("a, b, c" to "Real numbers", "|x|" to "Distance of x from 0"),
                unit = "Pure number", dim = "[1]",
                conditions = "If a + b + c = 0, then a³ + b³ + c³ = 3abc!",
                application = "Factoring cubics, solving symmetry expressions, and modulus intervals.",
                recognize = "Expressions like x³ + y³ + z³ or |x − 2| ≤ 5.",
                derivation = listOf("a²+b²+c²−ab−bc−ca = ½[(a−b)²+(b−c)²+(c−a)²] ≥ 0."),
                example = example(
                    q = "Solve |2x − 3| ≤ 5.",
                    given = "−5 ≤ 2x − 3 ≤ 5", req = "x interval",
                    concept = "Modulus Inequality", formula = "|u| ≤ a ⇔ −a ≤ u ≤ a",
                    reason = "a = 5 > 0.",
                    sub = "−2 ≤ 2x ≤ 8", calc = listOf("−1 ≤ x ≤ 4"),
                    ans = "x ∈ [−1, 4]", unit = "interval", mistake = "Forgetting the negative branch 2x−3 ≥ −5."
                ),
                mistake = "Canceling a variable factor (x − 2) from both sides of an inequality (loses sign flip & roots!).",
                tip = "Note: √(x²) = |x|, NOT x!",
                diff = DifficultyLevel.FOUNDATION
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_01_q1", chapterId = "math_01", diff = DifficultyLevel.MHT_CET,
                prompt = "The solution set of (x − 1) / (x − 3) ≤ 0 is:",
                options = listOf("[1, 3]", "[1, 3)", "(1, 3]", "(−∞, 1] ∪ (3, ∞)"),
                correctIdx = 1, hint = "Denominator x = 3 cannot be included.",
                formulaUsed = "Wavy curve sign scheme", conceptTested = "Rational inequalities",
                steps = listOf("Critical points: 1 (closed), 3 (open). Signs: + (x>3), − (1<x<3), + (x<1) ⇒ [1, 3).")
            ),
        ),
        keyShortcuts = listOf("√(x²) = |x|", "If a+b+c=0 ⇒ a³+b³+c³ = 3abc", "Min of |x−a|+|x−b| = |a−b|"),
        commonMistakes = listOf("Including denominator zeros", "Multiplying inequality by variable whose sign is unknown"),
        frequentlyTested = listOf("Wavy curve", "Modulus inequalities", "Cubic identity")
    ),

    // 2. Logarithms
    Chapter(
        id = "math_02", subjectId = SubjectId.MATHEMATICS, number = 2, title = "Logarithms",
        subtopics = listOf("Log Definition & Existence", "Laws of Logarithms", "Base Change Theorem", "Log Inequalities", "Characteristic & Mantissa"),
        simulation = null,
        intro = intro(
            overview = "Logarithms turn giant multiplications into simple additions and unlock exponential equations across Maths, Chemistry pH, and Physics sound decibels.",
            whatItStudies = "Logarithm laws, base-change identities, monotonicity of log inequalities, and domain constraints.",
            whyImportant = "Appears silently inside 30% of JEE Calculus and Ionic Equilibrium questions.",
            applications = listOf("pH scale", "Richter earthquake scale", "Compound growth & half-life"),
            prerequisites = listOf("Exponents & Basic Maths"),
            connections = listOf("Chemistry: Ionic Equilibrium", "Limits & Differentiation")
        ),
        concepts = listOf(
            concept(
                id = "math_02_c1", name = "Logarithm Existence Conditions",
                simple = "Before touching any log equation, check the 3 traffic lights: argument > 0, base > 0, base ≠ 1!",
                scientific = "log_a(N) is defined in ℝ iff N > 0, a > 0, and a ≠ 1.",
                explanation = "Always intersect your solved roots with these domain conditions to discard extraneous roots.",
                significance = "Prevents the #1 trap in JEE logarithm equations.",
                example = "log_(x−1)(x+2) requires x > 1, x ≠ 2, and x > −2 ⇒ x ∈ (1, ∞) \\ {2}.",
                application = "Domain of composite functions.",
                misconception = "Forgetting base ≠ 1 or base > 0 when the base contains x."
            ),
        ),
        laws = listOf(
            law(
                id = "math_02_l1", name = "Logarithm Inequality Monotonicity", scientist = "John Napier",
                statement = "If base a > 1, log_a(x) is strictly increasing (keep inequality sign). If 0 < a < 1, log_a(x) is strictly decreasing (FLIP inequality sign!).",
                simple = "Base above 1 keeps sign; fraction base flips sign.",
                expression = "a > 1: log_a x > b ⇒ x > aᵇ  |  0 < a < 1: log_a x > b ⇒ 0 < x < aᵇ",
                conditions = listOf("Always enforce x > 0 as well!"),
                limitations = listOf("Check case 0<a<1 and a>1 separately when base contains a variable"),
                applications = listOf("Solving log inequalities accurately"),
                specialCase = "log_a(a) = 1, log_a(1) = 0."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_02_f1", chapterId = "math_02", subtopic = "Core Laws",
                name = "Product, Power & Base-Change Identities",
                expr = "log_a(MN) = log_a M + log_a N,   log_a(M) = log_b(M)/log_b(a),   a^(log_b c) = c^(log_b a)",
                symbols = mapOf("a, b" to "Valid bases (> 0, ≠ 1)", "M, N" to "Positive real arguments"),
                unit = "Pure number", dim = "[1]",
                conditions = "Also note: log_(a^k)(M^n) = (n/k) log_a(M)!",
                application = "Simplifying telescoping log products and swapping bases.",
                recognize = "Different bases like log₂x + log₄x + log₈x = 11.",
                derivation = listOf("Let y = log_a M ⇒ aʸ = M. Take log_b: y log_b a = log_b M."),
                example = example(
                    q = "Evaluate log₂(8) + log₄(16) − log₉(27).",
                    given = "Powers of 2 and 3", req = "Value",
                    concept = "Base & Argument Powers", formula = "log_(a^k)(a^n) = n/k",
                    reason = "Express each term with matching base.",
                    sub = "3 + 2 − 3/2", calc = listOf("5 − 1.5 = 3.5 = 7/2"),
                    ans = "3.5", unit = "number", mistake = "Computing log₉(27) = 3 instead of 3/2."
                ),
                mistake = "Writing log(M + N) = log M + log N (false!).",
                tip = "Chain rule: log_a(b) · log_b(c) · log_c(d) = log_a(d)!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            numerical(
                id = "math_02_q1", chapterId = "math_02", diff = DifficultyLevel.JEE_MAIN,
                prompt = "Solve for x: log₂(x) + log₄(x) + log₁₆(x) = 7.",
                answer = "16", hint = "Rewrite all logs in base 2.",
                formulaUsed = "log_(a^k)(x) = (1/k)log_a(x)", conceptTested = "Base conversion",
                steps = listOf("(1 + 1/2 + 1/4) log₂x = 7", "(7/4) log₂x = 7 ⇒ log₂x = 4 ⇒ x = 2⁴ = 16.")
            ),
        ),
        keyShortcuts = listOf("a^(log_b c) = c^(log_b a)", "log_a(b) = 1 / log_b(a)", "ln(x) = 2.303 log₁₀(x)"),
        commonMistakes = listOf("Forgetting to flip inequality when base ∈ (0, 1)", "Missing extraneous root domain check"),
        frequentlyTested = listOf("Base-change equations", "Log inequalities", "Domain with nested logs")
    ),

    // 3. Sets
    Chapter(
        id = "math_03", subjectId = SubjectId.MATHEMATICS, number = 3, title = "Sets",
        subtopics = listOf("Subsets & Power Set", "Union, Intersection & Difference", "De Morgan's Laws", "Cardinal Number Formulas"),
        simulation = null,
        intro = intro(
            overview = "Sets are the universal container language of modern mathematics—forming the foundation for functions, probability, and logic.",
            whatItStudies = "Venn diagrams, power sets, set algebra, De Morgan's duality, and inclusion-exclusion counting.",
            whyImportant = "Guaranteed quick-win question in MHT-CET and JEE Main!",
            applications = listOf("Database SQL queries", "Survey Venn problems", "Probability event algebra"),
            prerequisites = listOf("Basic logic"),
            connections = listOf("Relations & Functions", "Probability")
        ),
        concepts = listOf(
            concept(
                id = "math_03_c1", name = "Power Set P(A)",
                simple = "The set containing ALL possible subsets of A (including empty set Ø and A itself).",
                scientific = "If n(A) = m, then n(P(A)) = 2ᵐ and number of non-empty proper subsets = 2ᵐ − 2.",
                explanation = "Each element makes a binary choice: inside or outside the subset.",
                significance = "Connects straight to Binomial Theorem sum ∑C(m, r) = 2ᵐ.",
                example = "A = {1, 2} ⇒ P(A) = {Ø, {1}, {2}, {1,2}}, count = 4.",
                application = "Counting subsets & combinations.",
                misconception = "Forgetting the empty set Ø is a subset of EVERY set."
            ),
        ),
        laws = listOf(
            law(
                id = "math_03_l1", name = "De Morgan's Laws", scientist = "Augustus De Morgan",
                statement = "The complement of a union is the intersection of complements, and vice versa.",
                simple = "Break the complement bar and flip ∪ ↔ ∩!",
                expression = "(A ∪ B)' = A' ∩ B',   (A ∩ B)' = A' ∪ B'",
                conditions = "All sets drawn from the same universal set U.",
                limitations = listOf("Never confuse complement A' with power set"),
                applications = listOf("Simplifying P(neither A nor B) in Probability"),
                specialCase = "Symmetric difference A Δ B = (A − B) ∪ (B − A)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_03_f1", chapterId = "math_03", subtopic = "Cardinality",
                name = "Inclusion–Exclusion Principle (2 & 3 Sets)",
                expr = "n(A∪B) = n(A)+n(B)−n(A∩B) | n(A∪B∪C) = ∑n(A)−∑n(A∩B)+n(A∩B∩C)",
                symbols = mapOf("n(A)" to "Number of elements in A"),
                unit = "Count", dim = "[1]",
                conditions = "Finite sets.",
                application = "Solving student survey overlap problems.",
                recognize = "Keywords: 'at least one', 'exactly two', 'neither'.",
                derivation = listOf("Elements in overlap are counted twice in n(A)+n(B), so subtract once."),
                example = example(
                    q = "In a class of 60, 40 like Physics, 35 like Maths, 20 like both. How many like neither?",
                    given = "n(U)=60, n(P)=40, n(M)=35, n(P∩M)=20", req = "n(P∪M)'",
                    concept = "Inclusion-Exclusion", formula = "n(P∪M) = n(P)+n(M)−n(P∩M)",
                    reason = "Subtract double-counted intersection.",
                    sub = "40 + 35 − 20 = 55", calc = listOf("Neither = 60 − 55 = 5"),
                    ans = "5", unit = "students", mistake = "Forgetting to subtract from total 60."
                ),
                mistake = "Confusing n(only A) = n(A) − n(A∩B) with n(A).",
                tip = "Number of relations from A(m) to B(n) = 2^(mn).",
                diff = DifficultyLevel.FOUNDATION
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_03_q1", chapterId = "math_03", diff = DifficultyLevel.MHT_CET,
                prompt = "If set A has 4 elements, the number of proper non-empty subsets of A is:",
                options = listOf("16", "15", "14", "12"),
                correctIdx = 2, hint = "Exclude Ø and A itself.",
                formulaUsed = "2ⁿ − 2", conceptTested = "Subsets counting",
                steps = listOf("2⁴ − 2 = 16 − 2 = 14.")
            ),
        ),
        keyShortcuts = listOf("n(P(A)) = 2ⁿ", "Proper subsets = 2ⁿ − 1", "A − B = A ∩ B'"),
        commonMistakes = listOf("Saying Ø ∈ A vs Ø ⊆ A"),
        frequentlyTested = listOf("3-set Venn counting", "De Morgan simplification", "Power set cardinality")
    ),

    // 4. Relations and Functions
    Chapter(
        id = "math_04", subjectId = SubjectId.MATHEMATICS, number = 4, title = "Relations and Functions",
        subtopics = listOf("Types of Relations", "Domain & Range", "One-One / Onto / Bijective", "GIF & Fractional Part", "Even/Odd & Periodic"),
        simulation = null,
        intro = intro(
            overview = "Functions are the machines of mathematics—mapping every valid input to one exact output. Mastering domain, range, and special functions unlocks all of Calculus.",
            whatItStudies = "Reflexive/symmetric/transitive relations, domain/range rules, floor [x] & fractional {x}, and periodicity.",
            whyImportant = "Critical bridge to Class 11 Limits & Differentiation and all of Class 12 Calculus.",
            applications = listOf("Signal processing", "Algorithm mapping", "Cryptography one-way functions"),
            prerequisites = listOf("Sets", "Basic Mathematics", "Logarithms"),
            connections = listOf("Limits", "Differentiation", "Continuity (Class 12)")
        ),
        concepts = listOf(
            concept(
                id = "math_04_c1", name = "Greatest Integer [x] & Fractional Part {x}",
                simple = "[x] chops down to the integer on the LEFT; {x} keeps the decimal remainder always in [0, 1).",
                scientific = "x = [x] + {x}, where [x] ∈ ℤ ≤ x and 0 ≤ {x} < 1.",
                explanation = "Watch negatives! [−2.3] = −3 (NOT −2!), so {−2.3} = −2.3 − (−3) = 0.7!",
                significance = "Favorite source of tricky JEE limit & continuity jumps.",
                example = "[3.7] = 3, {3.7} = 0.7; [−1.2] = −2, {−1.2} = 0.8.",
                application = "Rounding, periodic sawtooth waves.",
                misconception = "Writing [−2.3] = −2."
            ),
        ),
        laws = listOf(
            law(
                id = "math_04_l1", name = "Equivalence Relation Criteria", scientist = "Standard Set Theory",
                statement = "A relation R on set A is an equivalence relation iff it is Reflexive (aRa), Symmetric (aRb ⇒ bRa), and Transitive (aRb, bRc ⇒ aRc).",
                simple = "Self-loop + Two-way street + Chain shortcut.",
                expression = "R is Reflexive ∧ Symmetric ∧ Transitive",
                conditions = "Checked for ALL elements in set A.",
                limitations = listOf("Missing even one required pair breaks the property"),
                applications = listOf("Modular arithmetic, parallel lines, congruence"),
                specialCase = "Number of reflexive relations on n elements = 2^(n² − n)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_04_f1", chapterId = "math_04", subtopic = "Counting & Periodicity",
                name = "Number of Functions & Standard Periods",
                expr = "Total: nᵐ | One-One: ⁿP_m | Period of sin(ax+b) = 2π/|a| | Period of {x} = 1",
                symbols = mapOf("m" to "Domain size", "n" to "Codomain size"),
                unit = "Count / rad", dim = "[1]",
                conditions = "One-one functions exist only when n ≥ m; for LCM of periods, LCM(a/b, c/d) = LCM(a,c)/HCF(b,d).",
                application = "Counting mappings and finding fundamental periods.",
                recognize = "Keywords: 'domain of √f(x)', 'period of |sin x| + |cos x|'.",
                derivation = listOf("Each of m inputs has n independent choices ⇒ nᵐ."),
                example = example(
                    q = "Find domain of f(x) = 1 / √(9 − x²).",
                    given = "Denominator > 0 ⇒ 9 − x² > 0", req = "Domain",
                    concept = "Domain Rules", formula = "x² < 9",
                    reason = "Square root needs ≥ 0, denominator forbids 0.",
                    sub = "−3 < x < 3", calc = listOf("x ∈ (−3, 3)"),
                    ans = "(−3, 3)", unit = "interval", mistake = "Including ±3 inside closed brackets."
                ),
                mistake = "Giving period of |sin x| as 2π (it is π!).",
                tip = "Even-function shortcut: |sin x|+|cos x| has period π/2 (exception to simple LCM rule!).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_04_q1", chapterId = "math_04", diff = DifficultyLevel.MHT_CET,
                prompt = "The value of [−3.4] + {−3.4} equals:",
                options = listOf("−3.4", "−4.6", "−3.0", "−4.0"),
                correctIdx = 0, hint = "By definition x = [x] + {x} for ALL real numbers!",
                formulaUsed = "[x] + {x} = x", conceptTested = "GIF & fractional part identity",
                steps = listOf("[−3.4] = −4, {−3.4} = 0.6; sum = −4 + 0.6 = −3.4.")
            ),
        ),
        keyShortcuts = listOf("[x] + [−x] = 0 (x∈ℤ), −1 (x∉ℤ)", "Period of |sin x|+|cos x| = π/2"),
        commonMistakes = listOf("Writing [−1.5] = −1 instead of −2", "Forgetting codomain constraints for onto"),
        frequentlyTested = listOf("Equivalence relation counts", "Domain of log + √", "GIF properties")
    ),

    // 5. Trigonometric Ratios and Identities
    Chapter(
        id = "math_05", subjectId = SubjectId.MATHEMATICS, number = 5, title = "Trigonometric Ratios and Identities",
        subtopics = listOf("ASTC Sign Rule", "Compound & Multiple Angles", "Sum-to-Product & Product-to-Sum", "Max/Min of a sin θ + b cos θ", "Conditional Identities"),
        simulation = SimulationType.UNIT_CIRCLE,
        intro = intro(
            overview = "Trigonometry turns circles and waves into pure algebra. Almost every chapter in Class 11–12 Physics and Calculus relies on instant trig fluency.",
            whatItStudies = "Compound angles, double/triple angles, factorization formulas, and optimization of trig expressions.",
            whyImportant = "Saves minutes on every calculus integral and physics derivation.",
            applications = listOf("AC circuits", "SHM & wave interference", "Navigation & surveying"),
            prerequisites = listOf("Right-triangle ratios"),
            connections = listOf("Trigonometric Equations", "Solution of Triangles", "Limits & Differentiation")
        ),
        concepts = listOf(
            concept(
                id = "math_05_c1", name = "ASTC Quadrant Sign Rule",
                simple = "Add Sugar To Coffee — All (+), Sin (+), Tan (+), Cos (+) across Quadrants I, II, III, IV.",
                scientific = "Unit circle point (cos θ, sin θ) dictates sign in each 90° quadrant.",
                explanation = "Odd multiples of 90° (90°±θ, 270°±θ) swap sin↔cos, tan↔cot; even multiples (180°±θ, 360°±θ) keep the function unchanged.",
                significance = "Simplifies any huge angle like sin(750°) in 2 seconds.",
                example = "cos(120°) = cos(90°+30°) = −sin 30° = −1/2.",
                application = "Evaluating inverse & general trig angles.",
                misconception = "Checking sign using the converted function instead of the ORIGINAL function!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_05_l1", name = "Pythagorean & Bounded Range Law", scientist = "Unit Circle Geometry",
                statement = "sin²θ + cos²θ = 1, 1 + tan²θ = sec²θ, 1 + cot²θ = csc²θ; range of a sin θ + b cos θ is [−√(a²+b²), +√(a²+b²)].",
                simple = "Sine and cosine never exceed ±1.",
                expression = "−√(a² + b²) ≤ a sin θ + b cos θ ≤ √(a² + b²)",
                conditions = "Same angle θ inside both terms.",
                limitations = listOf("tan θ and sec θ blow up at odd multiples of π/2"),
                applications = listOf("Finding max/min value of force/height/wave expressions"),
                specialCase = "sec²θ − tan²θ = 1 ⇒ (sec θ + tan θ) = 1 / (sec θ − tan θ)!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_05_f1", chapterId = "math_05", subtopic = "Multiple Angles",
                name = "Double & Triple Angle Power Identities",
                expr = "sin 2A = 2sinAcosA | cos 2A = cos²A−sin²A = 2cos²A−1 = 1−2sin²A | sin 3A = 3sinA−4sin³A",
                symbols = mapOf("A" to "Any real angle"),
                unit = "Pure number", dim = "[1]",
                conditions = "Always valid; tan 2A = 2tanA/(1−tan²A) requires cos 2A ≠ 0.",
                application = "Lowering powers for integration: sin²A = (1−cos2A)/2, cos²A = (1+cos2A)/2.",
                recognize = "Keywords: 'simplify cos²A', 'sin θ·sin(60−θ)·sin(60+θ)'.",
                derivation = listOf("Put B = A in sin(A+B) = sinAcosB + cosAsinB."),
                example = example(
                    q = "Find maximum value of 3 sin θ + 4 cos θ + 7.",
                    given = "a=3, b=4, offset +7", req = "Max value",
                    concept = "Harmonic Addition", formula = "√(a²+b²) + c",
                    reason = "Maximum of 3sinθ + 4cosθ is 5.",
                    sub = "√(9 + 16) + 7", calc = listOf("5 + 7 = 12"),
                    ans = "12", unit = "value", mistake = "Adding |3| + |4| = 7 instead of √(3²+4²) = 5."
                ),
                mistake = "Forgetting sin(60°−θ)·sin θ·sin(60°+θ) = ¼ sin 3θ!",
                tip = "Remember cos 18° & sin 18° = (√5 − 1)/4, cos 36° = (√5 + 1)/4!",
                diff = DifficultyLevel.MHT_CET, comparisonGroup = "trig_identities"
            ),
            formula(
                id = "math_05_f2", chapterId = "math_05", subtopic = "Transformations",
                name = "Sum-to-Product (C–D) & Cosine Product Series",
                expr = "sin C+sin D = 2sin((C+D)/2)cos((C−D)/2) | cos A·cos 2A…cos 2ⁿ⁻¹A = sin(2ⁿA)/(2ⁿ sin A)",
                symbols = mapOf("C, D" to "Any real angles", "n" to "Number of doubled-angle terms"),
                unit = "Pure number", dim = "[1]",
                conditions = "Series shortcut requires sin A ≠ 0.",
                application = "Factoring trig equations and JEE Main cosine product series!",
                recognize = "Product like cos 20°·cos 40°·cos 80°.",
                derivation = listOf("Multiply and divide by 2 sin A and collapse repeatedly using 2sinXcosX = sin 2X."),
                example = example(
                    q = "Evaluate cos 20° · cos 40° · cos 80°.",
                    given = "A = 20°, n = 3", req = "Value",
                    concept = "Cosine Product Shortcut", formula = "sin(2³A)/(2³ sin A)",
                    reason = "Angles double each step.",
                    sub = "sin 160° / (8 sin 20°)", calc = listOf("sin 160° = sin 20° ⇒ 1/8"),
                    ans = "1/8", unit = "value", mistake = "Trying to approximate decimals instead of telescoping."
                ),
                mistake = "Sign trap: cos C − cos D = 2 sin((C+D)/2) sin((D−C)/2) — notice D − C!",
                tip = "Also know: cos 20°·cos 40°·cos 60°·cos 80° = 1/16.",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "trig_identities", rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_05_q1", chapterId = "math_05", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The exact value of sin 10° · sin 50° · sin 70° is:",
                options = listOf("1/4", "1/8", "√3/8", "1/16"),
                correctIdx = 1, hint = "Use sin θ · sin(60−θ) · sin(60+θ) = ¼ sin 3θ with θ = 10°.",
                formulaUsed = "¼ sin 3θ", conceptTested = "Triple-angle product identity",
                steps = listOf("¼ sin(30°) = ¼ × ½ = 1/8.")
            ),
        ),
        keyShortcuts = listOf("sin θ sin(60−θ) sin(60+θ) = ¼ sin 3θ", "sin 18° = (√5−1)/4, cos 36° = (√5+1)/4", "In triangle: tan A + tan B + tan C = tan A·tan B·tan C"),
        commonMistakes = listOf("Mixing D−C sign in cos C − cos D", "Forgetting range of a sin θ + b cos θ uses √(a²+b²)"),
        frequentlyTested = listOf("Cosine doubling product", "Range of trig expressions", "Sum-to-product factorization")
    ),

    // 6. Trigonometric Equations
    Chapter(
        id = "math_06", subjectId = SubjectId.MATHEMATICS, number = 6, title = "Trigonometric Equations",
        subtopics = listOf("Principal Solutions", "General Solutions", "Squaring Trap & Verification", "Graphical Root Counting"),
        simulation = SimulationType.UNIT_CIRCLE,
        intro = intro(
            overview = "Because sine, cosine, and tangent repeat infinitely, every trig equation yields an infinite family of solutions parameterized by integer n.",
            whatItStudies = "Principal solutions in [0, 2π), standard general solution templates, and counting roots in intervals.",
            whyImportant = "High-yield JEE Main & MHT-CET problem type—especially 'number of solutions in [0, 2π]'.",
            applications = listOf("Finding wave node positions", "SHM phase meeting times"),
            prerequisites = listOf("Trigonometric Ratios & Identities"),
            connections = listOf("Physics: SHM & Waves", "Calculus stationary points")
        ),
        concepts = listOf(
            concept(
                id = "math_06_c1", name = "Extraneous Roots from Squaring",
                simple = "Squaring both sides hides minus signs—always plug answers back into the ORIGINAL equation!",
                scientific = "a = b implies a² = b², but a² = b² also introduces solutions to a = −b.",
                explanation = "Also check denominator restrictions (tan θ undefined at odd π/2).",
                significance = "Prevents over-counting roots in JEE numericals.",
                example = "sin θ + cos θ = 1 squared gives sin 2θ = 0; check reveals π and 3π/2 FAIL!",
                application = "Exact root counting.",
                misconception = "Accepting all roots produced after squaring or canceling common factor sin θ."
            ),
        ),
        laws = listOf(
            law(
                id = "math_06_l1", name = "Standard General Solutions (n ∈ ℤ)", scientist = "Trigonometric Periodicity",
                statement = "sin θ = sin α ⇒ θ = nπ + (−1)ⁿα; cos θ = cos α ⇒ θ = 2nπ ± α; tan θ = tan α ⇒ θ = nπ + α.",
                simple = "Use principal value α, then attach the repeating pattern for all integer n.",
                expression = "sin²θ = sin²α ⇔ θ = nπ ± α   (same for cos², tan²!)",
                conditions = "α is chosen as principal solution; n ∈ ℤ.",
                limitations = listOf("Verify solutions satisfy domain of original equation"),
                applications = listOf("Solving every standard trig equation"),
                specialCase = "If sin θ = 0 ⇒ θ = nπ; cos θ = 0 ⇒ θ = (2n+1)π/2."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_06_f1", chapterId = "math_06", subtopic = "Linear Form",
                name = "Solving a cos θ + b sin θ = c",
                expr = "cos(θ − φ) = c / √(a² + b²),   valid iff |c| ≤ √(a² + b²)",
                symbols = mapOf("φ" to "tan⁻¹(b/a) in matching quadrant", "c" to "RHS constant"),
                unit = "rad", dim = "[1]",
                conditions = "No real solution exists if |c| > √(a² + b²)!",
                application = "Solving harmonic equations cleanly without squaring.",
                recognize = "Linear combination like √3 cos θ + sin θ = √2.",
                derivation = listOf("Divide both sides by √(a²+b²) and combine via cos(θ − φ)."),
                example = example(
                    q = "Solve √3 cos θ + sin θ = √2 for general θ.",
                    given = "√(3+1) = 2", req = "General θ",
                    concept = "Divide by √(a²+b²)", formula = "cos(θ − π/6) = 1/√2 = cos(π/4)",
                    reason = "Avoids extraneous roots from squaring.",
                    sub = "θ − π/6 = 2nπ ± π/4", calc = listOf("θ = 2nπ + 5π/12 or 2nπ − π/12"),
                    ans = "2nπ ± π/4 + π/6", unit = "rad", mistake = "Forgetting the minus branch of cos."
                ),
                mistake = "Canceling sin θ from both sides instead of factoring (loses sin θ = 0 roots!).",
                tip = "Always move everything to LHS and factor—never cancel a variable factor!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_06_q1", chapterId = "math_06", diff = DifficultyLevel.MHT_CET,
                prompt = "The number of solutions of sin θ + cos θ = 2 for θ ∈ [0, 2π] is:",
                options = listOf("0", "1", "2", "4"),
                correctIdx = 0, hint = "Max value of sin θ + cos θ is √2 ≈ 1.414.",
                formulaUsed = "|c| ≤ √(a²+b²)", conceptTested = "Existence check",
                steps = listOf("Since 2 > √2, NO real solution exists.")
            ),
        ),
        keyShortcuts = listOf("All three squared forms share θ = nπ ± α", "Never divide out sin θ / cos θ"),
        commonMistakes = listOf("Accepting extraneous roots after squaring", "Missing domain exclusions at π/2"),
        frequentlyTested = listOf("Counting roots in [0, 2π]", "a cos θ + b sin θ = c", "Graphical intersections")
    ),
)
