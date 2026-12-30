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

val mathsPart4: List<Chapter> = listOf(
    // 18. Hyperbola
    Chapter(
        id = "math_18", subjectId = SubjectId.MATHEMATICS, number = 18, title = "Hyperbola",
        subtopics = listOf("Standard Equation", "Conjugate Hyperbola", "Asymptotes", "Rectangular Hyperbola xy = c²", "Tangent & Director Circle"),
        simulation = SimulationType.CONIC_SECTIONS,
        intro = intro(
            overview = "A hyperbola has eccentricity e > 1 and a constant DIFFERENCE of distances to two foci—describing comet flybys, sonic booms, and Boyle's law PV = const!",
            whatItStudies = "Foci, directrices, asymptotes, conjugate eccentricity identity, rectangular hyperbola xy = c², and tangent rules.",
            whyImportant = "High-yield JEE Conics companion to Ellipse (just flip +b² to −b²!).",
            applications = listOf("LORAN hyperbolic navigation", "Cooling tower shapes", "Interstellar comet trajectories"),
            prerequisites = listOf("Ellipse", "Straight Lines"),
            connections = listOf("Physics: Boyle's Law & Rutherford scattering")
        ),
        concepts = listOf(
            concept(
                id = "math_18_c1", name = "Conjugate Hyperbola Identity",
                simple = "Flip +1 to −1 to get the conjugate hyperbola; their reciprocal squared eccentricities always sum to 1!",
                scientific = "If e₁ is eccentricity of x²/a²−y²/b²=1 and e₂ of x²/a²−y²/b²=−1, then 1/e₁² + 1/e₂² = 1.",
                explanation = "Also, Rectangular Hyperbola (a = b) always has e = √2 and perpendicular asymptotes!",
                significance = "One-line killer shortcut in JEE Main.",
                example = "If e₁ = 2, then 1/4 + 1/e₂² = 1 ⇒ e₂ = 2/√3.",
                application = "Solving paired hyperbola questions instantly.",
                misconception = "Forgetting rectangular hyperbola xy = c² always has e = √2!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_18_l1", name = "Hyperbola Difference & Asymptote Law", scientist = "Apollonius",
                statement = "|SP − S'P| = 2a, b² = a²(e² − 1), and asymptotes are y = ±(b/a)x.",
                simple = "Flip b² → −b² in almost every Ellipse formula to get Hyperbola!",
                expression = "y = mx ± √(a²m² − b²),   Director Circle: x² + y² = a² − b²",
                conditions = "Real director circle exists ONLY when a > b (i.e., e < √2!).",
                limitations = listOf("Tangent slope must satisfy a²m² − b² ≥ 0"),
                applications = listOf("Asymptote bounds, hyperbolic mirrors"),
                specialCase = "For xy = c², parametric point is (ct, c/t) and tangent is x/t + yt = 2c."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_18_f1", chapterId = "math_18", subtopic = "Core Hyperbola",
                name = "Hyperbola Master Summary",
                expr = "x²/a²−y²/b²=1 | e=√(1+b²/a²) > 1 | LR=2b²/a | 1/e₁²+1/e₂²=1",
                symbols = mapOf("a" to "Semi-transverse axis", "b" to "Semi-conjugate axis"),
                unit = "units", dim = "[L]",
                conditions = "Foci (±ae, 0), Directrices x = ±a/e.",
                application = "Rapid comparison with Ellipse.",
                recognize = "Opposite signs between x² and y² terms, or xy = c².",
                derivation = listOf("Set b² = a²(e² − 1) ⇒ e = √(1 + b²/a²)."),
                example = example(
                    q = "Find eccentricity of hyperbola 9x² − 16y² = 144.",
                    given = "Divide by 144 ⇒ x²/16 − y²/9 = 1", req = "e",
                    concept = "Hyperbola Eccentricity", formula = "e = √(1 + b²/a²)",
                    reason = "a² = 16, b² = 9.",
                    sub = "√(1 + 9/16) = √(25/16)", calc = listOf("e = 5/4 = 1.25"),
                    ans = "5/4", unit = "—", mistake = "Using 1 − b²/a² instead of 1 + b²/a²."
                ),
                mistake = "Thinking a must be > b in hyperbola (b can be larger than a!).",
                tip = "Ellipse→Hyperbola mnemonic: replace b² by −b² everywhere!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "conics_compare"
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_18_q1", chapterId = "math_18", diff = DifficultyLevel.MHT_CET,
                prompt = "The eccentricity of the rectangular hyperbola xy = 18 is:",
                options = listOf("1", "√2", "2", "√3"),
                correctIdx = 1, hint = "Every rectangular hyperbola has a = b.",
                formulaUsed = "e = √(1 + 1)", conceptTested = "Rectangular hyperbola",
                steps = listOf("e = √(1 + b²/a²) = √2.")
            ),
        ),
        keyShortcuts = listOf("1/e₁² + 1/e₂² = 1", "Rectangular hyperbola e = √2", "Area of triangle formed by tangent to xy=c² and axes = 2c²!"),
        commonMistakes = listOf("Forgetting a > b requirement for real director circle"),
        frequentlyTested = listOf("Conjugate eccentricity", "Rectangular hyperbola xy=c²", "Asymptote angle = 2 tan⁻¹(b/a)")
    ),

    // 19. Limits
    Chapter(
        id = "math_19", subjectId = SubjectId.MATHEMATICS, number = 19, title = "Limits",
        subtopics = listOf("Indeterminate Forms", "Standard Trig/Exp/Log Limits", "L'Hôpital's Rule", "1^∞ Power Shortcut", "Sandwich Theorem & Series Expansion"),
        simulation = SimulationType.QUADRATIC_DERIVATIVE,
        intro = intro(
            overview = "Limits capture what a function approaches even when plugging the point in gives 0/0—unlocking all of Differential and Integral Calculus.",
            whatItStudies = "7 indeterminate forms, standard trig/exp limits, L'Hôpital, 1^∞ e-power rule, and Taylor expansions.",
            whyImportant = "2 high-scoring JEE Main & MHT-CET questions every year!",
            applications = listOf("Instantaneous velocity", "Derivatives & integrals", "Continuous compounding e"),
            prerequisites = listOf("Trigonometry", "Logarithms", "Relations & Functions"),
            connections = listOf("Differentiation", "Continuity & Integrals (Class 12)")
        ),
        concepts = listOf(
            concept(
                id = "math_19_c1", name = "Existence of a Limit (LHL = RHL)",
                simple = "Approaching from the left and from the right must aim at the exact same finite height!",
                scientific = "lim[x→a] f(x) = L iff lim[x→a⁻] f(x) = lim[x→a⁺] f(x) = L (finite).",
                explanation = "Always check LHL vs RHL separately for |x|, [x], {x}, and piecewise definitions!",
                significance = "Prevents false answers at jump discontinuities.",
                example = "lim[x→0] |x|/x does NOT exist (LHL = −1, RHL = +1).",
                application = "Continuity & differentiability checks.",
                misconception = "Thinking f(a) must exist for the limit at x → a to exist!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_19_l1", name = "L'Hôpital's Rule & 1^∞ Form", scientist = "Guillaume de l'Hôpital & Johann Bernoulli",
                statement = "For 0/0 or ∞/∞ forms, lim f/g = lim f'/g'. For 1^∞ form, lim f(x)^g(x) = e^(lim [f(x)−1]·g(x)).",
                simple = "Differentiate top and bottom separately (never quotient rule!) when you get 0/0.",
                expression = "lim[x→0] (sin x)/x = 1,   lim[x→0] (eˣ−1)/x = 1,   lim[x→0] (1+x)^(1/x) = e",
                conditions = "Check indeterminate form BEFORE every application of L'Hôpital!",
                limitations = listOf("Does not handle oscillating functions like sin(1/x)"),
                applications = listOf("Evaluating complex rational, trig, and exponential limits fast"),
                specialCase = "Crucial Taylor series: sin x ≈ x − x³/6, cos x ≈ 1 − x²/2, eˣ ≈ 1 + x + x²/2, ln(1+x) ≈ x − x²/2."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_19_f1", chapterId = "math_19", subtopic = "Core Limits",
                name = "Golden Standard Limits & 1^∞ Shortcut",
                expr = "lim[x→0](1−cosx)/x² = ½ | lim[x→a](xⁿ−aⁿ)/(x−a) = naⁿ⁻¹ | 1^∞: e^(lim g(f−1))",
                symbols = mapOf("x" to "Angle strictly in RADIANS inside trig limits"),
                unit = "—", dim = "[1]",
                conditions = "Never use 1^∞ formula if base limit isn't strictly 1!",
                application = "Solving 90% of JEE Main limit questions in under 30 seconds.",
                recognize = "Expression raises (1 + small) to a huge power (1/x or x→∞).",
                derivation = listOf("Take ln: g(x) ln(1 + (f−1)) ≈ g(x)(f−1), then exponentiate."),
                example = example(
                    q = "Evaluate lim[x→∞] [(x + 3)/(x − 1)]^(2x).",
                    given = "Base → 1, exponent → ∞ (1^∞ form)", req = "Limit",
                    concept = "1^∞ Shortcut", formula = "e^(lim g(x)[f(x)−1])",
                    reason = "Classic indeterminate exponential.",
                    sub = "f−1 = 4/(x−1); multiply by 2x ⇒ 8x/(x−1) → 8", calc = listOf("Answer = e⁸"),
                    ans = "e⁸", unit = "value", mistake = "Forgetting the minus sign in denominator."
                ),
                mistake = "Applying L'Hôpital when the limit is NOT 0/0 or ∞/∞!",
                tip = "For (sin x − x)/x³, Taylor expansion gives −1/6 instantaneously—faster than 3 rounds of L'Hôpital!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_19_q1", chapterId = "math_19", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The value of lim[x→0] (1 − cos 4x) / x² is:",
                options = listOf("2", "4", "8", "16"),
                correctIdx = 2, hint = "Use (1−cos kx)/x² → k²/2.",
                formulaUsed = "lim (1−cos kx)/x² = k²/2", conceptTested = "Standard trig limit",
                steps = listOf("4² / 2 = 16 / 2 = 8.")
            ),
        ),
        keyShortcuts = listOf("1^∞ → exp(lim g(f−1))", "(1−cos kx)/x² → k²/2", "Taylor: sin x ≈ x − x³/6, tan x ≈ x + x³/3"),
        commonMistakes = listOf("Using quotient rule instead of top'/bottom' in L'Hôpital", "Leaving trig angle in degrees"),
        frequentlyTested = listOf("1^∞ exponential limits", "LHL vs RHL for [x] and |x|", "Series expansion cancellations")
    ),

    // 20. Differentiation
    Chapter(
        id = "math_20", subjectId = SubjectId.MATHEMATICS, number = 20, title = "Differentiation",
        subtopics = listOf("First Principle", "Product, Quotient & Chain Rule", "Implicit & Parametric", "Logarithmic Differentiation", "Higher-Order Derivatives"),
        simulation = SimulationType.QUADRATIC_DERIVATIVE,
        intro = intro(
            overview = "Differentiation measures the exact instantaneous rate of change of any curve—giving tangents, velocities, optimization, and sensitivity.",
            whatItStudies = "Standard derivative rules, chain rule, implicit/parametric derivatives, logarithmic differentiation of f(x)^g(x).",
            whyImportant = "Used every single day in both Class 11–12 Mathematics AND Physics!",
            applications = listOf("Tangent slopes & optimization", "AI gradient descent training", "Physics velocity/acceleration"),
            prerequisites = listOf("Limits", "Trigonometry", "Logarithms"),
            connections = listOf("Class 12 Applications of Derivatives & Integration", "Physics Kinematics")
        ),
        concepts = listOf(
            concept(
                id = "math_20_c1", name = "Logarithmic Differentiation",
                simple = "When a variable sits in BOTH the base and exponent (like xˣ), take ln first to drop the exponent down!",
                scientific = "For y = f(x)^g(x), ln y = g(x) ln f(x) ⇒ y' = y [g' ln f + g·(f'/f)].",
                explanation = "Also turns giant products/quotients into simple additions before differentiating.",
                significance = "Prevents treating xˣ like xⁿ or aˣ!",
                example = "d(xˣ)/dx = xˣ(1 + ln x).",
                application = "Solving nested power & product derivatives.",
                misconception = "Writing d(xˣ)/dx = x·xˣ⁻¹ (completely wrong!)."
            ),
        ),
        laws = listOf(
            law(
                id = "math_20_l1", name = "Product, Quotient & Chain Rules", scientist = "Gottfried Leibniz & Isaac Newton",
                statement = "(uv)' = u'v + uv'; (u/v)' = (u'v − uv')/v²; d[f(g(x))]/dx = f'(g(x))·g'(x).",
                simple = "Peel composite functions from outside to inside like onion layers.",
                expression = "d(u/v)/dx = (v·du/dx − u·dv/dx) / v²",
                conditions = "Functions differentiable at x; v ≠ 0 for quotient rule.",
                limitations = listOf("Sharp corners like |x| at x = 0 are continuous yet NOT differentiable"),
                applications = listOf("Tangent slopes, related rates, physics chain rules"),
                specialCase = "Parametric: dy/dx = (dy/dt)/(dx/dt); d²y/dx² = [d(dy/dx)/dt] ÷ (dx/dt)!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_20_f1", chapterId = "math_20", subtopic = "Standard Derivatives",
                name = "Core Derivative Toolkit",
                expr = "d(xⁿ)=nxⁿ⁻¹ | d(eˣ)=eˣ | d(aˣ)=aˣlna | d(lnx)=1/x | d(sinx)=cosx | d(tanx)=sec²x",
                symbols = mapOf("x" to "Angle in RADIANS for trig"),
                unit = "dy/dx", dim = "[y][x]⁻¹",
                conditions = "Inverse trig: d(sin⁻¹x) = 1/√(1−x²), d(tan⁻¹x) = 1/(1+x²).",
                application = "Core calculus toolkit across PCM.",
                recognize = "Keywords: 'slope of tangent', 'rate of change', 'dy/dx'.",
                derivation = listOf("First principle definition: f'(x) = lim[h→0] [f(x+h) − f(x)]/h."),
                example = example(
                    q = "Find dy/dx for y = sin(x² + 3x) at x = 0.",
                    given = "Composite function", req = "dy/dx at x = 0",
                    concept = "Chain Rule", formula = "cos(u) · du/dx",
                    reason = "Differentiate outer sin, multiply by inner derivative.",
                    sub = "cos(x²+3x) · (2x + 3)", calc = listOf("At x=0: cos(0) × 3 = 3"),
                    ans = "3", unit = "slope", mistake = "Forgetting to multiply by (2x + 3)."
                ),
                mistake = "Parametric 2nd derivative trap: d²y/dx² is NOT y''(t)/x''(t)! Always divide by dx/dt!",
                tip = "Remember d(aˣ)/dx = aˣ ln a (don't drop ln a!).",
                diff = DifficultyLevel.FOUNDATION
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_20_q1", chapterId = "math_20", diff = DifficultyLevel.MHT_CET,
                prompt = "If y = xˣ (x > 0), then dy/dx equals:",
                options = listOf("x · xˣ⁻¹", "xˣ ln x", "xˣ (1 + ln x)", "xˣ / (1 + ln x)"),
                correctIdx = 2, hint = "Take natural log on both sides first.",
                formulaUsed = "Logarithmic differentiation", conceptTested = "Variable-base power rule",
                steps = listOf("ln y = x ln x", "(1/y)y' = ln x + x(1/x) = 1 + ln x", "y' = xˣ(1 + ln x).")
            ),
        ),
        keyShortcuts = listOf("d(xˣ)/dx = xˣ(1 + ln x)", "d(√x)/dx = 1/(2√x)", "d²y/dx² (parametric) = (dy'/dt) / (dx/dt)"),
        commonMistakes = listOf("Writing d²y/dx² = y''(t)/x''(t)", "Treating xˣ as x·xˣ⁻¹"),
        frequentlyTested = listOf("Chain rule & implicit", "Logarithmic differentiation", "Parametric 2nd derivative")
    ),

    // 21. Statistics
    Chapter(
        id = "math_21", subjectId = SubjectId.MATHEMATICS, number = 21, title = "Statistics",
        subtopics = listOf("Mean, Median & Mode", "Mean Deviation", "Variance & Standard Deviation", "Change of Origin & Scale", "Coefficient of Variation"),
        simulation = null,
        intro = intro(
            overview = "Quantifies center and spread of real-world data—and is one of the easiest, highest-probability guaranteed marks in JEE Main!",
            whatItStudies = "Variance σ², standard deviation σ, mean deviation, linear transformation rules, and CV comparison.",
            whyImportant = "1 guaranteed numerical/MCQ in nearly EVERY single JEE Main shift!",
            applications = listOf("Exam percentile scaling", "Financial risk/volatility", "Quality control tolerances"),
            prerequisites = listOf("Sequences & Series (∑k, ∑k²)"),
            connections = listOf("Probability")
        ),
        concepts = listOf(
            concept(
                id = "math_21_c1", name = "Effect of Shift & Scale on Mean vs Variance",
                simple = "Adding constant b shifts the Mean by +b, but leaves Variance & SD completely UNCHANGED!",
                scientific = "If yᵢ = axᵢ + b: ȳ = ax̄ + b, σ_y = |a|σ_x, and Var(y) = a²·Var(x).",
                explanation = "Shifting all marks up by 5 moves the average +5, yet the spread stays identical!",
                significance = "Solves transformation MCQs in 3 seconds.",
                example = "If Var(x) = 4 and y = 3x − 10, then Var(y) = 3² × 4 = 36!",
                application = "Simplifying big numbers by subtracting assumed mean first.",
                misconception = "Multiplying variance by a instead of a²!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_21_l1", name = "Minimum Mean Deviation Property", scientist = "Classical Statistics",
                statement = "Mean deviation ∑|xᵢ − A|/n is minimum when measured from the MEDIAN; ∑(xᵢ − A)²/n is minimum when measured from the MEAN.",
                simple = "Median minimizes absolute errors; Mean minimizes squared errors!",
                expression = "σ² = (∑xᵢ² / n) − (x̄)²",
                conditions = "Population variance uses n; sample variance uses n − 1 (JEE uses n).",
                limitations = listOf("Sensitive to extreme outliers"),
                applications = listOf("Combined variance of two datasets"),
                specialCase = "Variance of first n natural numbers (1, 2, …, n) = (n² − 1) / 12!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_21_f1", chapterId = "math_21", subtopic = "Dispersion",
                name = "Variance, Standard Deviation & CV",
                expr = "σ² = (∑xᵢ²/n) − x̄²,   Var(1..n) = (n²−1)/12,   CV = (σ / x̄) × 100%",
                symbols = mapOf("σ" to "Standard deviation", "CV" to "Lower CV = more consistent!"),
                unit = "Same unit as x (SD)", dim = "[x]",
                conditions = "Always use x̄ = ∑xᵢ/n.",
                application = "Fastest JEE Main variance calculation & missing-observation problems.",
                recognize = "Keywords: 'variance', 'standard deviation', 'more consistent batsman'.",
                derivation = listOf("Expand ∑(xᵢ − x̄)²/n = ∑xᵢ²/n − 2x̄∑xᵢ/n + x̄² = ∑xᵢ²/n − x̄²."),
                example = example(
                    q = "Find variance of the first 7 natural numbers (1, 2, …, 7).",
                    given = "n = 7", req = "σ²",
                    concept = "Natural Numbers Variance", formula = "σ² = (n² − 1) / 12",
                    reason = "Saves summing 7 squares manually.",
                    sub = "(49 − 1) / 12", calc = listOf("48 / 12 = 4 (SD σ = 2)"),
                    ans = "4", unit = "units²", mistake = "Giving SD = 2 when variance = 4 was asked."
                ),
                mistake = "Confusing variance (σ²) with standard deviation (σ).",
                tip = "Note: For ANY two combined sets, σ²_comb = [n₁(σ₁²+d₁²) + n₂(σ₂²+d₂²)]/(n₁+n₂) where dᵢ = x̄ᵢ − x̄_comb.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            numerical(
                id = "math_21_q1", chapterId = "math_21", diff = DifficultyLevel.JEE_MAIN,
                prompt = "If the variance of a dataset is 9, find the variance when every observation is multiplied by 2 and then increased by 5.",
                answer = "36", hint = "Adding 5 has zero effect; multiplying by 2 scales variance by 2².",
                formulaUsed = "Var(ax + b) = a² Var(x)", conceptTested = "Scale & shift variance",
                steps = listOf("Var_new = 2² × 9 = 4 × 9 = 36.")
            ),
        ),
        keyShortcuts = listOf("Var(1..n) = (n² − 1)/12", "Var(ax+b) = a²Var(x)", "Lower CV = more consistent"),
        commonMistakes = listOf("Scaling variance by a instead of a²", "Adding b to variance"),
        frequentlyTested = listOf("Missing observations mean & variance", "Combined variance", "Shift/scale transformations")
    ),

    // 22. Probability
    Chapter(
        id = "math_22", subjectId = SubjectId.MATHEMATICS, number = 22, title = "Probability",
        subtopics = listOf("Classical & Axiomatic Probability", "Addition Theorem", "Conditional Probability", "Independent vs Mutually Exclusive", "Total Probability & Bayes' Theorem"),
        simulation = null,
        intro = intro(
            overview = "Probability puts rigorous numbers on uncertainty—from card games and medical tests to quantum wavefunctions and machine learning.",
            whatItStudies = "Sample spaces, conditional probability, independence, Total Probability law, and Bayes' theorem.",
            whyImportant = "2 high-weightage questions in JEE Main/Advanced and MHT-CET!",
            applications = listOf("Medical diagnostic accuracy", "Spam filters & AI inference", "Weather & insurance risk"),
            prerequisites = listOf("Sets", "Permutations & Combinations"),
            connections = listOf("Statistics", "Class 12 Probability Distributions")
        ),
        concepts = listOf(
            concept(
                id = "math_22_c1", name = "Independent vs Mutually Exclusive",
                simple = "Mutually exclusive = can't happen together (P(A∩B)=0). Independent = one happening doesn't change odds of the other (P(A∩B)=P(A)P(B))!",
                scientific = "For non-zero events, mutually exclusive events can NEVER be independent!",
                explanation = "If A happens and B becomes impossible, A clearly affected B—so they are maximally dependent!",
                significance = "Top conceptual trap in JEE & MHT-CET.",
                example = "Rolling a 2 and rolling a 5 on one die are mutually exclusive (not independent).",
                application = "Multi-step coin/dice/ball draws.",
                misconception = "Thinking 'independent' means 'disjoint / mutually exclusive'."
            ),
        ),
        laws = listOf(
            law(
                id = "math_22_l1", name = "Bayes' Theorem", scientist = "Thomas Bayes",
                statement = "Reverses conditional probability: updates prior belief P(Eᵢ) given observed evidence A.",
                simple = "Target branch divided by ALL branches leading to the observed result.",
                expression = "P(Eᵢ | A) = [P(Eᵢ)·P(A | Eᵢ)] / ∑ [P(Eⱼ)·P(A | Eⱼ)]",
                conditions = "E₁, E₂, …, Eₙ form a mutually exclusive, exhaustive partition of sample space.",
                limitations = listOf("Requires accurate prior probabilities P(Eᵢ)"),
                applications = listOf("Urn selection after drawing a red ball, false-positive medical tests"),
                specialCase = "Denominator alone is the Law of Total Probability P(A)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_22_f1", chapterId = "math_22", subtopic = "Core Probability",
                name = "Addition, Conditional & Independent Rules",
                expr = "P(A∪B) = P(A)+P(B)−P(A∩B) | P(A|B) = P(A∩B)/P(B) | Indep: P(A∩B)=P(A)P(B)",
                symbols = mapOf("P(A|B)" to "Probability of A given B occurred", "P(A')" to "1 − P(A)"),
                unit = "Pure number ∈ [0, 1]", dim = "[1]",
                conditions = "For 'at least one succeeds': 1 − P(all fail) = 1 − P(A')P(B')…!",
                application = "Solving dice, urn, card, and exam-solving probability questions.",
                recognize = "Keywords: 'at least one', 'given that', 'find probability it came from bag II'.",
                derivation = listOf("Restricting sample space to B scales overlap by 1/P(B)."),
                example = example(
                    q = "A solves a problem with P=1/2, B with P=1/3 independently. Find P(problem is solved).",
                    given = "P(A)=1/2, P(B)=1/3", req = "P(A∪B)",
                    concept = "Complement Trick", formula = "1 − P(A')·P(B')",
                    reason = "Solved means at least one solves it!",
                    sub = "1 − (1/2)(2/3)", calc = listOf("1 − 1/3 = 2/3"),
                    ans = "2/3", unit = "probability", mistake = "Adding 1/2 + 1/3 = 5/6 (double-counts both solving!)."
                ),
                mistake = "Confusing 'at least one' with simple addition P(A) + P(B).",
                tip = "For Bayes' Theorem, ALWAYS draw a 2-level probability tree first—zero chance of mistake!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_22_q1", chapterId = "math_22", diff = DifficultyLevel.MHT_CET,
                prompt = "Two fair dice are thrown. The probability that their sum is 7 is:",
                options = listOf("1/12", "1/6", "5/36", "7/36"),
                correctIdx = 1, hint = "Count pairs summing to 7 out of 36.",
                formulaUsed = "Favourable / Total", conceptTested = "Two-dice sum",
                steps = listOf("Pairs: (1,6),(2,5),(3,4),(4,3),(5,2),(6,1) = 6 pairs ⇒ 6/36 = 1/6.")
            ),
        ),
        keyShortcuts = listOf("P(at least one) = 1 − P(none)", "Probability sum of 7 on 2 dice = 6/36 = 1/6 (highest!)", "Bayes = Target branch / Total branches"),
        commonMistakes = listOf("Confusing independent with mutually exclusive"),
        frequentlyTested = listOf("Bayes' theorem urns", "Complement 'at least one'", "Conditional probability")
    ),
)
