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

val mathsPart3: List<Chapter> = listOf(
    // 13. Mathematical Induction
    Chapter(
        id = "math_13", subjectId = SubjectId.MATHEMATICS, number = 13, title = "Mathematical Induction",
        subtopics = listOf("Base Case", "Inductive Hypothesis", "Inductive Step", "Divisibility Proofs", "Inequality Proofs"),
        simulation = null,
        intro = intro(
            overview = "Like an infinite line of dominoes: tip the first one (base case), and prove each domino knocks down the next (inductive step).",
            whatItStudies = "Proving statements P(n) for all natural numbers n ∈ ℕ rigorously.",
            whyImportant = "Essential proof foundation for sums, divisibility, and inequalities.",
            applications = listOf("Algorithm correctness proofs", "Series identity verification", "Divisibility tests"),
            prerequisites = listOf("Sequences & Series"),
            connections = listOf("Binomial Theorem", "Computer Science recursion")
        ),
        concepts = listOf(
            concept(
                id = "math_13_c1", name = "Domino Structure of PMI",
                simple = "Step 1: Verify n = 1. Step 2: Assume true for n = k. Step 3: Prove true for n = k + 1.",
                scientific = "If P(1) is true and ∀k ∈ ℕ, P(k) ⇒ P(k+1), then P(n) holds ∀n ∈ ℕ.",
                explanation = "Without the base case, a false statement like 'n = n + 1' could satisfy P(k) ⇒ P(k+1)!",
                significance = "Prevents circular reasoning in proofs.",
                example = "Check 1+3+5+…+(2n−1) = n²: base 1=1²; step k² + (2k+1) = (k+1)²!",
                application = "Verifying closed-form sums & matrix powers.",
                misconception = "Skipping base case or checking only n=1, 2, 3 without the k→k+1 step."
            ),
        ),
        laws = listOf(
            law(
                id = "math_13_l1", name = "Principle of Mathematical Induction", scientist = "Giuseppe Peano & Blaise Pascal",
                statement = "A property P(n) holds for all integers n ≥ n₀ if P(n₀) holds and P(k) implies P(k+1) for every k ≥ n₀.",
                simple = "Start + Chain reaction = True forever.",
                expression = "[P(n₀) ∧ ∀k≥n₀ (P(k) ⇒ P(k+1))] ⇒ ∀n≥n₀ P(n)",
                conditions = "Valid strictly for discrete integers n ≥ n₀ (NOT continuous real x!).",
                limitations = listOf("Does not discover new formulas—only proves proposed ones"),
                applications = listOf("Proving divisibility like 3²ⁿ⁺² − 8n − 9 divisible by 64"),
                specialCase = "Strong induction assumes P(1), P(2), …, P(k) all hold to prove P(k+1)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_13_f1", chapterId = "math_13", subtopic = "Divisibility Checks",
                name = "Quick MCQ Divisibility Elimination via Base Values",
                expr = "Evaluate P(1), P(2), P(3) and take GCD to find maximum guaranteed divisor!",
                symbols = mapOf("P(n)" to "Integer-valued expression in n"),
                unit = "—", dim = "[1]",
                conditions = "Guaranteed shortcut for competitive MCQ 'is divisible by…' questions.",
                application = "Solving JEE/MHT-CET induction divisibility MCQs in 15 seconds.",
                recognize = "Prompt: 'For all n ∈ ℕ, f(n) is always divisible by:'",
                derivation = listOf("If d divides f(n) for all n, d must divide gcd(f(1), f(2), f(3))."),
                example = example(
                    q = "Find the largest integer always dividing n³ − n for all n ∈ ℕ.",
                    given = "f(n) = n(n−1)(n+1)", req = "GCD",
                    concept = "Base Check + Factor", formula = "gcd(f(2), f(3))",
                    reason = "Product of 3 consecutive integers.",
                    sub = "f(2)=6, f(3)=24", calc = listOf("gcd(6, 24) = 6"),
                    ans = "6", unit = "divisor", mistake = "Checking only f(1) = 0."
                ),
                mistake = "Concluding a statement is true forever just from checking n=1, 2 (always verify k→k+1 in proofs!).",
                tip = "Remember: aⁿ − bⁿ is always divisible by (a − b); aⁿ + bⁿ by (a + b) for odd n!",
                diff = DifficultyLevel.FOUNDATION
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_13_q1", chapterId = "math_13", diff = DifficultyLevel.MHT_CET,
                prompt = "For all natural numbers n ≥ 1, 7ⁿ − 3ⁿ is always divisible by:",
                options = listOf("3", "4", "5", "7"),
                correctIdx = 1, hint = "Check n = 1: 7 − 3 = 4.",
                formulaUsed = "aⁿ − bⁿ divisible by (a−b)", conceptTested = "Divisibility induction",
                steps = listOf("a − b = 7 − 3 = 4 divides 7ⁿ − 3ⁿ for every n ∈ ℕ.")
            ),
        ),
        keyShortcuts = listOf("aⁿ − bⁿ divisible by (a − b) for all n", "GCD of P(1), P(2) eliminates MCQ distractors fast"),
        commonMistakes = listOf("Applying induction to real numbers instead of natural numbers"),
        frequentlyTested = listOf("Divisibility statements", "Sum identity proofs", "Inequality base case")
    ),

    // 14. Straight Lines
    Chapter(
        id = "math_14", subjectId = SubjectId.MATHEMATICS, number = 14, title = "Straight Lines",
        subtopics = listOf("Slope & Line Forms", "Angle Between Lines", "Distance from Point to Line", "Image & Foot of Perpendicular", "Family of Lines", "Triangle Centers"),
        simulation = null,
        intro = intro(
            overview = "Coordinate geometry translates Euclid's drawings into algebra. Straight lines are the building block for circles, tangents, and all conic sections.",
            whatItStudies = "Forms of lines, collinearity, concurrency, perpendicular distance, reflection images, and centroid/orthocenter/incenter.",
            whyImportant = "Direct foundation for Circles, Parabola, Ellipse, and Hyperbola.",
            applications = listOf("Computer graphics ray intersections", "Linear regression", "Optical mirror reflections"),
            prerequisites = listOf("Basic coordinate geometry", "Trigonometry"),
            connections = listOf("Circles", "Parabola", "Ellipse", "Hyperbola")
        ),
        concepts = listOf(
            concept(
                id = "math_14_c1", name = "Orthocenter, Centroid & Circumcenter",
                simple = "Centroid G splits the Euler line between Orthocenter H and Circumcenter O in exact ratio 2 : 1!",
                scientific = "H, G, O are always collinear with HG : GO = 2 : 1; G = ((x₁+x₂+x₃)/3, (y₁+y₂+y₃)/3).",
                explanation = "In a right triangle, Orthocenter = right-angle vertex and Circumcenter = midpoint of hypotenuse!",
                significance = "Saves huge computations in coordinate geometry.",
                example = "If H = (0,0) and O = (3,6), then G = (2,4).",
                application = "Fastest shortcut in JEE triangle-center questions.",
                misconception = "Swapping HG : GO as 1 : 2 instead of 2 : 1 (H is twice as far from G as O is!)."
            ),
        ),
        laws = listOf(
            law(
                id = "math_14_l1", name = "Parallel & Perpendicular Slope Law", scientist = "René Descartes",
                statement = "Two lines with slopes m₁, m₂ are parallel iff m₁ = m₂, and perpendicular iff m₁·m₂ = −1.",
                simple = "Equal tilt = parallel; negative reciprocal = 90° crossing.",
                expression = "tan θ = |(m₁ − m₂) / (1 + m₁m₂)|",
                conditions = "Non-vertical lines (vertical x = c has undefined slope).",
                limitations = listOf("Vertical × horizontal lines are ⊥ even though slope product is undefined"),
                applications = listOf("Altitudes, perpendicular bisectors, tangent–normal pairs"),
                specialCase = "Distance between parallel lines ax+by+c₁=0 and ax+by+c₂=0 is |c₁−c₂|/√(a²+b²)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_14_f1", chapterId = "math_14", subtopic = "Point & Line",
                name = "Perpendicular Distance, Foot & Mirror Image",
                expr = "d = |ax₁+by₁+c| / √(a²+b²)  |  (x−x₁)/a = (y−y₁)/b = −2(ax₁+by₁+c)/(a²+b²)",
                symbols = mapOf("(x₁, y₁)" to "Point", "ax+by+c=0" to "Line equation"),
                unit = "units", dim = "[L]",
                conditions = "Use factor −1 for Foot of Perpendicular; −2 for Mirror Image!",
                application = "Finding shortest distance, optical reflections, and perpendicular projections.",
                recognize = "Keywords: 'distance from point to line', 'reflection/image of point'.",
                derivation = listOf("Move along normal vector (a, b) from (x₁, y₁) by signed distance d."),
                example = example(
                    q = "Find mirror image of (1, 2) in the line x + y − 5 = 0.",
                    given = "a=1, b=1, c=−5, (x₁,y₁)=(1,2)", req = "Image (x, y)",
                    concept = "Mirror Image Formula", formula = "(x−1)/1 = (y−2)/1 = −2(1+2−5)/(1+1)",
                    reason = "Single formula gives both coordinates at once.",
                    sub = "−2(−2)/2 = +2", calc = listOf("x = 1+2 = 3, y = 2+2 = 4"),
                    ans = "(3, 4)", unit = "point", mistake = "Using −1 instead of −2 (gives foot (2,3))."
                ),
                mistake = "Forgetting to match coefficients of x and y before using parallel-line distance formula!",
                tip = "Family of lines through intersection of L₁=0 and L₂=0 is L₁ + λL₂ = 0.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_14_q1", chapterId = "math_14", diff = DifficultyLevel.MHT_CET,
                prompt = "The distance between the parallel lines 3x + 4y − 5 = 0 and 6x + 8y + 10 = 0 is:",
                options = listOf("3", "2", "1.5", "4"),
                correctIdx = 1, hint = "Divide the second equation by 2 first so a and b match!",
                formulaUsed = "|c₁ − c₂| / √(a² + b²)", conceptTested = "Parallel lines distance",
                steps = listOf("Divide second line by 2: 3x + 4y + 5 = 0", "d = |5 − (−5)| / √(3² + 4²) = 10 / 5 = 2.")
            ),
        ),
        keyShortcuts = listOf("Euler line: HG : GO = 2 : 1", "Image uses −2; Foot uses −1", "Always normalize coefficients before parallel distance!"),
        commonMistakes = listOf("Forgetting to match (a,b) in parallel lines distance"),
        frequentlyTested = listOf("Image & foot of perpendicular", "Euler line H-G-O", "Family of lines")
    ),

    // 15. Circles
    Chapter(
        id = "math_15", subjectId = SubjectId.MATHEMATICS, number = 15, title = "Circles",
        subtopics = listOf("Standard & General Equation", "Tangent & Normal", "Chord of Contact", "Radical Axis", "Orthogonal Circles"),
        simulation = SimulationType.CONIC_SECTIONS,
        intro = intro(
            overview = "A circle is the simplest conic (eccentricity e = 0) and a favorite source of fast geometric shortcuts in JEE & MHT-CET.",
            whatItStudies = "Center/radius extraction, tangent conditions, power of a point, director circle, radical axis, and orthogonality.",
            whyImportant = "High weightage and visually rewarding!",
            applications = listOf("Radar coverage zones", "Gear & pulley geometry", "Planetary circular orbits"),
            prerequisites = listOf("Straight Lines"),
            connections = listOf("Parabola", "Ellipse", "Hyperbola", "Complex Numbers")
        ),
        concepts = listOf(
            concept(
                id = "math_15_c1", name = "Orthogonal Intersection of Circles",
                simple = "Two circles meet at a clean 90° angle when their radii form a right triangle with center-to-center distance d.",
                scientific = "d² = r₁² + r₂²  ⇔  2g₁g₂ + 2f₁f₂ = c₁ + c₂.",
                explanation = "Common chord equation is always S₁ − S₂ = 0 (radical axis!).",
                significance = "Instant parameter solving for intersecting circles.",
                example = "Subtracting two general circle equations eliminates x² and y² giving the radical axis directly!",
                application = "Family of circles problems.",
                misconception = "Forgetting coefficients of x² and y² MUST be made 1 before reading g, f, c!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_15_l1", name = "Tangent & Power of a Point Law", scientist = "Euclid & Analytical Geometry",
                statement = "Line y = mx + c touches x² + y² = r² iff c = ±r√(1 + m²); tangent length from external point P is √S₁.",
                simple = "Distance from center to line equals radius r.",
                expression = "p = r   ⇔   |c| = r√(1 + m²),   L_tangent = √S₁",
                conditions = "S₁ obtained by substituting point P(x₁, y₁) into circle equation (x², y² coeff = 1).",
                limitations = listOf("S₁ < 0 inside, S₁ = 0 on, S₁ > 0 outside the circle"),
                applications = listOf("Director circle x²+y² = 2r² (locus of ⊥ tangents!)"),
                specialCase = "Equation of tangent at (x₁, y₁) uses T = 0 rule: x²→xx₁, y²→yy₁, x→(x+x₁)/2, y→(y+y₁)/2."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_15_f1", chapterId = "math_15", subtopic = "General Circle",
                name = "General Circle, Tangent Length & Orthogonality",
                expr = "x²+y²+2gx+2fy+c=0:  C(−g,−f), r=√(g²+f²−c) | 2g₁g₂+2f₁f₂ = c₁+c₂",
                symbols = mapOf("g, f" to "Half coefficients of x, y", "S₁" to "Power of point"),
                unit = "units", dim = "[L]",
                conditions = "Real circle requires g² + f² − c > 0; point circle if = 0.",
                application = "Every standard circle tangent, chord, and orthogonality question.",
                recognize = "Quadratic in x, y with equal coeffs of x² & y² and NO xy term.",
                derivation = listOf("Complete squares: (x+g)² + (y+f)² = g²+f²−c."),
                example = example(
                    q = "Find center and radius of x² + y² − 6x + 8y − 11 = 0.",
                    given = "g = −3, f = 4, c = −11", req = "Center, radius",
                    concept = "General Circle", formula = "C(−g,−f), r=√(g²+f²−c)",
                    reason = "Coefficients of x² and y² are already 1.",
                    sub = "C(3, −4), r = √(9 + 16 + 11)", calc = listOf("r = √36 = 6"),
                    ans = "C(3, −4), r = 6", unit = "units", mistake = "Forgetting to flip signs of g, f for center."
                ),
                mistake = "Forgetting to divide entire equation by coefficient of x² when it isn't 1.",
                tip = "Note: Director circle of x²+y²=r² has radius √2·r!",
                diff = DifficultyLevel.MHT_CET, comparisonGroup = "conics_compare"
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_15_q1", chapterId = "math_15", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The locus of the point of intersection of two perpendicular tangents to x² + y² = 9 is:",
                options = listOf("x² + y² = 9", "x² + y² = 18", "x² + y² = 27", "x² + y² = 81"),
                correctIdx = 1, hint = "Director circle has equation x² + y² = 2r².",
                formulaUsed = "Director Circle x²+y² = 2r²", conceptTested = "Director circle",
                steps = listOf("2r² = 2 × 9 = 18 ⇒ x² + y² = 18.")
            ),
        ),
        keyShortcuts = listOf("T = 0 for tangent at point; T = S₁ for chord bisected at midpoint", "Common chord = S₁ − S₂ = 0"),
        commonMistakes = listOf("Reading g, f when x² coeff ≠ 1"),
        frequentlyTested = listOf("Orthogonal circles", "Director circle", "Family of circles")
    ),

    // 16. Parabola
    Chapter(
        id = "math_16", subjectId = SubjectId.MATHEMATICS, number = 16, title = "Parabola",
        subtopics = listOf("Standard Form y² = 4ax", "Parametric Point (at², 2at)", "Focal Chord Properties", "Tangent & Normal", "Reflection Property"),
        simulation = SimulationType.CONIC_SECTIONS,
        intro = intro(
            overview = "Every point on a parabola is equally far from its focus and directrix (e = 1)—giving satellite dishes and headlights their miraculous focusing power.",
            whatItStudies = "Focus, directrix, latus rectum, parametric tangents/normals, and focal chord shortcuts.",
            whyImportant = "Easiest conic to score full marks on in JEE Main & Advanced!",
            applications = listOf("Car headlights & solar cookers", "Radio telescopes", "Projectile paths"),
            prerequisites = listOf("Straight Lines", "Quadratic Equations"),
            connections = listOf("Ellipse", "Hyperbola", "Physics: Projectile Motion")
        ),
        concepts = listOf(
            concept(
                id = "math_16_c1", name = "Optical Reflection Property",
                simple = "Any beam parallel to the axis bounces straight into the Focus!",
                scientific = "Normal at any point P bisects the angle between focal radius PS and line parallel to axis.",
                explanation = "Also: tangents at the endpoints of ANY focal chord meet at 90° right on the directrix!",
                significance = "Turns hard geometry questions into 2-second visual reads.",
                example = "If a focal chord has ends t₁ and t₂, then t₁·t₂ = −1 ALWAYS!",
                application = "Dish antennas & JEE focal chord puzzles.",
                misconception = "Using y = mx + c instead of the super-fast slope tangent y = mx + a/m!"
            ),
        ),
        laws = listOf(
            law(
                id = "math_16_l1", name = "Focal Chord Relation", scientist = "Apollonius of Perga",
                statement = "For y² = 4ax, endpoints P(t₁) and Q(t₂) form a focal chord iff t₁t₂ = −1, and length PQ = a(t + 1/t)² ≥ 4a.",
                simple = "Latus rectum (4a) is the shortest possible focal chord!",
                expression = "t₁ · t₂ = −1,   1/SP + 1/SQ = 1/a",
                conditions = "Standard parabola y² = 4ax with focus (a, 0) and directrix x = −a.",
                limitations = listOf("Adjust coordinates if vertex is shifted to (h, k)"),
                applications = listOf("Harmonic mean focal segment lengths"),
                specialCase = "Tangent at (at², 2at) is ty = x + at²."
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_16_f1", chapterId = "math_16", subtopic = "Standard Parabola",
                name = "Parabola Key Parameters & Slope Tangent",
                expr = "y²=4ax: Focus (a,0), LR=4a | Tangent: y = mx + a/m | Normal: y = mx − 2am − am³",
                symbols = mapOf("a" to "Focal length (vertex to focus)", "m" to "Slope of tangent/normal"),
                unit = "units", dim = "[L]",
                conditions = "Tangent touches at (a/m², 2a/m); director circle collapses to the directrix x = −a!",
                application = "Finding common tangents between parabola and circle.",
                recognize = "Keywords: 'focal chord', 'latus rectum', 'y² = 4ax', 'common tangent'.",
                derivation = listOf("Substitute y = mx + c into y² = 4ax and set discriminant D = 0 ⇒ c = a/m."),
                example = example(
                    q = "Find focus and latus rectum of y² = 12x, and tangent of slope m = 2.",
                    given = "4a = 12 ⇒ a = 3, m = 2", req = "Focus, LR, tangent",
                    concept = "Standard Parabola", formula = "y = mx + a/m",
                    reason = "Direct parameter substitution.",
                    sub = "y = 2x + 3/2", calc = listOf("Focus (3,0), LR = 12"),
                    ans = "Focus (3,0), LR=12, y=2x+3/2", unit = "—", mistake = "Taking a = 12 instead of 4a = 12."
                ),
                mistake = "Forgetting the factor of 4 in 4a = coefficient of x.",
                tip = "Minimum length of any focal chord is the latus rectum 4a!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "conics_compare"
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_16_q1", chapterId = "math_16", diff = DifficultyLevel.MHT_CET,
                prompt = "The locus of intersection of perpendicular tangents to the parabola y² = 4ax is its:",
                options = listOf("Axis", "Directrix", "Latus rectum", "Tangent at vertex"),
                correctIdx = 1, hint = "Substitute m and −1/m into y = mx + a/m and eliminate m.",
                formulaUsed = "Directrix x = −a", conceptTested = "Perpendicular tangents locus",
                steps = listOf("y = mx + a/m and y = −x/m − am ⇒ subtract: (m+1/m)(x+a) = 0 ⇒ x = −a (directrix!).")
            ),
        ),
        keyShortcuts = listOf("Focal chord: t₁t₂ = −1, PQ = a(t+1/t)² ≥ 4a", "Perpendicular tangents meet on directrix x = −a"),
        commonMistakes = listOf("Reading a instead of 4a"),
        frequentlyTested = listOf("Common tangents", "Focal chord harmonic mean", "Parametric normal")
    ),

    // 17. Ellipse
    Chapter(
        id = "math_17", subjectId = SubjectId.MATHEMATICS, number = 17, title = "Ellipse",
        subtopics = listOf("Standard Equation & Eccentricity", "Focal Distances", "Auxiliary & Director Circle", "Tangent & Normal"),
        simulation = SimulationType.CONIC_SECTIONS,
        intro = intro(
            overview = "An ellipse is the stretched circle traced by planets orbiting the Sun—with constant sum of distances to two foci (0 < e < 1).",
            whatItStudies = "Major/minor axes, eccentricity e, latus rectum, focal sum PS + PS' = 2a, tangent conditions, and director circle.",
            whyImportant = "Connects straight to Physics Kepler's 1st law and dominates JEE Conics!",
            applications = listOf("Planetary orbits", "Whispering gallery acoustics", "Lithotripsy kidney-stone focusers"),
            prerequisites = listOf("Circles", "Parabola"),
            connections = listOf("Hyperbola", "Physics: Gravitation")
        ),
        concepts = listOf(
            concept(
                id = "math_17_c1", name = "Constant Focal Sum Property",
                simple = "Tie a loose string to two thumbtacks and trace with a pencil—you just drew an ellipse!",
                scientific = "For every point P on x²/a² + y²/b² = 1 (a > b): SP + S'P = 2a.",
                explanation = "Nearest distance (perihelion) = a(1−e); farthest distance (aphelion) = a(1+e).",
                significance = "Links directly to Kepler planetary orbit problems.",
                example = "Area of ellipse = πab (circle is special case a = b = r ⇒ πr²!).",
                application = "Satellite apogee/perigee ratio calculations.",
                misconception = "Using b² = a²(e² − 1) (that's Hyperbola! Ellipse has 1 − e²!)."
            ),
        ),
        laws = listOf(
            law(
                id = "math_17_l1", name = "Ellipse Eccentricity & Tangent Law", scientist = "Apollonius",
                statement = "For a > b: b² = a²(1 − e²), e < 1, Latus Rectum = 2b²/a; line y = mx + c is tangent iff c² = a²m² + b².",
                simple = "Circle is e = 0; flatter ellipse pushes e closer to 1.",
                expression = "e = √(1 − b²/a²),   y = mx ± √(a²m² + b²)",
                conditions = "Horizontal ellipse a > b; swap a ↔ b for vertical ellipse.",
                limitations = listOf("Always check whether a² > b² or b² > a² first!"),
                applications = listOf("Orbit eccentricity, optical reflection between foci"),
                specialCase = "Director circle (locus of ⊥ tangents) is x² + y² = a² + b²!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "math_17_f1", chapterId = "math_17", subtopic = "Core Ellipse",
                name = "Ellipse Master Summary (a > b)",
                expr = "x²/a²+y²/b²=1 | Foci (±ae,0) | LR=2b²/a | Area=πab | Director: x²+y²=a²+b²",
                symbols = mapOf("a" to "Semi-major axis", "b" to "Semi-minor axis", "e" to "Eccentricity (0 < e < 1)"),
                unit = "units", dim = "[L]",
                conditions = "Directrices at x = ±a/e; parametric point (a cos θ, b sin θ).",
                application = "Solving eccentricity, tangent, and focal distance problems fast.",
                recognize = "Keywords: 'sum of focal distances constant', 'eccentricity < 1'.",
                derivation = listOf("Substitute y = mx + c into b²x² + a²y² = a²b² and set D = 0."),
                example = example(
                    q = "Find eccentricity and latus rectum of x²/25 + y²/16 = 1.",
                    given = "a² = 25 (a=5), b² = 16 (b=4)", req = "e, LR",
                    concept = "Ellipse Parameters", formula = "e = √(1−b²/a²), LR = 2b²/a",
                    reason = "a > b so horizontal ellipse.",
                    sub = "e = √(1 − 16/25) = √(9/25)", calc = listOf("e = 3/5 = 0.6; LR = 32/5 = 6.4"),
                    ans = "e = 0.6, LR = 6.4", unit = "—", mistake = "Using 2a²/b instead of 2b²/a."
                ),
                mistake = "Forgetting director circle uses a² + b² for ellipse (and a² − b² for hyperbola!).",
                tip = "Auxiliary circle is x² + y² = a²; feet of perpendiculars from foci onto any tangent ALWAYS lie on it!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "conics_compare"
            ),
        ),
        questions = listOf(
            mcq(
                id = "math_17_q1", chapterId = "math_17", diff = DifficultyLevel.MHT_CET,
                prompt = "The eccentricity of the ellipse x²/16 + y²/25 = 1 is:",
                options = listOf("3/5", "4/5", "3/4", "5/4"),
                correctIdx = 0, hint = "Notice b² = 25 > a² = 16, so vertical ellipse!",
                formulaUsed = "e = √(1 − smaller/larger)", conceptTested = "Vertical ellipse eccentricity",
                steps = listOf("e = √(1 − 16/25) = √(9/25) = 3/5.")
            ),
        ),
        keyShortcuts = listOf("Always e = √(1 − smaller²/larger²)", "SP + S'P = 2a", "Director circle: x² + y² = a² + b²"),
        commonMistakes = listOf("Putting a > b when denominator under y² is larger"),
        frequentlyTested = listOf("Eccentricity & LR", "Director circle", "Tangent y = mx ± √(a²m²+b²)")
    ),
)
