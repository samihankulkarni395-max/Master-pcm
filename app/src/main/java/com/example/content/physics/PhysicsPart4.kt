package com.example.content.physics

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

val physicsPart4: List<Chapter> = listOf(
    // 18. Thermal Properties of Matter
    Chapter(
        id = "phy_18",
        subjectId = SubjectId.PHYSICS,
        number = 18,
        title = "Thermal Properties of Matter",
        subtopics = listOf("Thermal Expansion", "Calorimetry & Latent Heat", "Conduction & Thermal Resistance", "Radiation & Stefan–Boltzmann Law", "Newton's Law of Cooling"),
        simulation = null,
        intro = intro(
            overview = "Heat changes dimensions, phases, and temperatures while transferring via conduction, convection, and radiation.",
            whatItStudies = "Linear/area/volume expansion, calorimetry, steady-state thermal conduction, blackbody radiation, and cooling rates.",
            whyImportant = "High-scoring scoring zone bridging mechanics and thermodynamics.",
            applications = listOf("Railway expansion gaps", "Thermos flasks", "Solar irradiance & star color temperature"),
            prerequisites = listOf("Units & Dimensions", "Basic calculus"),
            connections = listOf("Thermodynamics", "Kinetic Theory of Gases", "Chemistry: Thermodynamics")
        ),
        concepts = listOf(
            concept(
                id = "phy_18_c1", name = "Thermal Resistance (R_th)",
                simple = "Just like electrical resistance slows current, thermal resistance slows heat flow.",
                scientific = "R_th = L / (kA), so steady-state heat current H = dQ/dt = ΔT / R_th.",
                explanation = "Slabs in series add R_th; slabs in parallel add 1/R_th—identical to Ohm's law!",
                significance = "Solves multi-slab composite wall problems in seconds.",
                siUnit = "K/W", dimension = "[M⁻¹L⁻²T³K]",
                example = "Two identical slabs in series give k_eq = 2k₁k₂/(k₁+k₂).",
                application = "Building insulation design.",
                misconception = "Forgetting to match area A when adding slabs in parallel."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_18_l1", name = "Stefan–Boltzmann & Wien's Displacement Laws", scientist = "Josef Stefan, Ludwig Boltzmann, Wilhelm Wien",
                statement = "Blackbody radiated power P = eσAT⁴; peak emission wavelength obeys λ_m T = b ≈ 2.9×10⁻³ m·K.",
                simple = "Hotter bodies glow brighter (T⁴!) and shift toward blue (shorter λ).",
                expression = "P = eσAT⁴,   λ_m · T = b",
                conditions = listOf("T MUST be in Kelvin (never Celsius!)"),
                limitations = listOf("Net loss requires subtracting ambient: eσA(T⁴ − T₀⁴)"),
                applications = listOf("Estimating star surface temperatures, infrared cameras"),
                specialCase = "Small excess ΔT = T − T₀ yields Newton's law of cooling: dT/dt = −k(T − T₀)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_18_f1", chapterId = "phy_18", subtopic = "Expansion & Calorimetry",
                name = "Thermal Expansion & Heat Formula",
                expr = "ΔL = LαΔT,   γ = 3α, β = 2α,   Q = mcΔT,   Q = mL",
                symbols = mapOf("α, β, γ" to "Linear, area, volume expansion coefficients", "c" to "Specific heat", "L" to "Latent heat"),
                unit = "m, J", dim = "[L], [ML²T⁻²]",
                conditions = "Isotropic solids for γ = 3α; constant c over ΔT.",
                application = "Bimetallic strips, pendulum clock temperature error (ΔT/T = ½αΔθ), ice-water mixing.",
                recognize = "Problem gives ΔT, specific heat, or melting/boiling point.",
                derivation = listOf("V' = L³(1+αΔT)³ ≈ V(1+3αΔT) ⇒ γ = 3α."),
                example = example(
                    q = "How much heat turns 10 g of ice at 0°C into water at 20°C? (L_f = 80 cal/g, c_w = 1 cal/g°C)",
                    given = "m = 10 g, L_f = 80, c_w = 1, ΔT = 20°C", req = "Q",
                    concept = "Phase Change + Heating", formula = "Q = mL_f + mcΔT",
                    reason = "First melt at 0°C, then warm liquid.",
                    sub = "10(80) + 10(1)(20)", calc = listOf("800 + 200 = 1000 cal = 1 kcal"),
                    ans = "1000", unit = "cal", mistake = "Forgetting the latent heat term."
                ),
                mistake = "Plugging Celsius into T⁴ in Stefan's law.",
                tip = "For Newton's cooling average approximation: (T₁−T₂)/t = k[(T₁+T₂)/2 − T₀].",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_18_q1", chapterId = "phy_18", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A star radiates peak intensity at 500 nm. Another star radiates peak intensity at 250 nm. The ratio of their surface temperatures T₂/T₁ is:",
                options = listOf("0.5", "1", "2", "4"),
                correctIdx = 2, hint = "Apply Wien's law λ_m T = constant.",
                formulaUsed = "λ₁T₁ = λ₂T₂", conceptTested = "Wien's displacement law",
                steps = listOf("T₂/T₁ = λ₁/λ₂ = 500/250 = 2.")
            ),
        ),
        keyShortcuts = listOf("Pendulum clock fractional time error = ½αΔT", "Series slabs: k_eq = (L₁+L₂)/(L₁/k₁+L₂/k₂)"),
        commonMistakes = listOf("Using °C instead of K in Stefan-Boltzmann & Wien's laws"),
        frequentlyTested = listOf("Composite thermal slabs", "Ice-steam calorimetry", "Newton's cooling average formula")
    ),

    // 19. Thermodynamics
    Chapter(
        id = "phy_19",
        subjectId = SubjectId.PHYSICS,
        number = 19,
        title = "Thermodynamics",
        subtopics = listOf("Zeroth & First Law", "Work in Processes", "Adiabatic & Polytropic", "Molar Heat Capacities", "Carnot Engine & Efficiency"),
        simulation = SimulationType.THERMODYNAMICS_PV,
        intro = intro(
            overview = "Thermodynamics connects heat Q, work W, and internal energy U through universal laws governing every engine, refrigerator, and living cell.",
            whatItStudies = "PV diagrams, thermodynamic processes, adiabatic equations, heat engines, and Carnot efficiency.",
            whyImportant = "Overlaps heavily with Chemistry Thermodynamics—master sign conventions once and score twice!",
            applications = listOf("Petrol & diesel engines", "Refrigerators & AC heat pumps", "Power plants"),
            prerequisites = listOf("Thermal Properties", "Integral Calculus"),
            connections = listOf("Kinetic Theory of Gases", "Chemistry: Thermodynamics")
        ),
        concepts = listOf(
            concept(
                id = "phy_19_c1", name = "Physics vs Chemistry Sign Convention",
                simple = "Physics asks how much work the GAS does ON the piston (+W expansion).",
                scientific = "First Law (Physics): ΔQ = ΔU + ΔW where ΔW = ∫P dV is positive during expansion.",
                explanation = "Internal energy U depends only on state (temperature for ideal gas); Q and W depend on the path.",
                significance = "Prevents sign flips when switching between Physics and Chemistry papers!",
                siUnit = "J", dimension = "[ML²T⁻²]",
                example = "Gas expands absorbing 100 J and doing 60 J work ⇒ ΔU = 100 − 60 = +40 J.",
                application = "Analyzing closed PV cycles (clockwise = +W, anticlockwise = −W).",
                misconception = "Using Chemistry's ΔU = q + w formula with Physics' positive expansion work."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_19_l1", name = "First Law of Thermodynamics", scientist = "Rudolf Clausius & James Joule",
                statement = "Heat supplied to a system equals the sum of increase in internal energy and work done by the system.",
                simple = "Energy cannot vanish—heat either warms the gas or pushes the piston.",
                expression = "Q = ΔU + W,   ΔU = nC_vΔT",
                conditions = listOf("Closed system; ideal gas ΔU = nC_vΔT holds for ALL processes"),
                limitations = listOf("Does not restrict direction of spontaneous heat flow (Second Law handles that)"),
                applications = listOf("Every thermodynamic cycle"),
                specialCase = "For a complete cyclic process, ΔU = 0 so Q_net = W_net = enclosed PV area."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_19_f1", chapterId = "phy_19", subtopic = "Processes",
                name = "Work Done in Key Thermodynamic Processes",
                expr = "Isobaric: PΔV | Isothermal: nRT ln(V₂/V₁) | Adiabatic: (P₁V₁−P₂V₂)/(γ−1)",
                symbols = mapOf("γ = C_p/C_v" to "Adiabatic index (5/3 mono, 7/5 diatomic)"),
                unit = "J", dim = "[ML²T⁻²]",
                conditions = "Reversible quasi-static process of an ideal gas.",
                application = "Computing work, heat, and ΔU across engine cycles.",
                recognize = "PV graph curves, keywords: 'isothermal', 'adiabatic', 'PV^γ = const'.",
                derivation = listOf("Integrate W = ∫P dV substituting P = const, P = nRT/V, or PV^γ = K."),
                example = example(
                    q = "2 mol ideal gas expands isothermally at 300 K from V to 2V (R = 8.31 J/mol·K, ln 2 = 0.693).",
                    given = "n=2, T=300, V₂/V₁=2", req = "W",
                    concept = "Isothermal Expansion", formula = "W = nRT ln(V₂/V₁)",
                    reason = "ΔU = 0 at constant T, so Q = W.",
                    sub = "2 × 8.31 × 300 × 0.693", calc = listOf("4986 × 0.693 ≈ 3455 J"),
                    ans = "3455", unit = "J", mistake = "Forgetting ln(2) vs log₁₀(2) factor of 2.303."
                ),
                mistake = "Thinking adiabatic process has ΔT = 0 (Q = 0, NOT ΔT = 0!).",
                tip = "Slope of adiabatic curve = γ × (slope of isothermal curve) — adiabatic is always steeper!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "thermo_processes"
            ),
            formula(
                id = "phy_19_f2", chapterId = "phy_19", subtopic = "Heat Engines",
                name = "Carnot Engine Efficiency & Refrigerator COP",
                expr = "η = 1 − T_L/T_H = W/Q_H,   COP_ref = T_L / (T_H − T_L)",
                symbols = mapOf("T_H, T_L" to "Source & sink temperatures in KELVIN"),
                unit = "Dimensionless", dim = "[1]",
                conditions = "Reversible Carnot cycle; T strictly in Kelvin.",
                application = "Maximum theoretical efficiency limit of any heat engine.",
                recognize = "Keywords: 'Carnot engine', 'sink temperature', 'efficiency'.",
                derivation = listOf("From isothermal & adiabatic ratios, Q_L/Q_H = T_L/T_H."),
                example = example(
                    q = "A Carnot engine operates between 600 K and 300 K. Find efficiency.",
                    given = "T_H = 600 K, T_L = 300 K", req = "η",
                    concept = "Carnot Efficiency", formula = "η = 1 − T_L/T_H",
                    reason = "Maximum possible efficiency.",
                    sub = "1 − 300/600", calc = listOf("0.5 = 50%"),
                    ans = "50", unit = "%", mistake = "Plugging °C instead of K."
                ),
                mistake = "Using Celsius in T_L/T_H.",
                tip = "Polytropic process PV^x = const has molar heat capacity C = C_v + R/(1 − x)!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "thermo_processes"
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_19_q1", chapterId = "phy_19", diff = DifficultyLevel.JEE_MAIN,
                prompt = "For a polytropic process PV^x = constant, the molar heat capacity of an ideal gas is C = C_v + R/(1 − x). What value of x gives an adiabatic process?",
                options = listOf("0", "1", "γ", "∞"),
                correctIdx = 2, hint = "Adiabatic means Q = 0 so C = 0.",
                formulaUsed = "C = C_v + R/(1−x)", conceptTested = "Polytropic unification",
                steps = listOf("Set C_v + R/(1−x) = 0 ⇒ x − 1 = R/C_v = C_p/C_v − 1 ⇒ x = γ.")
            ),
        ),
        keyShortcuts = listOf("Polytropic C = C_v + R/(1 − x)", "Adiabatic slope = γ × Isothermal slope", "Clockwise PV loop = positive work"),
        commonMistakes = listOf("Confusing Physics Q=ΔU+W with Chemistry ΔU=q+w", "Using Celsius in Carnot η"),
        frequentlyTested = listOf("PV cycle efficiency", "Adiabatic expansion TV^(γ−1)", "Polytropic heat capacity")
    ),

    // 20. Kinetic Theory of Gases
    Chapter(
        id = "phy_20",
        subjectId = SubjectId.PHYSICS,
        number = 20,
        title = "Kinetic Theory of Gases",
        subtopics = listOf("Ideal Gas Equation", "Molecular Speeds", "Degrees of Freedom", "Equipartition of Energy", "Mean Free Path"),
        simulation = SimulationType.THERMODYNAMICS_PV,
        intro = intro(
            overview = "KTG connects microscopic random collisions of billions of molecules directly to macroscopic pressure, temperature, and heat capacity.",
            whatItStudies = "RMS/average/most-probable speeds, pressure derivation, equipartition theorem, C_p/C_v ratios, and mean free path.",
            whyImportant = "Short, clean formulas frequently asked verbatim in MHT-CET and JEE Main.",
            applications = listOf("Atmospheric gas escape", "Acoustic speed in gases", "Vacuum technology"),
            prerequisites = listOf("Thermodynamics", "Collision"),
            connections = listOf("Chemistry: Gaseous State", "Waves (speed of sound)")
        ),
        concepts = listOf(
            concept(
                id = "phy_20_c1", name = "Degrees of Freedom (f)",
                simple = "Number of independent ways a gas molecule can store kinetic energy (moving, spinning, vibrating).",
                scientific = "Independent quadratic terms in a molecule's energy expression.",
                explanation = "At room temp: Monatomic = 3, Diatomic = 5 (3 trans + 2 rot), Non-linear polyatomic = 6.",
                significance = "Gives exact U, C_v, C_p, and γ instantly!",
                siUnit = "Dimensionless", dimension = "[1]",
                example = "He: f=3 → γ=5/3; O₂/N₂: f=5 → γ=7/5 = 1.4.",
                application = "Calculating γ of gas mixtures.",
                misconception = "Forgetting diatomic molecules pick up 2 extra vibrational degrees only at high temperature."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_20_l1", name = "Maxwell Equipartition Theorem", scientist = "James Clerk Maxwell",
                statement = "At thermal equilibrium, energy is equally shared among all degrees of freedom: ½k_B T per molecule per mode.",
                simple = "Every active motion mode gets an equal slice of ½k_B T.",
                expression = "U = (f/2) nRT,   C_v = (f/2)R,   C_p = (f/2 + 1)R,   γ = 1 + 2/f",
                conditions = listOf("Ideal gas in classical thermal equilibrium"),
                limitations = listOf("Quantum freezing suppresses vibrational modes at low T"),
                applications = listOf("Molar heat capacities of gas mixtures"),
                specialCase = "Mayer's relation: C_p − C_v = R always for ideal gases."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_20_f1", chapterId = "phy_20", subtopic = "Molecular Speeds",
                name = "RMS, Average & Most Probable Speeds",
                expr = "v_rms = √(3RT/M),   v_avg = √(8RT/πM),   v_mp = √(2RT/M)",
                symbols = mapOf("R" to "8.314 J/mol·K", "T" to "Temperature in K", "M" to "Molar mass in kg/mol"),
                unit = "m/s", dim = "[LT⁻¹]",
                conditions = "Ideal gas; M MUST be in kg/mol (not g/mol!).",
                application = "Comparing gas diffusion, pressure P = (1/3)ρv_rms², and kinetic energy.",
                recognize = "Ratio order: v_rms > v_avg > v_mp (1.73 : 1.60 : 1.41).",
                derivation = listOf("Integrate moments of Maxwell–Boltzmann speed distribution."),
                example = example(
                    q = "Find ratio v_rms : v_avg : v_mp.",
                    given = "Factors √3, √(8/π), √2", req = "Ratio",
                    concept = "Maxwell Speed Ratios", formula = "√3 : √(8/π) : √2",
                    reason = "Common factor √(RT/M) cancels.",
                    sub = "1.732 : 1.596 : 1.414", calc = listOf("v_rms > v_avg > v_mp"),
                    ans = "1.73 : 1.60 : 1.41", unit = "ratio", mistake = "Placing M in grams instead of kg."
                ),
                mistake = "Forgetting to convert molar mass from g/mol to kg/mol (×10⁻³).",
                tip = "Remember mnemonic 'RAM' in descending order: RMS > Avg > Most-probable!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_20_q1", chapterId = "phy_20", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A mixture contains 1 mole of monatomic gas (γ=5/3) and 1 mole of diatomic gas (γ=7/5). The effective γ of the mixture is:",
                options = listOf("1.45", "1.50", "1.55", "1.60"),
                correctIdx = 1, hint = "C_v,mix = (n₁C_v1 + n₂C_v2)/(n₁+n₂).",
                formulaUsed = "γ_mix = C_p,mix / C_v,mix", conceptTested = "Gas mixture adiabatic index",
                steps = listOf("C_v,mix = (1.5R + 2.5R)/2 = 2R", "C_p,mix = 2R + R = 3R", "γ_mix = 3R / 2R = 1.50.")
            ),
        ),
        keyShortcuts = listOf("RAM descending order: v_rms > v_avg > v_mp", "Mean free path λ = 1/(√2 π n d²)"),
        commonMistakes = listOf("Using M in g/mol inside √(3RT/M)"),
        frequentlyTested = listOf("γ of gas mixtures", "Speed ratios with T and M", "Internal energy (f/2)nRT")
    ),

    // 21. Simple Harmonic Motion
    Chapter(
        id = "phy_21",
        subjectId = SubjectId.PHYSICS,
        number = 21,
        title = "Simple Harmonic Motion",
        subtopics = listOf("SHM Equation & Phasor", "Velocity & Acceleration", "SHM Energy", "Spring–Mass Systems", "Simple & Physical Pendulum"),
        simulation = SimulationType.SHM_WAVE,
        intro = intro(
            overview = "SHM is the purest back-and-forth oscillation in nature—restoring force is strictly proportional to displacement from equilibrium.",
            whatItStudies = "Sinusoidal displacement, phase, energy exchange, spring combinations, and pendulums.",
            whyImportant = "Directly unlocks Waves, AC circuits, and atomic vibrations.",
            applications = listOf("Clocks & quartz resonators", "Car suspension", "Building seismic dampers"),
            prerequisites = listOf("Basic Mathematics (trig & calculus)", "Work & Energy"),
            connections = listOf("Waves", "Alternating Current (Class 12)")
        ),
        concepts = listOf(
            concept(
                id = "phy_21_c1", name = "Phase & Phasor Circle",
                simple = "SHM is simply the shadow of a particle running smoothly in a circle.",
                scientific = "Phase (ωt + φ) tracks both position and direction of motion on the reference circle.",
                explanation = "Velocity leads displacement by π/2; acceleration leads displacement by π (always opposite!).",
                significance = "Calculates travel time from x = 0 to x = A/2 in 1 second mentally.",
                siUnit = "rad", dimension = "[1]",
                example = "From 0 to A/2 takes angle π/6 ⇒ t = T/12. From A/2 to A takes angle π/3 ⇒ t = T/6!",
                application = "Solving two-particle meeting phase problems.",
                misconception = "Thinking x = 0 to A/2 and A/2 to A take equal time (the particle slows near the ends!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_21_l1", name = "SHM Restoring Law", scientist = "Robert Hooke & Galileo",
                statement = "Acceleration is directly proportional to displacement from mean position and always directed toward it.",
                simple = "Pull further, get snapped back harder.",
                expression = "a = −ω²x,   T = 2π/ω = 2π√(m/k)",
                conditions = listOf("Linear restoring force, negligible damping"),
                limitations = listOf("Simple pendulum is SHM only for small angles (sin θ ≈ θ)"),
                applications = listOf("Springs, pendulums, floating cylinders"),
                specialCase = "Total energy E = ½kA² = ½mω²A² stays constant."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_21_f1", chapterId = "phy_21", subtopic = "Kinematics & Energy",
                name = "SHM Position, Velocity, Acceleration & Energy",
                expr = "x = A sin(ωt + φ),   v = ω√(A² − x²),   K = ½k(A²−x²),   U = ½kx²",
                symbols = mapOf("A" to "Amplitude", "ω" to "Angular frequency 2π/T", "φ" to "Initial phase"),
                unit = "m, m/s, J", dim = "[L], [LT⁻¹], [ML²T⁻²]",
                conditions = "Total energy fixed at E = ½kA²; x measured from mean equilibrium.",
                application = "Finding where K = U (answer: x = ±A/√2!).",
                recognize = "Problem gives oscillation equation x = 5 sin(4t + π/3).",
                derivation = listOf("v = dx/dt = Aω cos(ωt+φ) = ω√(A²−x²); a = dv/dt = −ω²x."),
                example = example(
                    q = "Find displacement x where kinetic energy equals potential energy in SHM of amplitude A.",
                    given = "K = U = E/2", req = "x",
                    concept = "SHM Energy Split", formula = "½kx² = ½(½kA²)",
                    reason = "Total energy splits 50-50.",
                    sub = "x² = A²/2", calc = listOf("x = ±A/√2 ≈ ±0.707A"),
                    ans = "±A/√2", unit = "m", mistake = "Guessing x = A/2 (at A/2, U = E/4 and K = 3E/4)."
                ),
                mistake = "Confusing frequency of KE/PE (2f!) with frequency of SHM (f).",
                tip = "KE and PE oscillate at TWICE the frequency of displacement: 2f!",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_21_f2", chapterId = "phy_21", subtopic = "Pendulums",
                name = "Simple & Physical Pendulum Periods",
                expr = "T_simple = 2π√(L/g_eff),   T_physical = 2π√[I / (mgd)]",
                symbols = mapOf("L" to "Length", "I" to "Moment of inertia about pivot", "d" to "Distance pivot to COM"),
                unit = "s", dim = "[T]",
                conditions = "Small angular amplitude (< ~10°).",
                application = "Pendulum in accelerating lift/car, swinging rod/disc.",
                recognize = "Extended rigid body pivoted near edge.",
                derivation = listOf("τ = −mgd sin θ ≈ −mgdθ = Iα ⇒ ω = √(mgd/I)."),
                example = example(
                    q = "Find time period of a uniform rod of length L pivoted at one end.",
                    given = "I = ML²/3, d = L/2", req = "T",
                    concept = "Physical Pendulum", formula = "T = 2π√(I / Mgd)",
                    reason = "Extended mass distribution.",
                    sub = "I/(Mgd) = (ML²/3)/(MgL/2) = 2L/(3g)", calc = listOf("T = 2π√(2L/3g)"),
                    ans = "2π√(2L/3g)", unit = "s", mistake = "Using I = ML²/12 (that's about the center!)."
                ),
                mistake = "Measuring d from bottom instead of pivot-to-COM.",
                tip = "Springs in series: 1/k_eq = 1/k₁ + 1/k₂; in parallel: k_eq = k₁ + k₂ (opposite of resistors!).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_21_q1", chapterId = "phy_21", diff = DifficultyLevel.MHT_CET,
                prompt = "A particle in SHM of period T moves from mean position (x = 0) to half amplitude (x = A/2). The minimum time taken is:",
                options = listOf("T/4", "T/6", "T/8", "T/12"),
                correctIdx = 3, hint = "sin(ωt) = 1/2 ⇒ ωt = π/6.",
                formulaUsed = "x = A sin(2πt/T)", conceptTested = "SHM phasor timing",
                steps = listOf("2πt/T = π/6 ⇒ t = T/12.")
            ),
        ),
        keyShortcuts = listOf("Time 0→A/2 = T/12; A/2→A = T/6", "KE & PE oscillate at frequency 2f"),
        commonMistakes = listOf("Using T/8 for 0→A/2", "Swapping series/parallel spring rules"),
        frequentlyTested = listOf("Phasor travel times", "Spring cutting (k ∝ 1/L)", "Physical pendulum")
    ),

    // 22. Waves
    Chapter(
        id = "phy_22",
        subjectId = SubjectId.PHYSICS,
        number = 22,
        title = "Waves",
        subtopics = listOf("Travelling Wave Equation", "Wave Speed on String & Sound", "Superposition & Standing Waves", "Organ Pipes", "Beats & Doppler Effect"),
        simulation = SimulationType.SHM_WAVE,
        intro = intro(
            overview = "Waves transport energy and momentum across space without carrying matter along with them.",
            whatItStudies = "Transverse waves on strings, sound waves, standing harmonics, open/closed organ pipes, beats, and the Doppler effect.",
            whyImportant = "Essential precursor to Class 12 Wave Optics and reliable scoring chapter in MHT-CET & JEE.",
            applications = listOf("Musical instruments", "Sonar & ultrasound", "Radar speed guns & astrophysics redshift"),
            prerequisites = listOf("Simple Harmonic Motion", "Kinetic Theory of Gases"),
            connections = listOf("Wave Optics (Class 12)", "Thermodynamics (adiabatic sound)")
        ),
        concepts = listOf(
            concept(
                id = "phy_22_c1", name = "Standing Waves (Nodes & Antinodes)",
                simple = "Two equal waves travelling opposite ways lock into a shimmering stationary pattern.",
                scientific = "Superposition producing permanent zero-amplitude Nodes and max-amplitude Antinodes separated by λ/2.",
                explanation = "All particles between two adjacent nodes vibrate in the exact same phase! No net energy flows along a standing wave.",
                significance = "Explains why guitar strings & flutes play discrete musical notes.",
                siUnit = "m", dimension = "[L]",
                example = "Distance from Node to nearest Antinode = λ/4.",
                application = "Resonance tube speed-of-sound lab.",
                misconception = "Thinking adjacent antinodes are in the same phase (they are π out of phase!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_22_l1", name = "Principle of Superposition of Waves", scientist = "Thomas Young",
                statement = "When two or more waves overlap at a point, the net displacement equals the vector sum of individual displacements.",
                simple = "Waves pass straight through each other adding up as they meet.",
                expression = "y_net = y₁ + y₂,   I_net = I₁ + I₂ + 2√(I₁I₂) cos Δφ",
                conditions = listOf("Linear medium"),
                limitations = listOf("Breaks down for shockwaves / extreme amplitudes"),
                applications = listOf("Beats, interference, standing waves"),
                specialCase = "Beat frequency f_beat = |f₁ − f₂|."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_22_f1", chapterId = "phy_22", subtopic = "Wave Speed",
                name = "Travelling Wave & Wave Speeds",
                expr = "y = A sin(ωt ∓ kx),   v_string = √(T/μ),   v_sound = √(γRT/M)",
                symbols = mapOf("k = 2π/λ" to "Wave number", "T" to "String tension", "μ" to "Linear mass density (kg/m)"),
                unit = "m/s", dim = "[LT⁻¹]",
                conditions = "Minus sign (−) = +x direction; Plus sign (+) = −x direction.",
                application = "Extracting amplitude, speed v = ω/k, direction, and sound speed in air.",
                recognize = "Wave equation like y = 0.02 sin(200t − 4x).",
                derivation = listOf("Constant phase ωt − kx = C ⇒ dx/dt = +ω/k = λf."),
                example = example(
                    q = "A wave is y = 0.05 sin(100t − 5x) (SI). Find its speed and direction.",
                    given = "ω = 100 rad/s, k = 5 rad/m", req = "v & direction",
                    concept = "Wave Equation", formula = "v = ω / k",
                    reason = "Opposite signs between t and x mean +x travel.",
                    sub = "100 / 5", calc = listOf("v = 20 m/s along +x"),
                    ans = "20 m/s (+x)", unit = "m/s", mistake = "Forgetting opposite signs = +x direction."
                ),
                mistake = "Thinking string wave speed depends on frequency (it depends ONLY on medium: T & μ!).",
                tip = "Particle speed v_p = ∂y/∂t; relation: v_p = −v_wave × (slope ∂y/∂x).",
                diff = DifficultyLevel.MHT_CET
            ),
            formula(
                id = "phy_22_f2", chapterId = "phy_22", subtopic = "Organ Pipes & Doppler",
                name = "Organ Pipe Harmonics & Doppler Effect",
                expr = "Open: fₙ = nv/(2L),  Closed: fₙ = (2n−1)v/(4L),  f' = f·(v ± v_o)/(v ∓ v_s)",
                symbols = mapOf("L" to "Pipe length", "v_o, v_s" to "Observer & source speeds along line joining them"),
                unit = "Hz", dim = "[T⁻¹]",
                conditions = "Doppler formula for subsonic speeds (v_s < v).",
                application = "Tuning pipes, ambulance siren pitch shifts.",
                recognize = "Keywords: 'closed organ pipe', 'overtone', 'approaching whistle'.",
                derivation = listOf("Open pipe has antinodes at both ends (L = nλ/2); closed pipe has node at closed end (L = odd·λ/4)."),
                example = example(
                    q = "A siren emitting 600 Hz moves toward a stationary listener at 34 m/s (v_sound = 340 m/s). Find heard frequency.",
                    given = "f = 600, v = 340, v_s = 34, v_o = 0", req = "f'",
                    concept = "Doppler Effect", formula = "f' = f·v/(v − v_s)",
                    reason = "Approaching raises perceived pitch, so denominator shrinks.",
                    sub = "600 × 340 / 306", calc = listOf("600 × 10/9 ≈ 666.7 Hz"),
                    ans = "666.7", unit = "Hz", mistake = "Adding v_s in denominator instead of subtracting."
                ),
                mistake = "Closed pipe produces ONLY odd harmonics (1, 3, 5…), never even!",
                tip = "Remember Doppler intuitively: closer → higher f (numerator +, denominator −).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_22_q1", chapterId = "phy_22", diff = DifficultyLevel.MHT_CET,
                prompt = "The ratio of fundamental frequencies of a closed organ pipe to an open organ pipe of the same length L is:",
                options = listOf("2 : 1", "1 : 2", "1 : 4", "3 : 2"),
                correctIdx = 1, hint = "f_closed = v/4L, f_open = v/2L.",
                formulaUsed = "v/4L : v/2L", conceptTested = "Organ pipe fundamentals",
                steps = listOf("(v/4L) / (v/2L) = 1/2 ⇒ 1 : 2.")
            ),
        ),
        keyShortcuts = listOf("End correction shifts effective length: L_open = L+2e, L_closed = L+e", "Waxing a tuning fork lowers its frequency; filing raises it"),
        commonMistakes = listOf("Using even harmonics for a closed organ pipe", "Mixing up observer and source signs in Doppler"),
        frequentlyTested = listOf("Doppler effect", "Open vs closed organ pipes", "Beats with waxing/filing tuning forks")
    ),
)
