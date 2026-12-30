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

val mathsPart2: List<Chapter> = listOf(
    // 7. Solution of Triangles
    Chapter(
        id = "math_07", subjectId = SubjectId.MATHEMATICS, number = 7, title = "Solution of Triangles",
        subtopics = listOf("Sine & Cosine Rules", "Projection & Half-Angle", "Area, Circumradius R & Inradius r", "Exradii r₁, r₂, r₃"),
        simulation = null,
        intro = intro(
            overview = "Connects every side, angle, altitude, circumcircle, and incircle of a triangle into sleek symmetric formulas.",
            whatItStudies = "Sine/cosine/tangent rules, Heron's area, R, r, r₁–r₃, and geometric centers.",
            whyImportant = "High-yield MHT-CET & JEE Advanced geometry shortcuts.",
            applications = listOf("Land surveying & triangulation", "GPS distance calculations", "Structural trusses"),
            prerequisites = listOf("Trigonometric Ratios & Identities"),
            connections = listOf("Vectors", "Complex Numbers (geometry)")
        ),
        concepts = listOf(
            concept(
                id = "math_07_c1", name = "Circumradius (R) & Inradius (r)",
                simple = "R circles all 3 outer corners; r tucks snugly inside touching all 3 sides.",
                scientific = "R = abc / (4Δ) = a / (2 sin A); r = Δ / s = (s − a)tan(A/2).",
                explanation = "Always satisfies Euler's inequality R ≥ 2r, with equality strictly for equilateral triangles!",
                significance = "Unifies triangle metric problems.",
                example = "In a 3-4-5 right triangle: Δ=6, s=6 ⇒ r = 1, R = 5/2 = 2.5.",
                application = "Solving optical prism & mechanical truss triangles.",
                misconception = "Forgetting R = c/2 in a right triangle."
            ),
        ),
        laws = listOf(
            law(
                id = "math_07_l1", name = "Sine & Cosine Laws", scientist = "Classical Trigonometry",
                statement = "a/sin A = b/sin B = c/sin C = 2R, and c² = a² + b² − 2ab cos C.",
                simple = "Side length tracks opposite sine; Cosine rule generalizes Pythagoras.",
                expression = "cos A = (b² + c² − a²) / (2bc)",
                conditions = "Any triangle with sides a, b, c opposite angles A, B, C.",
                limitations = listOf("Ambiguous SSA case may produce 0, 1, or 2 valid triangles"),
                applications = listOf("Resolving forces & computing resultant vectors"),
                specialCase = "If C = 90°, Cosine rule reduces to Pythagoras c² = a² + b²."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_07_f1", chapterId = "math_07", subtopic = "Area & Radii",
                name = "Area, R, r & Exradius Identities",
                expr = "Δ = ½ab sin C = √[s(s−a)(s−b)(s−c)],   R = abc/(4Δ),   r = Δ/s",
                symbols = mapOf("s" to "(a+b+c)/2 semi-perimeter", "Δ" to "Area"),
                unit = "sq units / units", dim = "[L²]/[L]",
                conditions = "Strict triangle inequality: a + b > c.",
                application = "Finding radii, altitudes, and angle bisectors.",
                recognize = "Problem mixes R, r, s, Δ, a, b, c.",
                derivation = listOf("Split triangle into 3 sub-triangles from incenter: Δ = ½r(a+b+c) = rs."),
                example = example(
                    q = "Find R and r for sides 6, 8, 10.",
                    given = "Right triangle: a=6, b=8, c=10", req = "R, r",
                    concept = "Triangle Radii", formula = "R = c/2, r = Δ/s",
                    reason = "Δ = ½(6)(8) = 24, s = 12.",
                    sub = "R = 10/2, r = 24/12", calc = listOf("R = 5, r = 2"),
                    ans = "R = 5, r = 2", unit = "units", mistake = "Forgetting s is half the perimeter."
                ),
                mistake = "Swapping 1/r = 1/r₁ + 1/r₂ + 1/r₃.",
                tip = "Note: r = 4R sin(A/2)sin(B/2)sin(C/2)!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_07_q1", chapterId = "math_07", diff = DifficultyLevel.JEE_MAIN,
                prompt = "In any triangle ABC, if a cos B = b cos A, then the triangle is:",
                options = listOf("Right-angled", "Isosceles", "Equilateral", "Scalene"),
                correctIdx = 1, hint = "Substitute a = 2R sin A, b = 2R sin B.",
                formulaUsed = "Sine rule", conceptTested = "Triangle classification",
                steps = listOf("sin A cos B − cos A sin B = 0 ⇒ sin(A−B) = 0 ⇒ A = B ⇒ Isosceles.")
            ),
        ),
        keyShortcuts = listOf("1/r = 1/r₁ + 1/r₂ + 1/r₃", "R ≥ 2r always", "Δ = ½ab sin C"),
        commonMistakes = listOf("Ignoring ambiguous 2-triangle SSA case"),
        frequentlyTested = listOf("Sine/cosine substitutions", "R and r ratios", "Angle/side relations")
    ),

    // 8. Complex Numbers
    Chapter(
        id = "math_08", subjectId = SubjectId.MATHEMATICS, number = 8, title = "Complex Numbers",
        subtopics = listOf("Algebra & Conjugate", "Modulus & Argument", "Euler Form re^(iθ)", "De Moivre's Theorem", "Cube Roots of Unity (ω)", "Rotation Theorem"),
        simulation = null,
        intro = intro(
            overview = "Adding i = √(−1) unlocks the full 2D Argand plane, turning rotations, circles, and polynomial roots into effortless algebra.",
            whatItStudies = "Polar/Euler representation, De Moivre powers, cube roots of unity, and complex geometry loci.",
            whyImportant = "High-yield JEE Main & Advanced favorite with clean visual tricks.",
            applications = listOf("AC impedance phasors", "Signal FFT transforms", "Fractals & quantum waves"),
            prerequisites = listOf("Trigonometric Identities", "Vectors"),
            connections = listOf("Quadratic Equations", "Circles & Straight Lines")
        ),
        concepts = listOf(
            concept(
                id = "math_08_c1", name = "Cube Roots of Unity (1, ω, ω²)",
                simple = "Three equally spaced arrows at 0°, 120°, 240° on the unit circle whose sum is zero!",
                scientific = "Solutions to z³ = 1: ω = (−1 + i√3)/2, obeying ω³ = 1 and 1 + ω + ω² = 0.",
                explanation = "Also conjugates: ω̄ = ω²! Powers cycle cleanly mod 3.",
                significance = "Collapses high-degree JEE algebraic sums instantly.",
                example = "ω³⁰ + ω³¹ + ω³² = 1 + ω + ω² = 0.",
                application = "Equilateral triangle vertices z₁² + z₂² + z₃² = z₁z₂ + z₂z₃ + z₃z₁.",
                misconception = "Forgetting 1 + ω + ω² = 0 works ONLY when exponents differ by 1 mod 3!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_08_l1", name = "Euler's Formula & De Moivre's Theorem", scientist = "Leonhard Euler & Abraham de Moivre",
                statement = "e^(iθ) = cos θ + i sin θ, and (cos θ + i sin θ)ⁿ = cos(nθ) + i sin(nθ).",
                simple = "Multiplying complex numbers multiplies lengths and ADDS angles!",
                expression = "z = r·e^(iθ),   zⁿ = rⁿ·e^(inθ)",
                conditions = "n ∈ ℤ (for fractional n, yields multiple roots).",
                limitations = listOf("Always write complex number in cos θ + i sin θ form first!"),
                applications = listOf("Computing (1+i)²⁰, rotating vectors by angle α"),
                specialCase = "Euler's identity: e^(iπ) + 1 = 0."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_08_f1", chapterId = "math_08", subtopic = "Geometry & Loci",
                name = "Modulus, Conjugate & Classic Argand Loci",
                expr = "|z|² = z·z̄ | |z−z₀|=R (Circle) | |z−z₁|=|z−z₂| (⊥ Bisector) | |z−z₁|+|z−z₂|=2a (Ellipse)",
                symbols = mapOf("z = x + iy" to "Complex point", "z̄ = x − iy" to "Complex conjugate"),
                unit = "—", dim = "[1]",
                conditions = "For ellipse, 2a > |z₁ − z₂|.",
                application = "Reading off geometric shapes directly from complex equations.",
                recognize = "Equations containing |z − a|, arg((z−z₁)/(z−z₂)).",
                derivation = listOf("Distance on Argand plane between z and z₁ equals |z − z₁|."),
                example = example(
                    q = "Find |1 + i|¹⁰ and its argument.",
                    given = "z = 1 + i ⇒ r = √2, θ = π/4", req = "z¹⁰",
                    concept = "De Moivre's Theorem", formula = "zⁿ = rⁿ e^(inθ)",
                    reason = "Polar form handles high powers effortlessly.",
                    sub = "(√2)¹⁰ · e^(i·10π/4)", calc = listOf("2⁵ = 32; 5π/2 ≡ π/2 ⇒ 32i"),
                    ans = "32i", unit = "complex", mistake = "Trying to expand (1+i)¹⁰ binomially."
                ),
                mistake = "Thinking inequalities exist between complex numbers (e.g., 2+i > 1+i is meaningless!).",
                tip = "Remember |z₁ + z₂|² + |z₁ − z₂|² = 2(|z₁|² + |z₂|²) (Parallelogram law)!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_08_q1", chapterId = "math_08", diff = DifficultyLevel.MHT_CET,
                prompt = "If ω is a non-real cube root of unity, then (1 + ω − ω²)³ equals:",
                options = listOf("0", "−8", "8", "1"),
                correctIdx = 1, hint = "Substitute 1 + ω = −ω².",
                formulaUsed = "1 + ω + ω² = 0", conceptTested = "Cube roots of unity",
                steps = listOf("1 + ω − ω² = −ω² − ω² = −2ω²", "(−2ω²)³ = −8ω⁶ = −8(1) = −8.")
            ),
        ),
        keyShortcuts = listOf("i⁴ⁿ = 1, sum of 4 consecutive powers of i = 0", "|z|² = z·z̄", "Rotation: (z₃−z₁)/(z₂−z₁) = (|z₃−z₁|/|z₂−z₁|)·e^(iθ)"),
        commonMistakes = listOf("Forgetting arg lies in (−π, π] principal range", "Comparing complex numbers with < or >"),
        frequentlyTested = listOf("Cube roots of unity ω", "Locus of z", "Rotation theorem")
    ),

    // 9. Quadratic Equations
    Chapter(
        id = "math_09", subjectId = SubjectId.MATHEMATICS, number = 9, title = "Quadratic Equations",
        subtopics = listOf("Vieta's Formulas", "Discriminant & Nature of Roots", "Graph & Vertex", "Common Roots", "Location of Roots"),
        simulation = SimulationType.QUADRATIC_DERIVATIVE,
        intro = intro(
            overview = "Parabolas and quadratic equations are the gateway to algebraic problem solving—linking roots, symmetry, optimization, and inequalities.",
            whatItStudies = "Vieta's relations, discriminant D, vertex/range of quadratics, common root tests, and root placement conditions.",
            whyImportant = "Appears directly AND indirectly inside almost every JEE paper!",
            applications = listOf("Projectile apex/landing times", "Chemical equilibrium ICE tables", "Profit optimization"),
            prerequisites = listOf("Basic Mathematics"),
            connections = listOf("Parabola", "Differentiation", "Complex Numbers")
        ),
        concepts = listOf(
            concept(
                id = "math_09_c1", name = "Always-Positive / Always-Negative Quadratic",
                simple = "A parabola floating completely above the x-axis never touches zero: opens UP (a > 0) and NO real roots (D < 0).",
                scientific = "ax² + bx + c > 0 ∀ x ∈ ℝ  ⇔  a > 0 AND D = b² − 4ac < 0.",
                explanation = "Similarly, ax² + bx + c < 0 ∀ x ∈ ℝ ⇔ a < 0 and D < 0.",
                significance = "Instant condition for parameter range problems.",
                example = "x² + x + 1 > 0 for all real x since a=1>0 and D = 1−4 = −3 < 0.",
                application = "Solving domain/range inequalities.",
                misconception = "Checking only D < 0 while forgetting to verify a > 0."
            ),
        ),
        laws = listOf(
            law(
                id = "math_09_l1", name = "Vieta's Sum & Product Theorem", scientist = "François Viète",
                statement = "For ax² + bx + c = 0 with roots α, β: α + β = −b/a and αβ = c/a.",
                simple = "Coefficients encode root sums & products without ever solving the roots!",
                expression = "x² − Sx + P = 0,   |α − β| = √D / |a|",
                conditions = "a ≠ 0; extends symmetrically to cubics and degree-n polynomials.",
                limitations = listOf("Irrational conjugate roots p±√q require rational coefficients; complex p±iq require real coefficients"),
                applications = listOf("Newton's sum for αⁿ + βⁿ, forming transformed equations"),
                specialCase = "Cubic ax³+bx²+cx+d=0: ∑α = −b/a, ∑αβ = c/a, αβγ = −d/a."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_09_f1", chapterId = "math_09", subtopic = "Vertex & Roots",
                name = "Quadratic Formula, Vertex & Difference of Roots",
                expr = "x = (−b ± √D)/(2a),   Vertex = (−b/2a, −D/4a),   |α − β| = √D / |a|",
                symbols = mapOf("D" to "b² − 4ac (Discriminant)"),
                unit = "—", dim = "[1]",
                conditions = "D > 0 (2 distinct real), D = 0 (equal real), D < 0 (complex conjugates).",
                application = "Finding maximum/minimum value of y = ax² + bx + c instantly.",
                recognize = "Asks min/max value of a quadratic or distance between its roots.",
                derivation = listOf("Complete square: a(x + b/2a)² − D/(4a)."),
                example = example(
                    q = "Find minimum value of y = 2x² − 8x + 11.",
                    given = "a=2 > 0, b=−8, c=11", req = "y_min",
                    concept = "Parabola Vertex", formula = "y_min = −D / (4a)",
                    reason = "Opens upward so vertex is global minimum.",
                    sub = "D = 64 − 88 = −24 ⇒ −(−24)/8", calc = listOf("y_min = 3 (at x = 2)"),
                    ans = "3", unit = "value", mistake = "Confusing x_vertex = 2 with y_min = 3."
                ),
                mistake = "Forgetting |a| in |α − β| = √D / |a|.",
                tip = "Note: For location of roots around number k, check the trio: (1) D ≥ 0, (2) a·f(k) > 0, (3) −b/(2a) vs k!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_09_q1", chapterId = "math_09", diff = DifficultyLevel.JEE_MAIN,
                prompt = "For what values of k is x² − kx + 9 > 0 for all real x?",
                options = listOf("k > 6", "−6 < k < 6", "k < −6 or k > 6", "−3 < k < 3"),
                correctIdx = 1, hint = "Require a > 0 (already 1) and D < 0.",
                formulaUsed = "D = b² − 4ac < 0", conceptTested = "Positive definite quadratic",
                steps = listOf("k² − 36 < 0 ⇒ k² < 36 ⇒ −6 < k < 6.")
            ),
        ),
        keyShortcuts = listOf("Newton's sum: if Sₙ = αⁿ + βⁿ, then aSₙ + bSₙ₋₁ + cSₙ₋₂ = 0!", "Common root condition: (c₁a₂−c₂a₁)² = (b₁c₂−b₂c₁)(a₁b₂−a₂b₁)"),
        commonMistakes = listOf("Dropping a > 0 check in always-positive problems"),
        frequentlyTested = listOf("Newton's sum shortcut", "Location of roots", "Range of rational quadratic")
    ),

    // 10. Sequences and Series
    Chapter(
        id = "math_10", subjectId = SubjectId.MATHEMATICS, number = 10, title = "Sequences and Series",
        subtopics = listOf("AP, GP & HP", "AGP Series", "AM ≥ GM ≥ HM Inequality", "Method of Differences", "Summation of n, n², n³"),
        simulation = null,
        intro = intro(
            overview = "Spotting patterns turns daunting sums into single-line formulas—and AM–GM instantly solves dozens of JEE optimization problems!",
            whatItStudies = "Arithmetic, geometric, harmonic, arithmetico-geometric progressions, telescoping sums, and mean inequalities.",
            whyImportant = "2 questions almost guaranteed in JEE Main and MHT-CET!",
            applications = listOf("Compound interest & EMI loans", "Infinite bounce distances", "Finding min/max without calculus"),
            prerequisites = listOf("Basic Algebra"),
            connections = listOf("Binomial Theorem", "Limits", "Physics: Collision bounces")
        ),
        concepts = listOf(
            concept(
                id = "math_10_c1", name = "AM ≥ GM ≥ HM Inequality",
                simple = "For positive numbers, Arithmetic Mean is always ≥ Geometric Mean ≥ Harmonic Mean.",
                scientific = "(a₁+…+aₙ)/n ≥ (a₁…aₙ)^(1/n) ≥ n / (∑ 1/aᵢ), equality iff all aᵢ are equal!",
                explanation = "Whenever a question gives a positive sum or product and asks for min/max, try AM–GM before calculus!",
                significance = "Instant shortcut for x + 1/x ≥ 2 and optimization.",
                example = "For x > 0: x + 4/x ≥ 2√(x · 4/x) = 4 (equality at x = 2).",
                application = "Minimization problems in algebra & physics.",
                misconception = "Applying AM–GM to negative numbers (strictly positive reals ONLY!)."
            ),
        ),
        laws = listOf(
            law(
                id = "math_10_l1", name = "Relation Between AM, GM & HM", scientist = "Classical Means",
                statement = "For two positive numbers a and b: GM² = AM × HM.",
                simple = "AM, GM, HM themselves form a Geometric Progression!",
                expression = "G² = A · H,   A ≥ G ≥ H",
                conditions = "Positive real numbers.",
                limitations = listOf("Exact equality G²=AH holds specifically for TWO numbers"),
                applications = listOf("Quickly finding missing mean when two are known"),
                specialCase = "If AP common difference d = 0, then A = G = H."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_10_f1", chapterId = "math_10", subtopic = "Progressions & Sums",
                name = "AP, GP & Standard Natural Number Sums",
                expr = "S_AP = n/2[2a+(n−1)d] | S_∞(GP) = a/(1−r) (|r|<1) | ∑k² = n(n+1)(2n+1)/6",
                symbols = mapOf("a" to "First term", "d" to "Common diff", "r" to "Common ratio"),
                unit = "—", dim = "[1]",
                conditions = "Infinite GP converges strictly when |r| < 1.",
                application = "Summing finite/infinite series and telescoping V_n differences.",
                recognize = "Repeating decimals, series of squares/cubes, ∑ 1/[k(k+1)].",
                derivation = listOf("∑k = n(n+1)/2; ∑k³ = [n(n+1)/2]²."),
                example = example(
                    q = "Find minimum value of f(x) = 3x + 27/x for x > 0.",
                    given = "x > 0, both terms positive", req = "f_min",
                    concept = "AM ≥ GM", formula = "(A+B)/2 ≥ √(AB)",
                    reason = "Product cancels x neatly!",
                    sub = "3x + 27/x ≥ 2√(81)", calc = listOf("2 × 9 = 18 (at x = 3)"),
                    ans = "18", unit = "value", mistake = "Forgetting to multiply √(AB) by 2."
                ),
                mistake = "Using a/(1−r) when |r| ≥ 1.",
                tip = "Telescoping: 1/[k(k+1)] = 1/k − 1/(k+1) collapses leaving only first and last terms!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            numerical(
                id = "math_10_q1", chapterId = "math_10", diff = DifficultyLevel.JEE_MAIN,
                prompt = "For x > 0, find the minimum value of 4x + 9/x.",
                answer = "12", hint = "Apply AM ≥ GM.",
                formulaUsed = "A + B ≥ 2√(AB)", conceptTested = "AM–GM inequality",
                steps = listOf("4x + 9/x ≥ 2√(4x · 9/x) = 2√36 = 12.")
            ),
        ),
        keyShortcuts = listOf("∑k³ = (∑k)²", "Telescoping sums collapse middle terms", "G² = A·H"),
        commonMistakes = listOf("Applying AM-GM to negative x", "Forgetting |r| < 1 check for infinite GP"),
        frequentlyTested = listOf("AM–GM optimization", "Telescoping V_n series", "AGP summation")
    ),

    // 11. Permutations and Combinations
    Chapter(
        id = "math_11", subjectId = SubjectId.MATHEMATICS, number = 11, title = "Permutations and Combinations",
        subtopics = listOf("Fundamental Counting", "Permutations & Combinations", "Circular Arrangements", "Gap & String Methods", "Beggar's Method & Derangement"),
        simulation = null,
        intro = intro(
            overview = "The art of counting without counting one by one—separating order-sensitive arrangements from order-free selections.",
            whatItStudies = "Factorials, ⁿP_r, ⁿC_r, circular tables, identical object grouping, integer solutions, and derangements.",
            whyImportant = "Backbone of Probability and classic JEE Advanced brainteasers.",
            applications = listOf("Password entropy & security", "Tournament scheduling", "Network routing"),
            prerequisites = listOf("Basic arithmetic"),
            connections = listOf("Binomial Theorem", "Probability")
        ),
        concepts = listOf(
            concept(
                id = "math_11_c1", name = "String vs Gap Method",
                simple = "Together → tie in a STRING (treat as 1 unit). Never together → place others first, fill GAPS!",
                scientific = "String method reduces objects by k−1 and multiplies by k! internal perms; Gap method inserts k objects into (m+1) spaces.",
                explanation = "Never use Total − Together when 3 or more objects must stay separated (subtracting 'all together' misses pairs together!).",
                significance = "Guarantees accurate non-adjacent counting.",
                example = "Arrange 5 boys & 3 girls so no two girls sit together: 5! × ⁶C₃ × 3!.",
                application = "Scheduling and seating constraints.",
                misconception = "Using Total − (all 3 together) for 'no two together'!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_11_l1", name = "Pascal's Addition Identity", scientist = "Blaise Pascal",
                statement = "ⁿC_r + ⁿC_(r−1) = ⁿ⁺¹C_r, and ⁿC_r = ⁿC_(n−r).",
                simple = "Either pick item #1 or skip item #1—the two counts add to the total.",
                expression = "ⁿC_r = n! / [r! (n − r)!]",
                conditions = "Integers 0 ≤ r ≤ n.",
                limitations = listOf("Always divide by k! when removing duplicate groupings of equal size"),
                applications = listOf("Binomial coefficients, Pascal's triangle"),
                specialCase = "Circular permutations of n distinct objects = (n − 1)!, necklace (flippable) = (n − 1)!/2."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_11_f1", chapterId = "math_11", subtopic = "Advanced Counting",
                name = "Beggar's Method (Stars & Bars) & Derangement",
                expr = "x₁+…+x_r = n (xᵢ ≥ 0): ⁿ⁺ʳ⁻¹C_(r−1) | Dₙ = n!(1 − 1/1! + 1/2! − … + (−1)ⁿ/n!)",
                symbols = mapOf("Dₙ" to "No item lands in its home position (n letters, n envelopes)"),
                unit = "Count", dim = "[1]",
                conditions = "For positive solutions (xᵢ ≥ 1), give 1 to each first → ⁿ⁻¹C_(r−1).",
                application = "Distributing identical coins/candies; wrong-envelope puzzles.",
                recognize = "Keywords: 'identical objects into distinct boxes', 'none in right envelope'.",
                derivation = listOf("Inclusion-exclusion on permutations fixing ≥ 1 position."),
                example = example(
                    q = "Find number of derangements D₄ (4 letters, none in its correct envelope).",
                    given = "n = 4", req = "D₄",
                    concept = "Derangement", formula = "Dₙ = n!(1/2! − 1/3! + 1/4!)",
                    reason = "1 − 1 cancels first two terms.",
                    sub = "24 × (1/2 − 1/6 + 1/24)", calc = listOf("12 − 4 + 1 = 9"),
                    ans = "9", unit = "ways", mistake = "Computing 4! − 1 = 23."
                ),
                mistake = "Forgetting small derangements: D₂ = 1, D₃ = 2, D₄ = 9, D₅ = 44!",
                tip = "For positive integer solutions x₁+x₂+x₃ = 10: ⁹C₂ = 36.",
                diff = DifficultyLevel.JEE_MAIN, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_11_q1", chapterId = "math_11", diff = DifficultyLevel.MHT_CET,
                prompt = "The number of ways 6 people can sit around a round table is:",
                options = listOf("720", "120", "60", "360"),
                correctIdx = 1, hint = "Fix one person to break rotational symmetry.",
                formulaUsed = "(n − 1)!", conceptTested = "Circular permutation",
                steps = listOf("(6 − 1)! = 5! = 120.")
            ),
        ),
        keyShortcuts = listOf("Derangements: D₂=1, D₃=2, D₄=9, D₅=44", "Necklace = (n−1)!/2", "Total factors of pᵃqᵇ = (a+1)(b+1)"),
        commonMistakes = listOf("Using Total − All Together for 'no two together'", "Mixing up identical vs distinct objects"),
        frequentlyTested = listOf("Stars & bars", "Word dictionary rank", "Gap method & derangements")
    ),

    // 12. Binomial Theorem
    Chapter(
        id = "math_12", subjectId = SubjectId.MATHEMATICS, number = 12, title = "Binomial Theorem",
        subtopics = listOf("General Term T_(r+1)", "Middle Term", "Term Independent of x", "Binomial Coefficient Sums", "Remainder Problems"),
        simulation = null,
        intro = intro(
            overview = "Expands any power (x + a)ⁿ cleanly without multiplying brackets 10 times—and solves giant remainder puzzles like 7¹⁰³ mod 25!",
            whatItStudies = "General term, constant term, numerically greatest term, binomial series sums, and divisibility/remainders.",
            whyImportant = "2 high-scoring questions almost every JEE Main shift!",
            applications = listOf("Physics approximations (1+x)ⁿ ≈ 1+nx", "Probability binomial distribution", "Modular remainders"),
            prerequisites = listOf("Permutations & Combinations"),
            connections = listOf("Probability", "Physics: Basic Maths")
        ),
        concepts = listOf(
            concept(
                id = "math_12_c1", name = "General Term T_(r+1)",
                simple = "Jump straight to the 7th term without writing terms 1 through 6!",
                scientific = "In (x + a)ⁿ, T_(r+1) = ⁿC_r · xⁿ⁻ʳ · aʳ for r = 0, 1, …, n.",
                explanation = "Always check the index: the 5th term corresponds to r = 4, NOT r = 5!",
                significance = "Solves coefficient extraction and independent-term problems directly.",
                example = "Term independent of x sets net exponent of x to zero and solves for integer r.",
                application = "Remainder tricks: write 7² = 49 = 50 − 1!",
                misconception = "Using r = k for the kth term instead of r = k − 1."
            ),
        ),
        laws = listOf(
            law(
                id = "math_12_l1", name = "Binomial Coefficient Sum Properties", scientist = "Isaac Newton",
                statement = "Sum of all coefficients = 2ⁿ; sum of even-indexed = sum of odd-indexed = 2ⁿ⁻¹.",
                simple = "Plug x = 1 to get total coefficient sum; plug x = −1 to alternate signs!",
                expression = "∑ⁿC_r = 2ⁿ,   ∑(−1)ʳⁿC_r = 0,   ∑(ⁿC_r)² = ²ⁿCₙ",
                conditions = "n is a positive integer.",
                limitations = listOf("For general polynomial coefficients, put ALL variables equal to 1"),
                applications = listOf("Instant sum evaluation in JEE Main"),
                specialCase = "For (1 + x)ⁿ, sum of coefficients of odd powers = 2ⁿ⁻¹."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_12_f1", chapterId = "math_12", subtopic = "General Term & Sums",
                name = "General Term, Middle Term & Coefficient Sum",
                expr = "T_(r+1) = ⁿC_r xⁿ⁻ʳ aʳ  |  Even n: mid T_(n/2+1)  |  Odd n: T_((n+1)/2), T_((n+3)/2)",
                symbols = mapOf("n" to "Positive integer exponent", "r" to "Term index minus 1"),
                unit = "—", dim = "[1]",
                conditions = "Total number of terms in (x + a)ⁿ is always n + 1.",
                application = "Finding term independent of x, middle term, and remainders.",
                recognize = "Keywords: 'coefficient of x⁵', 'term independent of x', 'remainder when divided by'.",
                derivation = listOf("Choose 'a' from r brackets and 'x' from remaining (n−r) brackets in ⁿC_r ways."),
                example = example(
                    q = "Find term independent of x in (x² + 1/x)⁶.",
                    given = "T_(r+1) = ⁶C_r (x²)^(6−r) (x⁻¹)ʳ", req = "r where power = 0",
                    concept = "Independent Term", formula = "2(6−r) − r = 0",
                    reason = "Set combined x exponent to zero.",
                    sub = "12 − 3r = 0 ⇒ r = 4", calc = listOf("T₅ = ⁶C₄ = 15"),
                    ans = "15", unit = "value", mistake = "Forgetting ⁶C₄ = ⁶C₂ = 15."
                ),
                mistake = "Giving negative remainder directly (if remainder is −3 mod 25, add 25 ⇒ 22!).",
                tip = "For ∑ r·ⁿC_r = n·2ⁿ⁻¹ (super common JEE shortcut!).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_12_q1", chapterId = "math_12", diff = DifficultyLevel.MHT_CET,
                prompt = "The sum of the coefficients in the expansion of (2x − 3y)⁵ is:",
                options = listOf("−1", "1", "32", "243"),
                correctIdx = 0, hint = "Set x = 1 and y = 1.",
                formulaUsed = "Put variables = 1", conceptTested = "Coefficient sum trick",
                steps = listOf("(2(1) − 3(1))⁵ = (−1)⁵ = −1.")
            ),
        ),
        keyShortcuts = listOf("∑ r·ⁿC_r = n·2ⁿ⁻¹", "∑ (ⁿC_r)² = ²ⁿCₙ", "Remainder trick: express base as (k·divisor ± 1)"),
        commonMistakes = listOf("Leaving a negative remainder instead of adding divisor"),
        frequentlyTested = listOf("Remainder problems", "Term independent of x", "Coefficient sum identities")
    ),
)
