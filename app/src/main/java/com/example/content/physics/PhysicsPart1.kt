package com.example.content.physics

import com.example.content.assertionReason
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
import com.example.model.SpecialCaseItem
import com.example.model.SubjectId

val physicsPart1: List<Chapter> = listOf(
    // 1. Basic Mathematics
    Chapter(
        id = "phy_01",
        subjectId = SubjectId.PHYSICS,
        number = 1,
        title = "Basic Mathematics",
        subtopics = listOf("Quadratic & Binomial Approximation", "Trigonometry for Physics", "Differential Calculus", "Integral Calculus", "Graphs & Slope"),
        simulation = SimulationType.QUADRATIC_DERIVATIVE,
        intro = intro(
            overview = "Every physical law is written in the language of mathematics. This module equips you with algebra, small-angle trigonometry, derivatives, and integrals needed from day one in Physics.",
            whatItStudies = "Approximations, rates of change, area under curves, and standard trigonometric relationships used in derivations and numericals.",
            whyImportant = "Over 70% of JEE Physics problems combine calculus with mechanics, electrostatics, or thermodynamics.",
            applications = listOf("Finding instantaneous velocity & acceleration", "Calculating work from variable forces", "Finding maxima/minima of range, power, or potential energy"),
            prerequisites = listOf("Basic algebra", "Linear equations", "Right-triangle ratios"),
            connections = listOf("Kinematics", "Work-Energy", "SHM", "Rotational Motion", "Mathematics: Limits & Differentiation")
        ),
        concepts = listOf(
            concept(
                id = "phy_01_c1", name = "Instantaneous Derivative",
                simple = "How fast a quantity changes at one exact instant.",
                scientific = "The limiting ratio Δy/Δx as Δx approaches zero, geometrically equal to the slope of the tangent line.",
                explanation = "When speed or force keeps changing, average values hide details. Differentiation zooms in infinitely close so any curve behaves like a straight line.",
                significance = "Converts position x(t) to velocity v(t) and velocity to acceleration a(t).",
                siUnit = "Unit(y) / Unit(x)", dimension = "[y][x]⁻¹", symbols = listOf("dy/dx: derivative of y w.r.t. x", "Δ: finite change"),
                example = "If x(t) = 3t² + 2t, then v(t) = dx/dt = 6t + 2.",
                application = "Computing instantaneous slope on x–t and v–t graphs.",
                misconception = "Thinking dy/dx = 0 means y itself must be zero; it only means y is locally flat (extremum or constant)."
            ),
            concept(
                id = "phy_01_c2", name = "Definite Integral",
                simple = "Adding up infinitely many tiny slices to find the total.",
                scientific = "The Riemann sum limit ∫[a→b] f(x) dx representing the signed area bounded by y = f(x) and the x-axis from a to b.",
                explanation = "Reverse of differentiation. Any time a physical quantity multiplies a variable factor by a tiny step (F·dx, v·dt, P·dV), integrate it.",
                significance = "Gives displacement from v–t, work from F–x, and impulse from F–t.",
                siUnit = "Unit(y) · Unit(x)", dimension = "[y][x]", symbols = listOf("∫: integral sign", "a, b: lower & upper limits"),
                example = "∫[0→2] 3x² dx = [x³]₀² = 8.",
                application = "Calculating work done by a stretched spring: W = ∫kx dx = ½kx².",
                misconception = "Ignoring the negative sign of areas below the x-axis when computing net displacement or work."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_01_l1", name = "Fundamental Theorem of Calculus", scientist = "Isaac Newton & Gottfried Leibniz",
                statement = "If F'(x) = f(x), then ∫[a→b] f(x) dx = F(b) − F(a).",
                simple = "Differentiation and integration undo each other.",
                expression = "∫[a→b] f(x) dx = F(b) − F(a)",
                conditions = listOf("f(x) is continuous on [a, b]"),
                limitations = listOf("Requires piecewise splitting across jump discontinuities"),
                applications = listOf("Exact evaluation of displacement, work, and potential differences"),
                specialCase = "For constant f(x) = c, integral equals c(b − a)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_01_f1", chapterId = "phy_01", subtopic = "Approximation",
                name = "Binomial Approximation",
                expr = "(1 + x)ⁿ ≈ 1 + nx   (|x| ≪ 1)",
                spoken = "One plus x raised to n is approximately one plus n x when the magnitude of x is much smaller than one.",
                symbols = mapOf("x" to "Small dimensionless variable (|x| ≪ 1)", "n" to "Any real exponent (positive, negative, or fractional)"),
                unit = "Dimensionless", dim = "[M⁰L⁰T⁰]",
                conditions = "Valid strictly when |x| ≪ 1 (typically |x| < 0.05 for <1% error).",
                application = "Simplifying variation of gravity with height/depth, thermal expansion, and relativistic expressions.",
                recognize = "Terms like (1 + h/R)⁻² or √(1 − v²/c²) where the ratio is very small.",
                derivation = listOf(
                    "Expand (1 + x)ⁿ using the binomial series: 1 + nx + n(n−1)x²/2! + …",
                    "Since |x| ≪ 1, higher powers x², x³, … become negligible compared to x.",
                    "Retain only the first two terms: (1 + x)ⁿ ≈ 1 + nx."
                ),
                specialCases = listOf(
                    SpecialCaseItem("Reciprocal form", "n = −1", "(1 + x)ⁿ", "1 − x", "Used in gravitational field g' = g(1 + h/R)⁻² ≈ g(1 − 2h/R).", "1/1.02 ≈ 0.98"),
                    SpecialCaseItem("Square root form", "n = 1/2", "√(1 + x)", "1 + x/2", "Quick mental estimation of square roots near 1.", "√1.04 ≈ 1.02"),
                ),
                example = example(
                    q = "Estimate g at altitude h = 64 km above Earth (R = 6400 km, g₀ = 9.8 m/s²).",
                    given = "h/R = 64/6400 = 0.01, g₀ = 9.8 m/s²", req = "g(h)",
                    concept = "Binomial Approximation", formula = "g = g₀(1 + h/R)⁻² ≈ g₀(1 − 2h/R)",
                    reason = "h/R = 0.01 ≪ 1 satisfies the binomial condition.",
                    sub = "g ≈ 9.8 × (1 − 2 × 0.01)", calc = listOf("1 − 0.02 = 0.98", "9.8 × 0.98 = 9.604"),
                    ans = "9.60", unit = "m/s²", mistake = "Forgetting the minus sign from n = −2."
                ),
                mistake = "Applying (1 + x)ⁿ ≈ 1 + nx when |x| is around 0.5 or larger.",
                tip = "Always convert ratios to (1 ± small) format before applying.",
                diff = DifficultyLevel.FOUNDATION, related = listOf("phy_15_f2")
            ),
            formula(
                id = "phy_01_f2", chapterId = "phy_01", subtopic = "Trigonometry",
                name = "Small-Angle Approximations",
                expr = "sin θ ≈ tan θ ≈ θ,   cos θ ≈ 1 − θ²/2   (θ in rad)",
                symbols = mapOf("θ" to "Angle strictly in radians, |θ| ≪ 1 rad (< ~10°)"),
                unit = "rad", dim = "[M⁰L⁰T⁰]",
                conditions = "Angle θ MUST be expressed in radians, never degrees.",
                application = "Simple pendulum derivation, thin-prism deviation, double-slit diffraction.",
                recognize = "Problem specifies 'for small angle θ' or 'small oscillations'.",
                derivation = listOf(
                    "From Maclaurin series: sin θ = θ − θ³/3! + … ≈ θ.",
                    "cos θ = 1 − θ²/2! + θ⁴/4! − … ≈ 1 − θ²/2.",
                    "tan θ = sin θ / cos θ ≈ θ / 1 = θ."
                ),
                example = example(
                    q = "Find sin(3°) approximately in decimals.",
                    given = "θ = 3°", req = "sin(3°)",
                    concept = "Small-Angle Approximation", formula = "sin θ ≈ θ (rad)",
                    reason = "3° is small; convert to radians first.",
                    sub = "θ = 3 × π / 180 = π / 60", calc = listOf("π / 60 ≈ 3.1416 / 60 = 0.0524"),
                    ans = "0.0524", unit = "dimensionless", mistake = "Using θ = 3 directly instead of converting to radians."
                ),
                mistake = "Plugging degree values into sin θ ≈ θ.",
                tip = "Remember 1 rad ≈ 57.3°, so 5° ≈ 0.087 rad.",
                diff = DifficultyLevel.FOUNDATION
            ),
            formula(
                id = "phy_01_f3", chapterId = "phy_01", subtopic = "Differential Calculus",
                name = "Power & Chain Rule of Differentiation",
                expr = "d(xⁿ)/dx = n·xⁿ⁻¹,   dy/dx = (dy/du)·(du/dx)",
                symbols = mapOf("n" to "Real constant exponent", "u" to "Inner function u(x)"),
                unit = "Depends on y/x", dim = "[y][x]⁻¹",
                conditions = "Function must be differentiable at the point of evaluation.",
                application = "Velocity, acceleration, finding force F = −dU/dx, and extrema conditions.",
                recognize = "Variable quantity expressed as a polynomial or composite function of t or x.",
                derivation = listOf(
                    "Apply definition: lim[h→0] ((x+h)ⁿ − xⁿ)/h.",
                    "Expand numerator by binomial theorem: (xⁿ + nxⁿ⁻¹h + O(h²) − xⁿ)/h.",
                    "Take h → 0 to obtain n·xⁿ⁻¹."
                ),
                example = example(
                    q = "A particle moves as x = 2t³ − 9t² + 12t (m). Find when velocity becomes zero.",
                    given = "x(t) = 2t³ − 9t² + 12t", req = "t such that v = 0",
                    concept = "Instantaneous Velocity", formula = "v = dx/dt",
                    reason = "Velocity is the time derivative of position.",
                    sub = "v = 6t² − 18t + 12 = 0", calc = listOf("Divide by 6: t² − 3t + 2 = 0", "(t − 1)(t − 2) = 0", "t = 1 s, 2 s"),
                    ans = "1 s and 2 s", unit = "s", mistake = "Solving x = 0 instead of dx/dt = 0."
                ),
                mistake = "Forgetting to multiply by the inner derivative du/dx in chain rule.",
                tip = "At any local maximum or minimum, dy/dx = 0; check d²y/dx² (< 0 max, > 0 min).",
                diff = DifficultyLevel.MHT_CET
            ),
            formula(
                id = "phy_01_f4", chapterId = "phy_01", subtopic = "Integral Calculus",
                name = "Power Rule of Integration",
                expr = "∫xⁿ dx = xⁿ⁺¹/(n + 1) + C   (n ≠ −1),   ∫(1/x) dx = ln|x| + C",
                symbols = mapOf("n" to "Real exponent", "C" to "Constant of integration"),
                unit = "[xⁿ⁺¹]", dim = "[x]ⁿ⁺¹",
                conditions = "Power rule requires n ≠ −1; for n = −1 use natural logarithm.",
                application = "Finding position from v(t), work from variable force F(x), moment of inertia integrals.",
                recognize = "Phrase like 'force varies as F = kx²', 'acceleration depends on t'.",
                derivation = listOf(
                    "Differentiate xⁿ⁺¹/(n+1) with respect to x.",
                    "Result is (n+1)xⁿ/(n+1) = xⁿ.",
                    "Adding any constant C vanishes on differentiation."
                ),
                example = example(
                    q = "A force F = 6x² (N) moves a block from x = 0 to x = 2 m. Find work done.",
                    given = "F(x) = 6x², x₁ = 0, x₂ = 2 m", req = "Work W",
                    concept = "Work by Variable Force", formula = "W = ∫[x₁→x₂] F(x) dx",
                    reason = "Force depends on position so simple F·d cannot be used.",
                    sub = "W = ∫[0→2] 6x² dx", calc = listOf("W = [2x³]₀²", "W = 2(8) − 0 = 16 J"),
                    ans = "16", unit = "J", mistake = "Using average force incorrectly instead of integrating."
                ),
                mistake = "Forgetting the integration constant in indefinite integrals or swapping upper/lower limits.",
                tip = "For definite integrals of F(t), F–t area directly equals change in momentum.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_01_q1", chapterId = "phy_01", diff = DifficultyLevel.FOUNDATION,
                prompt = "Using small-angle approximation, the value of (sin 2°)/(2) is approximately:",
                options = listOf("1", "π/180", "π/90", "0.5"),
                correctIdx = 1, hint = "Convert 2° into radians first.",
                formulaUsed = "sin θ ≈ θ (in rad)", conceptTested = "Radian conversion & small angles",
                steps = listOf("2° = 2 × π/180 = π/90 rad", "sin 2° ≈ π/90", "Divide by 2 → π/180"),
                wrongNotes = "Option A wrongly treats degrees as radians."
            ),
            numerical(
                id = "phy_01_q2", chapterId = "phy_01", diff = DifficultyLevel.JEE_MAIN,
                prompt = "If y = 4x³ − 12x + 5, find the positive value of x at which y attains a local minimum.",
                answer = "1", hint = "Set dy/dx = 0 and check d²y/dx² > 0.",
                formulaUsed = "dy/dx = 0, d²y/dx² > 0", conceptTested = "Maxima and minima",
                steps = listOf("dy/dx = 12x² − 12 = 0 ⇒ x = ±1", "d²y/dx² = 24x; at x = +1, d²y/dx² = 24 > 0 (minimum).")
            ),
        ),
        keyShortcuts = listOf("For y = A sin θ + B cos θ, max = √(A² + B²), min = −√(A² + B²)", "Area of circle = πr², sphere surface = 4πr², sphere volume = (4/3)πr³"),
        commonMistakes = listOf("Using degree measure inside calculus derivatives d(sin x)/dx = cos x", "Dropping integration limits when substituting variables"),
        frequentlyTested = listOf("Optimization (maxima/minima) in mechanics", "Small-angle approximations", "Definite integration of F(x) and a(t)")
    ),

    // 2. Units and Dimensions
    Chapter(
        id = "phy_02",
        subjectId = SubjectId.PHYSICS,
        number = 2,
        title = "Units and Dimensions",
        subtopics = listOf("SI Fundamental Units", "Dimensional Formulae", "Principle of Homogeneity", "Errors & Uncertainty", "Significant Figures", "Vernier Calipers & Screw Gauge"),
        simulation = null,
        intro = intro(
            overview = "Physics is a quantitative science built on exact measurement. This chapter teaches you SI units, dimensional analysis, error propagation, and precision instruments.",
            whatItStudies = "How quantities are measured, converted between unit systems, checked for consistency, and reported with uncertainty.",
            whyImportant = "Guaranteed 1–2 direct questions every year in both JEE Main and MHT-CET.",
            applications = listOf("Validating derived formulas instantly", "Reporting lab errors correctly", "Reading Vernier calipers & screw gauges"),
            prerequisites = listOf("Indices & exponents", "Basic arithmetic"),
            connections = listOf("Every Physics chapter uses dimensions and SI units for verification")
        ),
        concepts = listOf(
            concept(
                id = "phy_02_c1", name = "Dimensional Formula",
                simple = "The recipe of fundamental quantities (M, L, T, A, K…) that make up a physical quantity.",
                scientific = "An expression showing how and which base physical quantities represent a derived quantity via exponents.",
                explanation = "Every derived quantity such as force or energy reduces to powers of [M], [L], [T], [A], [K], [mol], [cd].",
                significance = "Allows unit conversion, consistency checks, and deriving proportionality relations.",
                siUnit = "Varies", dimension = "[MᵃLᵇTᶜ]", symbols = listOf("M: Mass", "L: Length", "T: Time", "A: Electric current"),
                example = "Force F = ma ⇒ [MLT⁻²]. Energy W = F·d ⇒ [ML²T⁻²].",
                application = "Rapidly eliminating wrong options in MCQ exams.",
                misconception = "Thinking two quantities with the same dimensions must be identical (work and torque both have [ML²T⁻²])."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_02_l1", name = "Principle of Homogeneity", scientist = "Joseph Fourier",
                statement = "Every term added, subtracted, or equated in a physically valid equation must share identical dimensions.",
                simple = "You can only add apples to apples, never velocity to force.",
                expression = "[A] = [B] = [C]  in  A = B + C",
                conditions = listOf("Equation must be physically meaningful and dimensionally consistent"),
                limitations = listOf("Cannot determine dimensionless numerical constants (like ½ or 2π) or distinguish sin/cos terms"),
                applications = listOf("Finding unknown constants in empirical equations like van der Waals (P + a/V²)(V − b) = RT"),
                specialCase = "Arguments of sin, cos, exp, and log must always be dimensionless [M⁰L⁰T⁰]."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_02_f1", chapterId = "phy_02", subtopic = "Error Propagation",
                name = "Maximum Percentage Error in Power Product",
                expr = "If Z = Aᵖ·Bᑫ / Cʳ,  (ΔZ/Z)% = |p|(ΔA/A)% + |q|(ΔB/B)% + |r|(ΔC/C)%",
                symbols = mapOf("Z" to "Derived quantity", "p, q, r" to "Powers of measured quantities", "ΔA/A" to "Fractional error in A"),
                unit = "% (dimensionless)", dim = "[M⁰L⁰T⁰]",
                conditions = "Valid for small fractional errors (ΔA/A ≪ 1). Always add absolute error terms.",
                application = "Finding maximum error in g from a pendulum, density from mass & radius, or kinetic energy.",
                recognize = "Problem gives percentage errors in inputs and asks for maximum % error in the output.",
                derivation = listOf(
                    "Take natural log: ln Z = p ln A + q ln B − r ln C.",
                    "Differentiate both sides: dZ/Z = p(dA/A) + q(dB/B) − r(dC/C).",
                    "For maximum possible error, take absolute signs so errors add constructively."
                ),
                example = example(
                    q = "A cube's mass has 2% error and its side length has 1% error. Find max % error in density.",
                    given = "Δm/m = 2%, Δa/a = 1%", req = "Δρ/ρ × 100%",
                    concept = "Error Propagation", formula = "ρ = m / a³ ⇒ Δρ/ρ = Δm/m + 3(Δa/a)",
                    reason = "Density depends on mass¹ and length⁻³; errors always add.",
                    sub = "2% + 3(1%)", calc = listOf("2% + 3% = 5%"),
                    ans = "5", unit = "%", mistake = "Subtracting 3(1%) instead of adding."
                ),
                mistake = "Subtracting errors for quantities in the denominator.",
                tip = "Note: If error is large (e.g., 10%), calculate exact (Z_max − Z)/Z instead of differential approximation.",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_02_f2", chapterId = "phy_02", subtopic = "Instruments",
                name = "Vernier Calipers Least Count & Reading",
                expr = "LC = 1 MSD − 1 VSD,   Reading = MSR + (VSR × LC) − Zero Error",
                symbols = mapOf("MSD" to "Main scale division", "VSD" to "Vernier scale division", "MSR" to "Main scale reading", "VSR" to "Coinciding Vernier mark"),
                unit = "mm or cm", dim = "[L]",
                conditions = "Zero error is positive when Vernier 0 lies right of Main 0, negative when left.",
                application = "Measuring internal/external diameters and depths accurately to 0.1 mm or 0.02 mm.",
                recognize = "Problem states 'N VSD coincide with (N−1) MSD' or gives coinciding mark.",
                derivation = listOf(
                    "If n VSD = (n−1) MSD, then 1 VSD = ((n−1)/n) MSD.",
                    "LC = 1 MSD − 1 VSD = (1/n) MSD."
                ),
                example = example(
                    q = "10 VSD coincide with 9 MSD (1 MSD = 1 mm). MSR = 2.4 cm, VSR = 6, zero error = +0.02 cm. Find true reading.",
                    given = "LC = 0.1 mm = 0.01 cm, MSR = 2.4 cm, VSR = 6, ZE = +0.02 cm", req = "True diameter",
                    concept = "Vernier Reading", formula = "R = MSR + VSR × LC − ZE",
                    reason = "Positive zero error makes observed reading higher than actual.",
                    sub = "2.4 + 6(0.01) − 0.02", calc = listOf("2.4 + 0.06 − 0.02 = 2.44 cm"),
                    ans = "2.44", unit = "cm", mistake = "Adding positive zero error instead of subtracting."
                ),
                mistake = "Confusing sign of zero error correction.",
                tip = "True Reading = Observed Reading − (signed Zero Error).",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_02_f3", chapterId = "phy_02", subtopic = "Instruments",
                name = "Screw Gauge Least Count",
                expr = "LC = Pitch / (Number of circular scale divisions)",
                symbols = mapOf("Pitch" to "Linear advance in one complete rotation"),
                unit = "mm", dim = "[L]",
                conditions = "Check how many rotations produce the stated linear distance to find Pitch accurately.",
                application = "Measuring thin wire diameters and sheet thickness down to 0.01 mm.",
                recognize = "Mentions circular scale divisions (50 or 100) and pitch.",
                derivation = listOf("One full rotation moves spindle by Pitch; dividing by N divisions gives advance per single mark."),
                example = example(
                    q = "A screw gauge moves 2 mm in 4 rotations and has 50 circular divisions. Find its LC.",
                    given = "Pitch = 2/4 = 0.5 mm, N = 50", req = "LC",
                    concept = "Screw Gauge LC", formula = "LC = Pitch / N",
                    reason = "Pitch is distance per ONE rotation.",
                    sub = "0.5 / 50", calc = listOf("0.5 / 50 = 0.01 mm"),
                    ans = "0.01", unit = "mm", mistake = "Forgetting to divide 2 mm by 4 rotations."
                ),
                mistake = "Using total distance over multiple turns directly as pitch.",
                tip = "Standard Indian lab screw gauge has pitch 1 mm, 100 CSD ⇒ LC = 0.01 mm.",
                diff = DifficultyLevel.MHT_CET
            ),
            formula(
                id = "phy_02_f4", chapterId = "phy_02", subtopic = "Dimensions",
                name = "Important Universal Constant Dimensions",
                expr = "[G] = [M⁻¹L³T⁻²],  [h] = [ML²T⁻¹],  [R] = [ML²T⁻²K⁻¹mol⁻¹]",
                symbols = mapOf("G" to "Gravitational constant", "h" to "Planck's constant", "R" to "Universal gas constant"),
                unit = "SI base units", dim = "Various",
                conditions = "Derived directly from F = Gm₁m₂/r², E = hν, PV = nRT.",
                application = "Fastest shortcut for dimensional analysis problems involving fundamental constants.",
                recognize = "Questions asking dimensions of combinations like √(hG/c³) (Planck length!).",
                derivation = listOf(
                    "G = Fr²/m² ⇒ [MLT⁻²][L²]/[M²] = [M⁻¹L³T⁻²].",
                    "h = E/ν ⇒ [ML²T⁻²]/[T⁻¹] = [ML²T⁻¹]."
                ),
                example = example(
                    q = "Find dimensions of √(hG/c³).",
                    given = "h=[ML²T⁻¹], G=[M⁻¹L³T⁻²], c=[LT⁻¹]", req = "[√(hG/c³)]",
                    concept = "Dimensional Analysis", formula = "[h][G]/[c]³",
                    reason = "Combine exponents of M, L, T.",
                    sub = "[M⁰L⁵T⁻³] / [L³T⁻³] = [L²]", calc = listOf("Square root ⇒ [L¹] (Planck length)"),
                    ans = "[L]", unit = "m", mistake = "Miscounting T exponent of c³."
                ),
                mistake = "Forgetting [h] equals angular momentum [ML²T⁻¹].",
                tip = "Pair up: Energy/Torque/Work = [ML²T⁻²], Impulse/Momentum = [MLT⁻¹], h/Angular Momentum = [ML²T⁻¹].",
                diff = DifficultyLevel.JEE_ADVANCED, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_02_q1", chapterId = "phy_02", diff = DifficultyLevel.JEE_MAIN,
                prompt = "In the van der Waals equation (P + a/V²)(V − b) = RT, the dimensions of a/b are:",
                options = listOf("[ML²T⁻²]", "[MLT⁻²]", "[ML⁻¹T⁻²]", "[M⁰L³T⁰]"),
                correctIdx = 0, hint = "[a] = [P][V²] and [b] = [V].",
                formulaUsed = "Principle of Homogeneity", conceptTested = "Dimensions of empirical constants",
                steps = listOf("[a] = [P][V²], [b] = [V]", "[a/b] = [P][V] = Force/Area × Area×Length = Work/Energy = [ML²T⁻²].")
            ),
            assertionReason(
                id = "phy_02_q2", chapterId = "phy_02", diff = DifficultyLevel.MHT_CET,
                assertion = "A dimensionally correct equation may still be physically incorrect.",
                reason = "Dimensional analysis cannot determine dimensionless numerical constants like ½ or 2π.",
                correctIdx = 0, hint = "Think of KE = mv² vs KE = ½mv².",
                formulaUsed = "Homogeneity limitations", conceptTested = "Dimensional validity vs physical validity",
                steps = listOf("Both A and R are true, and the inability to find dimensionless factors directly explains why dimensional correctness doesn't guarantee physical accuracy.")
            ),
        ),
        keyShortcuts = listOf("RC and L/R both have dimensions of Time [T]", "1/√(μ₀ε₀) has dimensions of Speed [LT⁻¹]", "Check units of MCQ options before solving lengthy integrals"),
        commonMistakes = listOf("Subtracting percentage errors for denominator variables", "Confusing significant figures with decimal places"),
        frequentlyTested = listOf("Percentage error propagation", "Dimensional analysis of new quantities", "Vernier calipers & screw gauge zero error")
    ),

    // 3. Vectors
    Chapter(
        id = "phy_03",
        subjectId = SubjectId.PHYSICS,
        number = 3,
        title = "Vectors",
        subtopics = listOf("Unit Vectors & Resolution", "Triangle & Parallelogram Laws", "Dot Product", "Cross Product", "Lami's Theorem"),
        simulation = SimulationType.VECTOR_ADDITION,
        intro = intro(
            overview = "Forces, velocities, accelerations, and fields have both magnitude and direction. Vector algebra is the toolkit that handles directional quantities cleanly.",
            whatItStudies = "Addition, subtraction, resolution into components, scalar (dot) product, and vector (cross) product.",
            whyImportant = "Used across every single mechanics, electricity, and magnetism chapter.",
            applications = listOf("Resolving forces on inclined planes", "Computing work W = F·s", "Computing torque τ = r × F"),
            prerequisites = listOf("Basic trigonometry", "Cartesian coordinates"),
            connections = listOf("Motion in a Plane", "Projectile Motion", "Laws of Motion", "Rotational Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_03_c1", name = "Unit Vector",
                simple = "A direction arrow of length exactly 1.",
                scientific = "A dimensionless vector â = A / |A| pointing purely along the direction of vector A with magnitude unity.",
                explanation = "Multiplying a magnitude by a unit vector gives the complete vector.",
                significance = "Standard basis î, ĵ, k̂ let us reduce 3D geometry to simple arithmetic.",
                siUnit = "Dimensionless", dimension = "[M⁰L⁰T⁰]", symbols = listOf("î, ĵ, k̂: x, y, z unit vectors"),
                example = "If A = 3î + 4ĵ, then |A| = 5 and â = (3î + 4ĵ)/5.",
                application = "Expressing line-of-action directions in 3D force problems.",
                misconception = "Thinking unit vectors have SI units; they are strictly dimensionless pure directions."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_03_l1", name = "Parallelogram Law of Vector Addition", scientist = "Simon Stevin & Pierre Varignon",
                statement = "If two vectors act from a common point representing adjacent sides of a parallelogram, their diagonal through that point represents their resultant.",
                simple = "Complete the parallelogram; the corner-to-corner diagonal is the sum.",
                expression = "R = √(A² + B² + 2AB cos θ)",
                conditions = listOf("Both vectors must share the same physical nature (e.g., force with force) and start tail-to-tail"),
                limitations = listOf("Only combines two vectors directly at a time"),
                applications = listOf("Resultant force, relative velocity, net electric field"),
                specialCase = "If |A| = |B| = A, then R = 2A cos(θ/2)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_03_f1", chapterId = "phy_03", subtopic = "Vector Addition",
                name = "Magnitude & Direction of Resultant",
                expr = "R = √(A² + B² + 2AB cos θ),   tan α = (B sin θ) / (A + B cos θ)",
                symbols = mapOf("A, B" to "Magnitudes of vectors", "θ" to "Angle between A and B (tail-to-tail)", "α" to "Angle R makes with A"),
                unit = "Same as A, B", dim = "[A]",
                conditions = "θ must be the tail-to-tail angle (0° ≤ θ ≤ 180°).",
                application = "Combining two forces, velocities, or displacements.",
                recognize = "Two magnitudes and the angle between them are given.",
                derivation = listOf(
                    "Place A along x-axis: A = (A, 0). Resolve B: B = (B cos θ, B sin θ).",
                    "Resultant components: Rₓ = A + B cos θ, Rᵧ = B sin θ.",
                    "By Pythagoras: R² = Rₓ² + Rᵧ² = A² + B² + 2AB cos θ."
                ),
                specialCases = listOf(
                    SpecialCaseItem("Same direction", "θ = 0°", "√(A² + B² + 2AB cos θ)", "A + B", "Maximum possible resultant."),
                    SpecialCaseItem("Opposite direction", "θ = 180°", "√(A² + B² + 2AB cos θ)", "|A − B|", "Minimum possible resultant."),
                    SpecialCaseItem("Equal vectors", "|A| = |B|", "R", "2A cos(θ/2)", "At θ = 120°, R = A!"),
                ),
                example = example(
                    q = "Two forces of 6 N and 6 N act at 120°. Find their resultant.",
                    given = "A = 6 N, B = 6 N, θ = 120°", req = "R",
                    concept = "Equal Vectors Resultant", formula = "R = 2A cos(θ/2)",
                    reason = "Equal magnitudes simplify dramatically.",
                    sub = "R = 2 × 6 × cos(60°)", calc = listOf("12 × 0.5 = 6 N"),
                    ans = "6", unit = "N", mistake = "Using head-to-tail angle 60° instead of tail-to-tail 120°."
                ),
                mistake = "Using subtraction formula with +2AB cos θ.",
                tip = "For vector subtraction |A − B|, flip sign to √(A² + B² − 2AB cos θ) = 2A sin(θ/2) if equal.",
                diff = DifficultyLevel.FOUNDATION, comparisonGroup = "vector_ops"
            ),
            formula(
                id = "phy_03_f2", chapterId = "phy_03", subtopic = "Products",
                name = "Scalar (Dot) Product & Projection",
                expr = "A · B = AB cos θ = AₓBₓ + AᵧBᵧ + A_zB_z",
                symbols = mapOf("θ" to "Angle between A and B", "A·B" to "Scalar result"),
                unit = "[A][B]", dim = "[A][B]",
                conditions = "A ⊥ B ⇔ A · B = 0 (for non-zero vectors).",
                application = "Work W = F·s, power P = F·v, angle between vectors, projection of A onto B.",
                recognize = "Keywords: 'work done', 'perpendicular', 'angle between vectors', 'component along'.",
                derivation = listOf(
                    "Use orthogonality: î·î = ĵ·ĵ = k̂·k̂ = 1 and î·ĵ = ĵ·k̂ = k̂·î = 0.",
                    "Expand (Aₓî + Aᵧĵ + A_zk̂) · (Bₓî + Bᵧĵ + B_zk̂) to get AₓBₓ + AᵧBᵧ + A_zB_z."
                ),
                example = example(
                    q = "Find λ if A = 2î + λĵ + k̂ is perpendicular to B = 4î − 2ĵ − 2k̂.",
                    given = "A ⊥ B ⇒ A·B = 0", req = "λ",
                    concept = "Orthogonality", formula = "AₓBₓ + AᵧBᵧ + A_zB_z = 0",
                    reason = "Dot product of perpendicular vectors vanishes.",
                    sub = "(2)(4) + λ(−2) + (1)(−2) = 0", calc = listOf("8 − 2λ − 2 = 0", "2λ = 6 ⇒ λ = 3"),
                    ans = "3", unit = "dimensionless", mistake = "Dropping negative signs in components."
                ),
                mistake = "Giving a vector answer for a dot product; it is strictly a scalar.",
                tip = "Scalar projection of A on B = (A·B)/|B|.",
                diff = DifficultyLevel.MHT_CET, comparisonGroup = "vector_ops"
            ),
            formula(
                id = "phy_03_f3", chapterId = "phy_03", subtopic = "Products",
                name = "Vector (Cross) Product",
                expr = "|A × B| = AB sin θ,   A × B = −(B × A)",
                symbols = mapOf("n̂" to "Unit vector perpendicular to both A and B by right-hand rule"),
                unit = "[A][B]", dim = "[A][B]",
                conditions = "Anti-commutative: reversing order flips direction. A ∥ B ⇔ A × B = 0.",
                application = "Torque τ = r × F, angular momentum L = r × p, area of parallelogram = |A × B|.",
                recognize = "Keywords: 'perpendicular vector', 'area of triangle', 'torque', 'collinear'.",
                derivation = listOf("Evaluate 3×3 determinant with row 1 = (î, ĵ, k̂), row 2 = A components, row 3 = B components."),
                example = example(
                    q = "Find area of triangle formed by adjacent vectors A = 2î + ĵ and B = î + 3ĵ.",
                    given = "A = (2,1,0), B = (1,3,0)", req = "Area = ½|A × B|",
                    concept = "Cross Product Area", formula = "Area = ½|A × B|",
                    reason = "Parallelogram area is |A × B|; triangle is half.",
                    sub = "A × B = (2×3 − 1×1)k̂ = 5k̂", calc = listOf("Area = ½ × 5 = 2.5"),
                    ans = "2.5", unit = "sq units", mistake = "Forgetting the factor of ½ for triangle area."
                ),
                mistake = "Assuming A × B = B × A.",
                tip = "Lagrange identity: |A × B|² + (A · B)² = A²B².",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "vector_ops"
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_03_q1", chapterId = "phy_03", diff = DifficultyLevel.MHT_CET,
                prompt = "If |A + B| = |A − B|, then the angle between non-zero vectors A and B is:",
                options = listOf("0°", "60°", "90°", "180°"),
                correctIdx = 2, hint = "Square both sides and cancel A² + B².",
                formulaUsed = "R² = A² + B² ± 2AB cos θ", conceptTested = "Vector addition vs subtraction",
                steps = listOf("A²+B²+2AB cos θ = A²+B²−2AB cos θ", "4AB cos θ = 0 ⇒ cos θ = 0 ⇒ θ = 90°.")
            ),
            numerical(
                id = "phy_03_q2", chapterId = "phy_03", diff = DifficultyLevel.JEE_MAIN,
                prompt = "If |A| = 3, |B| = 4 and A·B = 6, find |A × B| (round to 2 decimals).",
                answer = "10.39", tolerance = 0.1, hint = "Use |A×B|² + (A·B)² = A²B².",
                formulaUsed = "|A × B|² + (A · B)² = A²B²", conceptTested = "Lagrange identity",
                steps = listOf("A²B² = 9 × 16 = 144", "|A×B|² = 144 − 36 = 108", "|A×B| = √108 = 6√3 ≈ 10.39.")
            ),
        ),
        keyShortcuts = listOf("If |A| = |B| and angle = 120°, resultant = A", "If 3 vectors sum to zero, they form a closed triangle obeying Lami's theorem"),
        commonMistakes = listOf("Confusing tail-to-tail angle with head-to-tail angle", "Forgetting cross product order matters"),
        frequentlyTested = listOf("Component resolution", "Dot product orthogonality", "Angle between A+B and A−B")
    ),

    // 4. Motion in a Straight Line
    Chapter(
        id = "phy_04",
        subjectId = SubjectId.PHYSICS,
        number = 4,
        title = "Motion in a Straight Line",
        subtopics = listOf("Distance vs Displacement", "Speed & Velocity", "Kinematic Equations", "Motion Under Gravity", "Calculus Kinematics", "Motion Graphs"),
        simulation = null,
        intro = intro(
            overview = "1D Kinematics describes how objects move along a line—without worrying yet about what forces cause the motion.",
            whatItStudies = "Position, displacement, velocity, acceleration, free fall, and interpreting x–t, v–t, and a–t graphs.",
            whyImportant = "Foundation of mechanics; direct high-scoring problems appear every single exam.",
            applications = listOf("Vehicle stopping distance", "Free-fall timing", "Rocket vertical launch profiles"),
            prerequisites = listOf("Basic calculus (derivatives & integrals)", "Graph slopes and areas"),
            connections = listOf("Motion in a Plane", "Projectile Motion", "Laws of Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_04_c1", name = "Displacement vs Distance",
                simple = "Distance is total path length; displacement is straight-line shift from start to end.",
                scientific = "Displacement Δx = x_f − x_i is a vector joining initial to final position; distance is scalar arc length.",
                explanation = "Along any journey, Distance ≥ |Displacement| with equality only if the object never reverses direction.",
                significance = "Average velocity uses displacement; average speed uses total distance.",
                siUnit = "m", dimension = "[L]",
                example = "Walking 4 m east then 4 m west gives Distance = 8 m, Displacement = 0 m.",
                application = "Separating sign-changing motion in v–t graphs.",
                misconception = "Assuming average speed equals magnitude of average velocity."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_04_l1", name = "Uniform Acceleration Laws (Galileo)", scientist = "Galileo Galilei",
                statement = "Under constant acceleration, velocity changes linearly with time and displacement changes quadratically.",
                simple = "Equal velocity jumps happen in equal time intervals.",
                expression = "v = u + at,  s = ut + ½at²,  v² − u² = 2as",
                conditions = listOf("Acceleration a MUST be strictly constant (magnitude & direction)"),
                limitations = listOf("Invalid when a varies with t, x, or v (use calculus instead)"),
                applications = listOf("Free fall near Earth (g ≈ 9.8 m/s²), braking cars"),
                specialCase = "Galileo's odd-number rule: starting from rest, distances in equal successive seconds are in ratio 1 : 3 : 5 : 7…"
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_04_f1", chapterId = "phy_04", subtopic = "Uniform Acceleration",
                name = "Three Equations of Motion",
                expr = "v = u + at,   s = ut + ½at²,   v² = u² + 2as",
                symbols = mapOf("u" to "Initial velocity", "v" to "Final velocity", "a" to "Constant acceleration", "s" to "Displacement", "t" to "Time elapsed"),
                unit = "m/s, m", dim = "[LT⁻¹], [L]",
                conditions = "Constant acceleration along a straight line; maintain consistent +/- sign convention.",
                application = "Solving almost every free-fall, braking, and constant-thrust problem.",
                recognize = "Problem mentions 'uniform acceleration', 'dropped from rest', or 'constant retardation'.",
                derivation = listOf(
                    "From a = dv/dt, integrate from u to v over 0 to t ⇒ v = u + at.",
                    "From v = dx/dt = u + at, integrate over 0 to t ⇒ s = ut + ½at².",
                    "From a = v(dv/dx), integrate v dv = a dx ⇒ v² − u² = 2as."
                ),
                specialCases = listOf(
                    SpecialCaseItem("Stopping distance", "v = 0, a = −a₀", "v² = u² + 2as", "d = u² / (2a₀)", "Doubling speed quadruples stopping distance!"),
                    SpecialCaseItem("Drop from rest", "u = 0, a = g", "s = ut + ½at²", "h = ½gt², v = √(2gh)", "Time of fall t = √(2h/g)."),
                ),
                example = example(
                    q = "A car moving at 20 m/s brakes uniformly at 4 m/s². Find its stopping distance.",
                    given = "u = 20 m/s, v = 0, a = −4 m/s²", req = "s",
                    concept = "Stopping Distance", formula = "v² = u² + 2as",
                    reason = "Time is not given, so the time-independent equation is fastest.",
                    sub = "0 = 400 + 2(−4)s", calc = listOf("8s = 400", "s = 50 m"),
                    ans = "50", unit = "m", mistake = "Forgetting negative sign of retardation."
                ),
                mistake = "Applying v = u + at when acceleration is a function of time like a = 2t.",
                tip = "Remember the 4th useful form: s = ½(u + v)t.",
                diff = DifficultyLevel.FOUNDATION, comparisonGroup = "kinematics_1d"
            ),
            formula(
                id = "phy_04_f2", chapterId = "phy_04", subtopic = "Uniform Acceleration",
                name = "Displacement in the nth Second",
                expr = "sₙ = u + (a/2)(2n − 1)",
                symbols = mapOf("sₙ" to "Displacement between t = n−1 and t = n", "n" to "The specific second number (1st, 2nd, 3rd…)"),
                unit = "m", dim = "[L]",
                conditions = "Constant acceleration; n is strictly a positive time-step interval count (dimensionally × 1 s).",
                application = "Finding distance covered specifically during the 5th second, last second of fall, etc.",
                recognize = "Phrase 'distance travelled in the nth second'.",
                derivation = listOf(
                    "sₙ = s(n) − s(n − 1)",
                    "= [un + ½an²] − [u(n−1) + ½a(n−1)²]",
                    "= u + (a/2)(2n − 1)."
                ),
                example = example(
                    q = "A body starts from rest with a = 4 m/s². Find displacement in the 3rd second.",
                    given = "u = 0, a = 4 m/s², n = 3", req = "s₃",
                    concept = "nth Second Displacement", formula = "sₙ = u + (a/2)(2n − 1)",
                    reason = "Asks for interval between t = 2 s and t = 3 s.",
                    sub = "0 + (4/2)(6 − 1)", calc = listOf("2 × 5 = 10 m"),
                    ans = "10", unit = "m", mistake = "Calculating s(3) = 18 m instead of s(3) − s(2)."
                ),
                mistake = "Substituting velocity changes incorrectly when particle reverses direction inside the nth second.",
                tip = "If particle turns around inside the nth second, distance ≠ |sₙ|; split at v = 0!",
                diff = DifficultyLevel.MHT_CET, comparisonGroup = "kinematics_1d"
            ),
            formula(
                id = "phy_04_f3", chapterId = "phy_04", subtopic = "Calculus Kinematics",
                name = "General Variable-Acceleration Relations",
                expr = "v = dx/dt,   a = dv/dt = d²x/dt² = v·(dv/dx)",
                symbols = mapOf("x" to "Position", "v" to "Velocity", "a" to "Acceleration"),
                unit = "m/s, m/s²", dim = "[LT⁻¹], [LT⁻²]",
                conditions = "Always valid, even for non-uniform acceleration!",
                application = "Solving a = −kx, a = f(t), or v = α√x type problems.",
                recognize = "Acceleration or velocity is written as an algebraic function of x, v, or t.",
                derivation = listOf("By chain rule: a = dv/dt = (dv/dx)(dx/dt) = v(dv/dx)."),
                example = example(
                    q = "Given v(x) = 3x² + 2, find acceleration at x = 1 m.",
                    given = "v = 3x² + 2, x = 1", req = "a",
                    concept = "Chain-Rule Acceleration", formula = "a = v(dv/dx)",
                    reason = "v is given as a function of x, not t.",
                    sub = "dv/dx = 6x ⇒ a = (3x² + 2)(6x)", calc = listOf("At x = 1: a = (5)(6) = 30 m/s²"),
                    ans = "30", unit = "m/s²", mistake = "Differentiating v w.r.t. x and stopping at 6x without multiplying by v."
                ),
                mistake = "Forgetting to multiply dv/dx by v.",
                tip = "Slope of v–t graph = a; area under v–t graph = displacement; area under a–t graph = Δv.",
                diff = DifficultyLevel.JEE_ADVANCED
            ),
            formula(
                id = "phy_04_f4", chapterId = "phy_04", subtopic = "Average Speed",
                name = "Harmonic Mean Average Speed Shortcut",
                expr = "v_avg = 2v₁v₂ / (v₁ + v₂)   (equal distances)",
                symbols = mapOf("v₁, v₂" to "Constant speeds for two equal halves of distance"),
                unit = "m/s", dim = "[LT⁻¹]",
                conditions = "Strictly for EQUAL DISTANCES, not equal times.",
                application = "Round-trip or half-distance speed problems.",
                recognize = "Travel first half distance at v₁, second half at v₂.",
                derivation = listOf("v_avg = (2d) / (d/v₁ + d/v₂) = 2v₁v₂ / (v₁ + v₂)."),
                example = example(
                    q = "A cyclist goes A→B at 40 km/h and returns B→A at 60 km/h. Find average speed.",
                    given = "v₁ = 40, v₂ = 60 km/h", req = "v_avg",
                    concept = "Equal-Distance Average Speed", formula = "2v₁v₂/(v₁ + v₂)",
                    reason = "Forward and return distances are equal.",
                    sub = "2(40)(60) / (40 + 60)", calc = listOf("4800 / 100 = 48 km/h"),
                    ans = "48", unit = "km/h", mistake = "Taking arithmetic mean 50 km/h."
                ),
                mistake = "Using harmonic mean for equal time intervals (use (v₁+v₂)/2 for equal times).",
                tip = "Always harmonic mean < arithmetic mean.",
                diff = DifficultyLevel.MHT_CET, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_04_q1", chapterId = "phy_04", diff = DifficultyLevel.MHT_CET,
                prompt = "A stone dropped from a tower reaches the ground in 4 s (g = 10 m/s²). The distance covered in the last second is:",
                options = listOf("25 m", "35 m", "45 m", "80 m"),
                correctIdx = 1, hint = "Find s₄ using u = 0, a = 10, n = 4.",
                formulaUsed = "sₙ = u + (a/2)(2n − 1)", conceptTested = "Free fall in nth second",
                steps = listOf("s₄ = 0 + (10/2)(2×4 − 1) = 5 × 7 = 35 m.")
            ),
            numerical(
                id = "phy_04_q2", chapterId = "phy_04", diff = DifficultyLevel.JEE_ADVANCED,
                prompt = "A particle starts from rest with acceleration a = 6t (m/s²). Find its displacement (in m) at t = 2 s.",
                answer = "8", hint = "Integrate twice starting from v(0)=0, x(0)=0.",
                formulaUsed = "v = ∫a dt, x = ∫v dt", conceptTested = "Variable acceleration integration",
                steps = listOf("v = ∫6t dt = 3t²", "x = ∫3t² dt = t³", "At t = 2 s, x = 8 m.")
            ),
        ),
        keyShortcuts = listOf("Galileo's drop ratios: 1:3:5:7 in successive equal times", "For free fall from height H, t = √(2H/g), v = √(2gH)"),
        commonMistakes = listOf("Using average of v₁ and v₂ for equal distances", "Missing turnaround when computing distance from x(t)"),
        frequentlyTested = listOf("v–t and x–t graph interpretation", "Variable acceleration a = v(dv/dx)", "Motion under gravity"),
        graphNote = "Slope of x–t = v; Slope of v–t = a; Area under v–t = Δx (signed); Area under |v|–t = distance."
    ),

    // 5. Motion in a Plane
    Chapter(
        id = "phy_05",
        subjectId = SubjectId.PHYSICS,
        number = 5,
        title = "Motion in a Plane",
        subtopics = listOf("2D Position & Velocity Vectors", "Independence of Perpendicular Axes", "Trajectory Equation", "Instantaneous Curvature"),
        simulation = SimulationType.PROJECTILE,
        intro = intro(
            overview = "2D Motion extends straight-line kinematics to a plane by splitting motion into two completely independent perpendicular motions along x and y.",
            whatItStudies = "Vector forms of displacement, velocity, acceleration, curve trajectories, and radius of curvature.",
            whyImportant = "Bridges vectors and projectile/circular motion seamlessly.",
            applications = listOf("Robot arm planar paths", "Drone navigation", "Curved track accelerations"),
            prerequisites = listOf("Vectors", "Motion in a Straight Line"),
            connections = listOf("Projectile Motion", "Relative Motion", "Circular Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_05_c1", name = "Independence of X & Y Motions",
                simple = "What happens horizontally does not disturb vertical motion (under independent forces).",
                scientific = "Vector equation r(t) = x(t)î + y(t)ĵ splits into two uncoupled scalar equations Sharing the same parameter t.",
                explanation = "Time t acts as the single link connecting the x-axis equation and the y-axis equation.",
                significance = "Turns hard 2D curves into pairs of easy 1D problems.",
                siUnit = "m, m/s", dimension = "[L], [LT⁻¹]",
                example = "A ball dropped and a ball shot horizontally from the same height hit flat ground simultaneously.",
                application = "Trajectory derivations and crossing-time problems.",
                misconception = "Thinking horizontal speed increases the fall time."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_05_l1", name = "Principle of Physical Independence of Motions", scientist = "Galileo Galilei",
                statement = "Mutually perpendicular components of motion in a plane can be analyzed independently using the same time variable t.",
                simple = "Left-right and up-down obey separate equations linked only by time.",
                expression = "x = uₓt + ½aₓt²,   y = uᵧt + ½aᵧt²",
                conditions = listOf("Cartesian axes are perpendicular and inertial"),
                limitations = listOf("Coupled forces like velocity-dependent drag or Lorentz force link x and y"),
                applications = listOf("Projectiles, river-boat crossing, electron in uniform E-field"),
                specialCase = "If a⃗ is parallel to u⃗, the path remains a straight line; otherwise it curves."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_05_f1", chapterId = "phy_05", subtopic = "2D Vectors",
                name = "2D Vector Kinematic Equations",
                expr = "v⃗ = u⃗ + a⃗t,   Δr⃗ = u⃗t + ½a⃗t²",
                symbols = mapOf("r⃗" to "xî + yĵ", "u⃗" to "uₓî + uᵧĵ", "a⃗" to "Constant vector acceleration"),
                unit = "m/s, m", dim = "[LT⁻¹], [L]",
                conditions = "Both magnitude AND direction of a⃗ must remain constant.",
                application = "Finding position and speed of particles with constant 2D acceleration.",
                recognize = "Initial velocity and acceleration are given in î, ĵ notation.",
                derivation = listOf("Write scalar 1D kinematic laws separately for î and ĵ components and add vectorially."),
                example = example(
                    q = "A particle starts from origin with u⃗ = 4î m/s and a⃗ = 2ĵ m/s². Find speed at t = 2 s.",
                    given = "u⃗ = 4î, a⃗ = 2ĵ, t = 2 s", req = "|v⃗|",
                    concept = "2D Vector Kinematics", formula = "v⃗ = u⃗ + a⃗t",
                    reason = "Constant vector acceleration.",
                    sub = "v⃗ = 4î + 2(2)ĵ = 4î + 4ĵ", calc = listOf("|v⃗| = √(4² + 4²) = 4√2 ≈ 5.66 m/s"),
                    ans = "5.66", unit = "m/s", mistake = "Adding scalar magnitudes 4 + 4 = 8."
                ),
                mistake = "Adding x and y magnitudes directly without Pythagorean theorem.",
                tip = "Eliminate t between x(t) and y(t) to get the Cartesian equation of trajectory.",
                diff = DifficultyLevel.FOUNDATION
            ),
            formula(
                id = "phy_05_f2", chapterId = "phy_05", subtopic = "Curvature",
                name = "Tangential & Normal Acceleration + Radius of Curvature",
                expr = "a_t = dv/dt,   a_n = v²/R,   R = v² / a_⊥",
                symbols = mapOf("a_t" to "Changes speed", "a_n = a_⊥" to "Changes direction", "R" to "Instantaneous radius of curvature"),
                unit = "m/s², m", dim = "[LT⁻²], [L]",
                conditions = "a_⊥ = component of net acceleration strictly perpendicular to velocity v⃗.",
                application = "Finding radius of curvature of any projectile or curve at any instant.",
                recognize = "Asks 'radius of curvature of path at top/after time t'.",
                derivation = listOf(
                    "Resolve a⃗ along v̂ (a_t = a⃗·v̂) and perpendicular to v̂ (a_n).",
                    "Instantaneous curving acts like a circle of radius R with a_n = v²/R ⇒ R = v²/a_⊥."
                ),
                example = example(
                    q = "Find radius of curvature of a projectile (u = 20 m/s, θ = 60°, g = 10 m/s²) at its highest point.",
                    given = "u = 20, θ = 60°, g = 10", req = "R at top",
                    concept = "Radius of Curvature", formula = "R = v² / a_⊥",
                    reason = "At apex, v = u cos θ is horizontal and g is purely vertical (⊥ to v).",
                    sub = "v = 20 cos 60° = 10 m/s; a_⊥ = 10 m/s²", calc = listOf("R = 10² / 10 = 10 m"),
                    ans = "10", unit = "m", mistake = "Using total speed u instead of horizontal speed u cos θ."
                ),
                mistake = "Setting a_⊥ = g at points other than the apex (it is g cos α where α is slope angle).",
                tip = "Also useful: for y = f(x), R = [1 + (y')²]^(3/2) / |y''|.",
                diff = DifficultyLevel.JEE_ADVANCED, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_05_q1", chapterId = "phy_05", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A particle moves in the xy-plane with x = 3t and y = 4t − 5t² (SI). Its trajectory is a:",
                options = listOf("Straight line", "Circle", "Parabola", "Hyperbola"),
                correctIdx = 2, hint = "Substitute t = x/3 into y.",
                formulaUsed = "Eliminate parameter t", conceptTested = "Equation of path",
                steps = listOf("t = x/3", "y = (4/3)x − (5/9)x² which is quadratic in x → Parabola.")
            ),
        ),
        keyShortcuts = listOf("For y = ax − bx², range = a/b and max height = a²/(4b)", "a_t = (v⃗·a⃗)/|v⃗|"),
        commonMistakes = listOf("Thinking a⃗ = 0 when speed is constant along a curve"),
        frequentlyTested = listOf("Radius of curvature", "Trajectory elimination", "Vector kinematics")
    ),

    // 6. Projectile Motion
    Chapter(
        id = "phy_06",
        subjectId = SubjectId.PHYSICS,
        number = 6,
        title = "Projectile Motion",
        subtopics = listOf("Ground-to-Ground Projectile", "Trajectory Equation", "Horizontal Projection", "Inclined Plane Projectile", "Speed & Direction After Time t"),
        simulation = SimulationType.PROJECTILE,
        intro = intro(
            overview = "A projectile flies freely under constant gravity with zero air drag. Its horizontal speed never changes while vertical speed obeys free fall.",
            whatItStudies = "Parabolic flight paths, time of flight, maximum height, horizontal range, complementary angles, and projection onto inclines.",
            whyImportant = "One of the highest-yield Class 11 topics across JEE Main, Advanced, and MHT-CET.",
            applications = listOf("Sports ballistics", "Water fountains", "Aerospace drop trajectories"),
            prerequisites = listOf("Vectors", "Motion in a Straight Line"),
            connections = listOf("Motion in a Plane", "Relative Motion", "Work & Energy")
        ),
        concepts = listOf(
            concept(
                id = "phy_06_c1", name = "Constant Horizontal Velocity",
                simple = "No horizontal force acts (ignoring air), so sideways speed stays frozen throughout flight.",
                scientific = "Since aₓ = 0, vₓ(t) = u cos θ = constant for the entire trajectory.",
                explanation = "At the highest point, vertical velocity vᵧ = 0, NOT the total velocity! Speed is minimum at the apex and equals u cos θ.",
                significance = "Momentum change Δp⃗ is purely vertical: −2mu sin θ ĵ.",
                siUnit = "m/s", dimension = "[LT⁻¹]",
                example = "Launched at 20 m/s, 60° ⇒ apex speed = 20 cos 60° = 10 m/s.",
                application = "Solving collision/explosion problems at the apex.",
                misconception = "Believing acceleration or velocity is zero at the highest point (a = g downward always)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_06_l1", name = "Complementary Launch Angle Property", scientist = "Galileo Galilei",
                statement = "For the same launch speed u on level ground, angles θ and (90° − θ) yield identical horizontal range R.",
                simple = "Shooting at 30° and 60° lands at the exact same spot.",
                expression = "R(θ) = R(90° − θ),   R = 4√(H₁H₂),   T₁T₂ = 2R/g",
                conditions = listOf("Flat ground, identical initial speed u, negligible air drag"),
                limitations = listOf("Does not hold on inclined planes or with unequal launch/landing heights"),
                applications = listOf("Artillery & sports optimization"),
                specialCase = "Maximum range occurs at θ = 45° with R_max = u²/g and H = R_max / 4."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_06_f1", chapterId = "phy_06", subtopic = "Ground-to-Ground",
                name = "Time of Flight (T)",
                expr = "T = (2u sin θ) / g",
                symbols = mapOf("u" to "Launch speed", "θ" to "Angle above horizontal", "g" to "Acceleration due to gravity"),
                unit = "s", dim = "[T]",
                conditions = "Launch and landing are at the same horizontal level; uniform g, no air drag.",
                application = "Total airborne duration of a projectile.",
                recognize = "Asks 'how long does it remain in the air?'",
                derivation = listOf(
                    "Along y-axis: y = (u sin θ)t − ½gt².",
                    "Set y = 0 at landing: t(u sin θ − ½gt) = 0.",
                    "Non-zero root gives T = (2u sin θ)/g."
                ),
                example = example(
                    q = "A ball is thrown at 20 m/s at 30° above ground (g = 10 m/s²). Find time of flight.",
                    given = "u = 20 m/s, θ = 30°, g = 10", req = "T",
                    concept = "Time of Flight", formula = "T = 2u sin θ / g",
                    reason = "Level ground projection.",
                    sub = "2 × 20 × sin 30° / 10", calc = listOf("40 × 0.5 / 10 = 2 s"),
                    ans = "2", unit = "s", mistake = "Forgetting the factor of 2 (which only gives time to apex)."
                ),
                mistake = "Confusing time to highest point (u sin θ / g) with total time of flight.",
                tip = "Note that T depends purely on vertical velocity uᵧ = u sin θ.",
                diff = DifficultyLevel.FOUNDATION, comparisonGroup = "projectile_core"
            ),
            formula(
                id = "phy_06_f2", chapterId = "phy_06", subtopic = "Ground-to-Ground",
                name = "Maximum Height (H)",
                expr = "H = (u² sin² θ) / (2g)",
                symbols = mapOf("u" to "Launch speed", "θ" to "Launch angle", "g" to "Gravity"),
                unit = "m", dim = "[L]",
                conditions = "Uniform g, flat launch, negligible air resistance.",
                application = "Peak altitude reached by projectile.",
                recognize = "Keywords: 'maximum height', 'highest point', 'apex'.",
                derivation = listOf(
                    "At apex vᵧ = 0.",
                    "Apply vᵧ² = uᵧ² − 2gH ⇒ 0 = u²sin²θ − 2gH.",
                    "Solve for H = u²sin²θ / (2g)."
                ),
                specialCases = listOf(SpecialCaseItem("Vertical throw", "θ = 90°", "u²sin²θ/2g", "u²/(2g)", "Maximum possible height for given u.")),
                example = example(
                    q = "A football is kicked at 20 m/s at 60° (g = 10 m/s²). Find H.",
                    given = "u = 20, sin 60° = √3/2, g = 10", req = "H",
                    concept = "Maximum Height", formula = "H = u²sin²θ / (2g)",
                    reason = "Standard ground projection.",
                    sub = "400 × (3/4) / 20", calc = listOf("300 / 20 = 15 m"),
                    ans = "15", unit = "m", mistake = "Forgetting to square sin θ."
                ),
                mistake = "Using R = u²sin²θ/2g instead of H.",
                tip = "Notice H = gT² / 8 — super useful shortcut when T is known!",
                diff = DifficultyLevel.FOUNDATION, comparisonGroup = "projectile_core"
            ),
            formula(
                id = "phy_06_f3", chapterId = "phy_06", subtopic = "Ground-to-Ground",
                name = "Horizontal Range (R)",
                expr = "R = (u² sin 2θ) / g   ⇒   R_max = u²/g at θ = 45°",
                symbols = mapOf("R" to "Horizontal distance from launch to landing", "θ" to "Launch angle"),
                unit = "m", dim = "[L]",
                conditions = "Same horizontal level for launch & landing; constant g.",
                application = "Horizontal distance covered before hitting the ground.",
                recognize = "Asks 'how far horizontally does it land?'",
                derivation = listOf(
                    "R = uₓ × T = (u cos θ) × (2u sin θ / g).",
                    "Use identity 2 sin θ cos θ = sin 2θ.",
                    "Hence R = u² sin 2θ / g."
                ),
                specialCases = listOf(SpecialCaseItem("Relation with H", "Any θ", "H/R", "tan θ / 4", "When R = H, tan θ = 4 ⇒ θ ≈ 76°.")),
                example = example(
                    q = "Find max horizontal range of a javelin thrown at 30 m/s (g = 10 m/s²).",
                    given = "u = 30 m/s, g = 10, θ = 45°", req = "R_max",
                    concept = "Maximum Range", formula = "R_max = u²/g",
                    reason = "sin 2θ reaches peak value 1 at θ = 45°.",
                    sub = "30² / 10", calc = listOf("900 / 10 = 90 m"),
                    ans = "90", unit = "m", mistake = "Thinking R_max occurs at 60° or 90°."
                ),
                mistake = "Using R = u²sin 2θ / g when thrown from a cliff height h > 0.",
                tip = "Remember the golden ratio: H / R = (tan θ) / 4.",
                diff = DifficultyLevel.MHT_CET, comparisonGroup = "projectile_core"
            ),
            formula(
                id = "phy_06_f4", chapterId = "phy_06", subtopic = "Trajectory",
                name = "Equation of Trajectory",
                expr = "y = x tan θ − (g x²) / (2u² cos² θ) = x tan θ (1 − x/R)",
                symbols = mapOf("x, y" to "Coordinates measured from launch point", "R" to "Horizontal range"),
                unit = "m", dim = "[L]",
                conditions = "Level origin at launch point, +y upwards.",
                application = "Checking if a projectile clears a wall of height h at distance x.",
                recognize = "Problem gives wall height & distance or equation y = ax − bx².",
                derivation = listOf(
                    "x = (u cos θ)t ⇒ t = x / (u cos θ).",
                    "Substitute into y = (u sin θ)t − ½gt².",
                    "Simplify to y = x tan θ − gx²/(2u²cos²θ) = x tan θ(1 − x/R)."
                ),
                example = example(
                    q = "A projectile's path is y = √3 x − 5x². Find launch angle and range.",
                    given = "tan θ = √3, g/(2u²cos²θ) = 5", req = "θ and R",
                    concept = "Trajectory Matching", formula = "y = x tan θ (1 − x/R)",
                    reason = "At y = 0 (other than x = 0), x = R.",
                    sub = "θ = 60°; 0 = x(√3 − 5x)", calc = listOf("R = √3 / 5 ≈ 0.346 m"),
                    ans = "θ = 60°, R = √3/5 m", unit = "deg, m", mistake = "Confusing coefficient of x with sin θ."
                ),
                mistake = "Forgetting the factored shortcut y = x tan θ (1 − x/R)!",
                tip = "Factor out x tan θ to read off R immediately.",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_06_f5", chapterId = "phy_06", subtopic = "Inclined Plane",
                name = "Projectile Up an Inclined Plane",
                expr = "T = (2u sin(α − β)) / (g cos β),   R_max = u² / [g(1 + sin β)]",
                symbols = mapOf("α" to "Angle of projection w.r.t. horizontal", "β" to "Inclination angle of plane"),
                unit = "s, m", dim = "[T], [L]",
                conditions = "Projection directed up the plane (α > β).",
                application = "Shooting projectiles onto ramps or hills.",
                recognize = "Problem states 'projected up an inclined plane of angle β'.",
                derivation = listOf(
                    "Rotate axes: x along incline, y perpendicular to incline.",
                    "Gravity components: aₓ = −g sin β, aᵧ = −g cos β.",
                    "Set y(T) = 0 ⇒ T = 2u sin(α − β)/(g cos β)."
                ),
                example = example(
                    q = "Find max range up a 30° incline for u = 20 m/s (g = 10 m/s²).",
                    given = "u = 20, β = 30°, g = 10", req = "R_max",
                    concept = "Inclined Projectile", formula = "R_max = u² / [g(1 + sin β)]",
                    reason = "Optimal angle bisects the angle between vertical and plane.",
                    sub = "400 / [10(1 + 0.5)]", calc = listOf("400 / 15 = 26.67 m"),
                    ans = "26.67", unit = "m", mistake = "Using 1 − sin β (that's for shooting DOWN the incline)."
                ),
                mistake = "Swapping signs for up-incline (+ sin β) vs down-incline (− sin β).",
                tip = "Up incline max range occurs at α = 45° + β/2.",
                diff = DifficultyLevel.JEE_ADVANCED, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_06_q1", chapterId = "phy_06", diff = DifficultyLevel.JEE_MAIN,
                prompt = "At what launch angle does the horizontal range of a projectile equal 4 times its maximum height?",
                options = listOf("30°", "45°", "60°", "76°"),
                correctIdx = 1, hint = "Use H/R = tan θ / 4.",
                formulaUsed = "H/R = (tan θ)/4", conceptTested = "Height-to-range ratio",
                steps = listOf("R = 4H ⇒ H/R = 1/4", "tan θ / 4 = 1/4 ⇒ tan θ = 1 ⇒ θ = 45°.")
            ),
            numerical(
                id = "phy_06_q2", chapterId = "phy_06", diff = DifficultyLevel.MHT_CET,
                prompt = "A particle is projected at 40 m/s at 30° above ground (g = 10 m/s²). Find its speed at the highest point (in m/s).",
                answer = "34.64", tolerance = 0.2, hint = "Vertical velocity is 0 at apex.",
                formulaUsed = "v_apex = u cos θ", conceptTested = "Apex velocity",
                steps = listOf("v_apex = 40 cos 30° = 40 × √3/2 = 20√3 ≈ 34.64 m/s.")
            ),
        ),
        keyShortcuts = listOf("H/R = (tan θ)/4", "H = gT²/8", "Two complementary angles satisfy T₁T₂ = 2R/g and R = 4√(H₁H₂)"),
        commonMistakes = listOf("Putting v = 0 at apex instead of vᵧ = 0", "Forgetting angle β when rotating axes for inclined planes"),
        frequentlyTested = listOf("Trajectory wall-clearance problems", "Inclined plane projectiles", "Height–range relations"),
        graphNote = "Plot y vs x gives an inverted parabola symmetric about x = R/2. Slope dy/dx = tan α gives direction of velocity."
    ),
)
