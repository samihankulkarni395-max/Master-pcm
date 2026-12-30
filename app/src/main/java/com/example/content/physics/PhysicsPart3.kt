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

val physicsPart3: List<Chapter> = listOf(
    // 13. Collision
    Chapter(
        id = "phy_13",
        subjectId = SubjectId.PHYSICS,
        number = 13,
        title = "Collision",
        subtopics = listOf("Impulse", "Coefficient of Restitution", "Head-On Elastic & Inelastic", "Oblique Collision", "Bouncing Ball"),
        simulation = null,
        intro = intro(
            overview = "Collisions occur over tiny instants where huge impulsive forces transfer momentum while gravity or friction can be ignored.",
            whatItStudies = "Impulse-momentum theorem, elasticity coefficient e, kinetic energy loss, 1D/2D collisions, and repeated bounces.",
            whyImportant = "Direct formula-driven JEE Main and MHT-CET questions appear frequently.",
            applications = listOf("Car crash safety crumple zones", "Billiards", "Atomic particle scattering"),
            prerequisites = listOf("Centre of Mass", "Work, Energy & Power"),
            connections = listOf("Rotational Motion (angular impulse)", "Kinetic Theory of Gases")
        ),
        concepts = listOf(
            concept(
                id = "phy_13_c1", name = "Coefficient of Restitution (e)",
                simple = "A bounciness number from 0 (clay sticks) to 1 (perfect bounce).",
                scientific = "Ratio of relative velocity of separation to relative velocity of approach along the line of impact.",
                explanation = "e = 1 elastic (no KE loss), 0 < e < 1 inelastic, e = 0 perfectly inelastic (bodies stick).",
                significance = "Unifies ALL collision types in one single formula.",
                siUnit = "Dimensionless", dimension = "[M⁰L⁰T⁰]",
                example = "Dropping a ball from h₀ that rebounds to h₁ gives e = √(h₁/h₀).",
                application = "Sports ball testing and crash analysis.",
                misconception = "Measuring velocities perpendicular to the line of impact (always project along the common normal!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_13_l1", name = "Newton's Experimental Law of Restitution", scientist = "Isaac Newton",
                statement = "Along the line of impact, velocity of separation equals e times velocity of approach.",
                simple = "Bounciness scales the bounce-apart speed.",
                expression = "e = (v₂ − v₁) / (u₁ − u₂)",
                conditions = listOf("Measured strictly along the common normal at impact"),
                limitations = listOf("Component tangential to smooth impact remains unchanged"),
                applications = listOf("Head-on & oblique collisions, repeated floor bounces"),
                specialCase = "Equal masses colliding head-on elastically (e = 1) simply exchange their velocities!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_13_f1", chapterId = "phy_13", subtopic = "Energy Loss",
                name = "Loss of Kinetic Energy in 1D Collision",
                expr = "ΔK_loss = ½ · [m₁m₂ / (m₁ + m₂)] · (u₁ − u₂)² · (1 − e²)",
                symbols = mapOf("m₁m₂/(m₁+m₂)" to "Reduced mass μ", "e" to "Coefficient of restitution"),
                unit = "J", dim = "[ML²T⁻²]",
                conditions = "Head-on 1D collision with no external impulse.",
                application = "Finding heat/sound energy dissipated in any collision instantly.",
                recognize = "Asks 'heat produced' or 'kinetic energy lost' during impact.",
                derivation = listOf("Combine momentum conservation and v₂ − v₁ = e(u₁ − u₂), then compute K_i − K_f."),
                example = example(
                    q = "A 2 kg ball at 6 m/s hits a stationary 4 kg ball and sticks (e = 0). Find KE lost.",
                    given = "m₁=2, m₂=4, u₁=6, u₂=0, e=0", req = "ΔK_loss",
                    concept = "Inelastic KE Loss", formula = "½·[m₁m₂/(m₁+m₂)]·(u₁−u₂)²(1−e²)",
                    reason = "Single formula saves solving final velocity.",
                    sub = "½ × (8/6) × 36 × 1", calc = listOf("4 × 6 = 24 J"),
                    ans = "24", unit = "J", mistake = "Forgetting the factor (1 − e²) when 0 < e < 1."
                ),
                mistake = "Assuming KE is conserved in inelastic collisions.",
                tip = "Momentum is ALWAYS conserved in collisions; KE only when e = 1.",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_13_f2", chapterId = "phy_13", subtopic = "Bouncing Ball",
                name = "Ball Dropped on Floor — Repeated Bounces",
                expr = "hₙ = e²ⁿ·h₀,   Total distance = h₀[(1 + e²)/(1 − e²)],   Total time = √(2h₀/g)·[(1 + e)/(1 − e)]",
                symbols = mapOf("h₀" to "Initial drop height", "e" to "Restitution coefficient"),
                unit = "m, s", dim = "[L], [T]",
                conditions = "Vertical drop onto rigid horizontal floor, no air drag.",
                application = "Classic JEE Main & MHT-CET bounce series questions.",
                recognize = "Keywords: 'dropped from height h, bounces infinitely, total distance travelled'.",
                derivation = listOf("Sum geometric progression: h₀ + 2e²h₀ + 2e⁴h₀ + … = h₀(1 + 2e²/(1−e²))."),
                example = example(
                    q = "A ball drops from 10 m with e = 0.5. Find total distance before stopping.",
                    given = "h₀ = 10 m, e = 0.5 ⇒ e² = 0.25", req = "D_total",
                    concept = "Infinite Bounce Series", formula = "h₀(1+e²)/(1−e²)",
                    reason = "Each rebound repeats up and down.",
                    sub = "10 × (1.25 / 0.75)", calc = listOf("50/3 ≈ 16.67 m"),
                    ans = "16.67", unit = "m", mistake = "Forgetting to double rebound heights (up + down)."
                ),
                mistake = "Using e instead of e² in the distance formula.",
                tip = "Time uses e (power 1); height & distance use e² (power 2).",
                diff = DifficultyLevel.MHT_CET, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_13_q1", chapterId = "phy_13", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A ball moving at 4 m/s collides head-on elastically with an identical stationary ball. Their velocities after impact are:",
                options = listOf("2 m/s, 2 m/s", "0 m/s, 4 m/s", "−4 m/s, 4 m/s", "1 m/s, 3 m/s"),
                correctIdx = 1, hint = "Identical masses with e = 1 exchange velocities.",
                formulaUsed = "Head-on elastic equal mass", conceptTested = "Velocity exchange",
                steps = listOf("v₁ = u₂ = 0 m/s, v₂ = u₁ = 4 m/s.")
            ),
        ),
        keyShortcuts = listOf("Equal masses + e = 1 ⇒ velocities swap", "Oblique elastic equal-mass collision with one at rest ⇒ angle between final paths is 90°"),
        commonMistakes = listOf("Applying e perpendicular to common normal"),
        frequentlyTested = listOf("Repeated bouncing ball", "Energy loss via reduced mass", "Oblique wall bounce")
    ),

    // 14. Rotational Motion
    Chapter(
        id = "phy_14",
        subjectId = SubjectId.PHYSICS,
        number = 14,
        title = "Rotational Motion",
        subtopics = listOf("Moment of Inertia", "Parallel & Perpendicular Axes", "Torque & τ = Iα", "Angular Momentum", "Rolling Motion"),
        simulation = SimulationType.CIRCULAR_MOTION,
        intro = intro(
            overview = "Rigid bodies don't just translate—they spin. Every linear equation has a mirror rotational twin: mass ↔ I, force ↔ τ, momentum ↔ L.",
            whatItStudies = "Moment of inertia, axis theorems, torque, angular momentum conservation, and rolling down inclines.",
            whyImportant = "Highest-weightage mechanics chapter in JEE Advanced and consistently tested in JEE Main & MHT-CET.",
            applications = listOf("Flywheels", "Gyroscopes", "Bicycle wheels & planetary spin"),
            prerequisites = listOf("Vectors (cross product)", "Centre of Mass", "Work & Energy"),
            connections = listOf("Gravitation", "Simple Harmonic Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_14_c1", name = "Moment of Inertia (I)",
                simple = "Rotational laziness—how hard it is to start or stop spinning something.",
                scientific = "Sum or integral I = ∑mᵢrᵢ² measuring mass distribution relative to the rotation axis.",
                explanation = "Mass far from the axis matters quadratically (r²)! That's why a ring is harder to spin than a disc of equal mass & radius.",
                significance = "Plays the exact role of mass in τ = Iα and K = ½Iω².",
                siUnit = "kg·m²", dimension = "[ML²]",
                example = "Ring: MR²; Disc: ½MR²; Solid Sphere: (2/5)MR²; Hollow Sphere: (2/3)MR².",
                application = "Energy storage in flywheels.",
                misconception = "Thinking I is a fixed property of a body—it depends entirely on the chosen axis!"
            ),
        ),
        laws = listOf(
            law(
                id = "phy_14_l1", name = "Parallel & Perpendicular Axis Theorems", scientist = "Christiaan Huygens & Jakob Steiner",
                statement = "Parallel: I = I_cm + Md². Perpendicular (planar laminas only): I_z = I_x + I_y.",
                simple = "Shift axis outward by adding Md²; for flat plates, z equals x + y.",
                expression = "I = I_cm + Md²,   I_z = I_x + I_y",
                conditions = listOf("Parallel theorem needs one axis through COM; Perpendicular theorem works ONLY for flat 2D laminas"),
                limitations = listOf("Do not apply perpendicular axis theorem to 3D spheres or cylinders!"),
                applications = listOf("Moment of inertia about tangents, edges, or corners"),
                specialCase = "Uniform disc about tangent in plane = MR²/4 + MR² = (5/4)MR²."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_14_f1", chapterId = "phy_14", subtopic = "Rolling Motion",
                name = "Rolling Down an Incline — Acceleration & Speed",
                expr = "a = g sin θ / (1 + I/MR²),   v = √[2gh / (1 + I/MR²)]",
                symbols = mapOf("β = I/MR²" to "Shape factor (Solid sphere 2/5, Disc 1/2, Hollow sphere 2/3, Ring 1)"),
                unit = "m/s², m/s", dim = "[LT⁻²], [LT⁻¹]",
                conditions = "Pure rolling without slipping (static friction prevents slip).",
                application = "Classic race-down-a-ramp comparison problems.",
                recognize = "Keywords: 'rolls without slipping down an inclined plane'.",
                derivation = listOf(
                    "mg sin θ − f = ma; fR = Iα = I(a/R) ⇒ f = Ia/R².",
                    "Substitute f: mg sin θ = (M + I/R²)a ⇒ a = g sin θ / (1 + I/MR²)."
                ),
                example = example(
                    q = "A solid sphere rolls without slipping down a 30° incline (g = 10 m/s²). Find its acceleration.",
                    given = "θ = 30°, I/MR² = 2/5 = 0.4", req = "a",
                    concept = "Pure Rolling", formula = "a = g sin θ / (1 + I/MR²)",
                    reason = "Smaller β reaches bottom first!",
                    sub = "(10 × 0.5) / (1 + 0.4)", calc = listOf("5 / 1.4 ≈ 3.57 m/s²"),
                    ans = "3.57", unit = "m/s²", mistake = "Using g sin θ (ignores rotational inertia)."
                ),
                mistake = "Forgetting minimum friction required: μ_min = (tan θ) / (1 + MR²/I).",
                tip = "Race order (fastest to slowest): Solid Sphere (0.4) > Solid Cylinder/Disc (0.5) > Hollow Sphere (0.67) > Ring (1.0)!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "rotational_analogs"
            ),
            formula(
                id = "phy_14_f2", chapterId = "phy_14", subtopic = "Angular Momentum",
                name = "Torque & Angular Momentum Conservation",
                expr = "τ⃗ = r⃗ × F⃗ = Iα,   L⃗ = r⃗ × p⃗ = Iω + mr⃗_cm×v⃗_cm",
                symbols = mapOf("τ" to "Torque", "L" to "Angular momentum", "ω" to "Angular velocity"),
                unit = "N·m, kg·m²/s", dim = "[ML²T⁻²], [ML²T⁻¹]",
                conditions = "If net external torque about an axis is zero, L is conserved (I₁ω₁ = I₂ω₂).",
                application = "Spinning figure skaters, collapsing stars, rod-bullet collisions.",
                recognize = "Body changes shape or hits a hinged rod with no external torque.",
                derivation = listOf("dL/dt = d(r×p)/dt = v×p + r×(dp/dt) = 0 + τ_ext."),
                example = example(
                    q = "A skater pulls arms in, cutting I from 4 to 1 kg·m². If initial ω = 2 rad/s, find final ω.",
                    given = "I₁=4, ω₁=2, I₂=1", req = "ω₂",
                    concept = "Angular Momentum Conservation", formula = "I₁ω₁ = I₂ω₂",
                    reason = "Internal arm pull creates zero external torque.",
                    sub = "4 × 2 = 1 × ω₂", calc = listOf("ω₂ = 8 rad/s"),
                    ans = "8", unit = "rad/s", mistake = "Conserving rotational KE (KE actually quadruples!)."
                ),
                mistake = "Assuming KE stays constant when a skater pulls arms in (muscle work increases KE!).",
                tip = "Use L = r_⊥·mv for translating objects about any chosen point.",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "rotational_analogs"
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_14_q1", chapterId = "phy_14", diff = DifficultyLevel.MHT_CET,
                prompt = "A solid sphere, disc, and ring of equal mass and radius are released together on an incline (pure rolling). Which reaches the bottom first?",
                options = listOf("Ring", "Disc", "Solid sphere", "All tie together"),
                correctIdx = 2, hint = "Smallest I/MR² accelerates fastest.",
                formulaUsed = "a = g sin θ / (1 + I/MR²)", conceptTested = "Rolling race order",
                steps = listOf("Solid sphere β=2/5 < Disc 1/2 < Ring 1 → Solid sphere wins!")
            ),
        ),
        keyShortcuts = listOf("Total rolling KE = ½Mv²(1 + I/MR²)", "Radius of gyration K = √(I/M)"),
        commonMistakes = listOf("Applying perpendicular axis theorem to a 3D sphere", "Assuming KE is conserved in angular collision"),
        frequentlyTested = listOf("Pure rolling down incline", "Angular momentum conservation in rod collisions", "Parallel axis theorem")
    ),

    // 15. Gravitation
    Chapter(
        id = "phy_15",
        subjectId = SubjectId.PHYSICS,
        number = 15,
        title = "Gravitation",
        subtopics = listOf("Newton's Law of Gravitation", "Variation of g", "Potential & Field", "Escape Velocity", "Satellites & Kepler's Laws"),
        simulation = SimulationType.CIRCULAR_MOTION,
        intro = intro(
            overview = "Gravity holds planets in orbit, tides in rhythm, and stars together. Its inverse-square structure mirrors electrostatics in Class 12.",
            whatItStudies = "Universal gravitation, altitude/depth effects on g, orbital & escape speeds, binding energy, and Kepler's laws.",
            whyImportant = "2–3 reliable questions every year in JEE and MHT-CET.",
            applications = listOf("GPS & geostationary satellites", "Interplanetary launch trajectories", "Black hole Schwarzschild radius"),
            prerequisites = listOf("Circular Motion", "Work, Energy & Power"),
            connections = listOf("Electrostatics (Class 12)", "Rotational Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_15_c1", name = "Gravitational Potential Energy",
                simple = "Energy stored because masses attract; taken as zero at infinite separation, so bound orbits are negative.",
                scientific = "U(r) = −GMm/r representing negative work done by gravity moving m from ∞ to r.",
                explanation = "More negative means deeper inside the gravity well and harder to escape.",
                significance = "Determines escape speed and orbital binding energy.",
                siUnit = "J", dimension = "[ML²T⁻²]",
                example = "On Earth's surface, U = −GMm/R = −mgR.",
                application = "Satellite launch energy budgets.",
                misconception = "Using mgh for satellite launches (only valid when h ≪ R)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_15_l1", name = "Kepler's Laws of Planetary Motion", scientist = "Johannes Kepler",
                statement = "1) Elliptical orbits with Sun at focus. 2) Equal areas in equal times (L conserved). 3) T² ∝ a³.",
                simple = "Closer planets whip faster; outer years grow much longer.",
                expression = "T² = (4π² / GM)·a³",
                conditions = listOf("Central inverse-square gravity, planet mass ≪ star mass"),
                limitations = listOf("Perturbed by multi-planet pulls and general relativity near Mercury"),
                applications = listOf("Satellite period calculation, exoplanet discovery"),
                specialCase = "By law 2, r₁v₁ = r₂v₂ at perihelion and aphelion!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_15_f1", chapterId = "phy_15", subtopic = "Variation of g",
                name = "Gravity with Altitude & Depth",
                expr = "g_h = g₀[R/(R+h)]² ≈ g₀(1 − 2h/R),   g_d = g₀(1 − d/R)",
                symbols = mapOf("R" to "Earth radius (~6400 km)", "h" to "Altitude", "d" to "Depth below surface"),
                unit = "m/s²", dim = "[LT⁻²]",
                conditions = "Approximation g₀(1 − 2h/R) needs h ≪ R; depth formula holds for uniform density sphere.",
                application = "Comparing pendulum clocks in mines vs mountains.",
                recognize = "Asks at what height h does g equal g at depth d (answer: d = 2h for small h!).",
                derivation = listOf("For h ≪ R expand (1+h/R)⁻² ≈ 1−2h/R; inside Earth only enclosed mass M(r/R)³ contributes."),
                example = example(
                    q = "At what depth below Earth's surface is g equal to half its surface value?",
                    given = "g_d = g₀/2", req = "d",
                    concept = "Depth Variation", formula = "g_d = g₀(1 − d/R)",
                    reason = "Linear decrease inside uniform sphere.",
                    sub = "0.5 = 1 − d/R", calc = listOf("d = R/2 = 3200 km"),
                    ans = "3200", unit = "km", mistake = "Using 1 − 2d/R instead of 1 − d/R."
                ),
                mistake = "Confusing factor of 2 (altitude has 2h/R, depth has d/R).",
                tip = "At Earth's center (d = R), g = 0 and potential V = −(3/2)GM/R.",
                diff = DifficultyLevel.MHT_CET
            ),
            formula(
                id = "phy_15_f2", chapterId = "phy_15", subtopic = "Satellites",
                name = "Orbital & Escape Velocity + Satellite Energy",
                expr = "v_o = √(GM/r),   v_e = √(2GM/R) = √2·v_o,   E = −GMm/(2r)",
                symbols = mapOf("r" to "Orbit radius R + h", "E" to "Total orbital energy"),
                unit = "m/s, J", dim = "[LT⁻¹], [ML²T⁻²]",
                conditions = "Circular orbit around spherical central mass M.",
                application = "Spacecraft orbital maneuvers & black hole horizons.",
                recognize = "Keywords: 'escape velocity', 'binding energy', 'geostationary'.",
                derivation = listOf("Equate GMm/r² = mv_o²/r ⇒ v_o = √(GM/r). Set K + U = 0 ⇒ v_e = √(2GM/R)."),
                example = example(
                    q = "If a satellite's K = 200 MJ, find its total mechanical energy E.",
                    given = "K = +200 MJ", req = "E",
                    concept = "Satellite Energy Ratio", formula = "E = −K, U = −2K",
                    reason = "Circular orbits obey the virial ratio K : U : E = 1 : −2 : −1.",
                    sub = "E = −200 MJ", calc = listOf("U = −400 MJ, E = −200 MJ"),
                    ans = "-200", unit = "MJ", mistake = "Forgetting total bound energy is negative."
                ),
                mistake = "Assuming escape velocity depends on launch angle or projectile mass (it doesn't!).",
                tip = "If thrown at speed v > v_e, residual speed at ∞ is √(v² − v_e²).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_15_q1", chapterId = "phy_15", diff = DifficultyLevel.MHT_CET,
                prompt = "The ratio of escape velocity to orbital velocity of a satellite close to Earth's surface is:",
                options = listOf("2", "√2", "1/√2", "4"),
                correctIdx = 1, hint = "Compare √(2GM/R) and √(GM/R).",
                formulaUsed = "v_e = √2 v_o", conceptTested = "Escape vs orbital speed",
                steps = listOf("v_e / v_o = √2.")
            ),
        ),
        keyShortcuts = listOf("Earth v_e ≈ 11.2 km/s, low orbit v_o ≈ 7.9 km/s", "Solid sphere potential at center = (3/2) × surface potential"),
        commonMistakes = listOf("Using ΔU = mgh for large altitudes instead of mgh/(1 + h/R)"),
        frequentlyTested = listOf("Satellite energy ratio K:U:E", "Escape velocity residual speed", "Height vs depth g")
    ),

    // 16. Mechanical Properties of Solids
    Chapter(
        id = "phy_16",
        subjectId = SubjectId.PHYSICS,
        number = 16,
        title = "Mechanical Properties of Solids",
        subtopics = listOf("Stress & Strain", "Hooke's Law", "Elastic Moduli", "Poisson's Ratio", "Elastic Energy Density"),
        simulation = null,
        intro = intro(
            overview = "Real solids stretch, bend, and compress under load. Elasticity describes how strongly a material resists deformation and snaps back.",
            whatItStudies = "Young's, Bulk, and Shear moduli, stress-strain graphs, Poisson's ratio, and elastic energy stored in wires.",
            whyImportant = "Short, high-accuracy formulas with easy scoring potential.",
            applications = listOf("Bridge steel cables", "Building columns", "Seismic wave speed in Earth"),
            prerequisites = listOf("Units & Dimensions", "Work & Energy"),
            connections = listOf("Fluid Mechanics (bulk modulus)", "Waves (sound speed in solids)")
        ),
        concepts = listOf(
            concept(
                id = "phy_16_c1", name = "Stress–Strain Curve",
                simple = "Graph showing how a wire pulls back as you keep stretching it.",
                scientific = "Plot of engineering stress (F/A) vs longitudinal strain (ΔL/L) showing proportional limit, yield point, ultimate strength, and fracture.",
                explanation = "Slope of the linear region is Young's modulus Y; area under linear region is elastic energy per unit volume.",
                significance = "Distinguishes ductile (copper/steel) from brittle (glass) materials.",
                siUnit = "Pa (stress), 1 (strain)", dimension = "[ML⁻¹T⁻²]",
                example = "Steel has higher Y (~2×10¹¹ Pa) than rubber (~10⁶ Pa) — steel is far more elastic!",
                application = "Structural material selection.",
                misconception = "Thinking rubber is more elastic than steel (elasticity means resistance to deformation, not stretchiness!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_16_l1", name = "Hooke's Law of Elasticity", scientist = "Robert Hooke",
                statement = "Within the proportional limit, stress is directly proportional to strain.",
                simple = "Double the pull, double the stretch (until it bends permanently).",
                expression = "Stress = E × Strain   ⇒   Y = (F/A)/(ΔL/L)",
                conditions = listOf("Small deformation within proportional limit"),
                limitations = listOf("Fails past yield point (plastic deformation)"),
                applications = listOf("Springs, steel rods, hydraulic presses"),
                specialCase = "Effective spring constant of a wire: k = YA/L."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_16_f1", chapterId = "phy_16", subtopic = "Elastic Moduli",
                name = "Young's, Bulk & Shear Moduli + Elastic Energy Density",
                expr = "Y = FL/(AΔL),   B = −ΔP/(ΔV/V),   u = ½·Stress·Strain = ½Y(strain)²",
                symbols = mapOf("Y" to "Young's modulus", "B" to "Bulk modulus (1/compressibility)", "u" to "Energy per unit volume"),
                unit = "Pa, J/m³", dim = "[ML⁻¹T⁻²]",
                conditions = "Linear elastic regime.",
                application = "Wire stretching, deep-sea compression, thermal stress YαΔT.",
                recognize = "Keywords: 'elongation of wire', 'bulk modulus', 'energy stored per unit volume'.",
                derivation = listOf("W = ∫F dx = ∫(YA/L)x dx = ½(YA/L)ΔL²; divide by AL ⇒ ½(stress)(strain)."),
                example = example(
                    q = "A wire of length 2 m, area 1 mm², Y = 2×10¹¹ Pa carries 200 N. Find elongation.",
                    given = "F=200 N, L=2 m, A=10⁻⁶ m², Y=2×10¹¹ Pa", req = "ΔL",
                    concept = "Young's Modulus", formula = "ΔL = FL/(YA)",
                    reason = "Direct Hooke's law application.",
                    sub = "(200 × 2) / (2×10¹¹ × 10⁻⁶)", calc = listOf("400 / 2×10⁵ = 2×10⁻³ m = 2 mm"),
                    ans = "2", unit = "mm", mistake = "Forgetting 1 mm² = 10⁻⁶ m² (not 10⁻³ m²!)."
                ),
                mistake = "Confusing elongation under self-weight: ΔL_self = ρgL²/(2Y) = MgL/(2YA).",
                tip = "Relation between moduli: Y = 3B(1 − 2σ) = 2η(1 + σ).",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_16_q1", chapterId = "phy_16", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A wire stretches by ΔL under its own weight Mg. If the same weight M is hung from the bottom of a massless wire of identical material and length, the stretch is:",
                options = listOf("ΔL/2", "ΔL", "2ΔL", "4ΔL"),
                correctIdx = 2, hint = "Self-weight averages over the midpoint L/2.",
                formulaUsed = "ΔL_self = MgL/(2YA)", conceptTested = "Self-weight elongation",
                steps = listOf("Hung weight gives MgL/(YA) = 2 × [MgL/(2YA)] = 2ΔL.")
            ),
        ),
        keyShortcuts = listOf("Breaking stress is independent of length & area", "Thermal stress = YαΔT"),
        commonMistakes = listOf("Converting mm² to m² incorrectly (10⁻⁶, not 10⁻³)"),
        frequentlyTested = listOf("Elastic energy density", "Wire extension under self-weight", "Thermal stress")
    ),

    // 17. Fluid Mechanics
    Chapter(
        id = "phy_17",
        subjectId = SubjectId.PHYSICS,
        number = 17,
        title = "Fluid Mechanics",
        subtopics = listOf("Hydrostatic Pressure & Pascal's Law", "Archimedes' Principle", "Continuity & Bernoulli's Theorem", "Torricelli's Theorem", "Viscosity & Stokes' Law", "Surface Tension & Capillary Rise"),
        simulation = SimulationType.BUOYANCY,
        intro = intro(
            overview = "Fluids flow, exert pressure in all directions, lift submerged objects, and cling to narrow tubes through surface tension.",
            whatItStudies = "Hydrostatics, buoyancy, ideal fluid flow (Bernoulli), viscous drag (Stokes), and capillarity.",
            whyImportant = "One of the richest Class 11 chapters—featured in almost every JEE & MHT-CET paper.",
            applications = listOf("Hydraulic brakes", "Submarines & hot-air balloons", "Airplane wing lift", "Capillary water rise in plants"),
            prerequisites = listOf("Laws of Motion", "Work & Energy"),
            connections = listOf("Thermal Properties", "Kinetic Theory of Gases")
        ),
        concepts = listOf(
            concept(
                id = "phy_17_c1", name = "Surface Tension (T)",
                simple = "The invisible elastic skin pulling a liquid's surface as tight as possible.",
                scientific = "Tangential force per unit length (F/L) or surface energy per unit area (ΔU/ΔA) minimizing free surface area.",
                explanation = "Molecules on the surface miss neighbors above them, creating a net inward pull.",
                significance = "Explains spherical raindrops, capillary action, and soap bubble excess pressure.",
                siUnit = "N/m or J/m²", dimension = "[MT⁻²]",
                example = "Excess pressure: liquid drop = 2T/R, soap bubble (2 surfaces!) = 4T/R.",
                application = "Detergents lower T to wash oil from fabric.",
                misconception = "Using 2T/R for a soap bubble (a bubble has BOTH inner and outer air surfaces → 4T/R!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_17_l1", name = "Pascal's Law", scientist = "Blaise Pascal",
                statement = "Pressure applied anywhere to an enclosed incompressible fluid transmits equally and undiminished in every direction.",
                simple = "Small push on a narrow piston lifts a massive car on a wide piston.",
                expression = "F₁ / A₁ = F₂ / A₂",
                conditions = listOf("Enclosed, incompressible fluid in equilibrium"),
                limitations = listOf("Small pressure drops occur in real flowing or compressible fluids"),
                applications = listOf("Hydraulic lifts, car brakes, dentists' chairs"),
                specialCase = "Mechanical advantage = A₂ / A₁."
            ),
            law(
                id = "phy_17_l2", name = "Archimedes' Principle", scientist = "Archimedes of Syracuse",
                statement = "Any body fully or partially submerged in a fluid experiences an upward buoyant force equal to the weight of fluid displaced.",
                simple = "Buoyant lift equals how heavy the pushed-aside fluid would be.",
                expression = "F_b = ρ_fluid · V_submerged · g",
                conditions = listOf("Static fluid in gravity or effective g_eff"),
                limitations = listOf("In an accelerating elevator, replace g with g_eff = g ± a"),
                applications = listOf("Ships, hydrometers, helium balloons"),
                specialCase = "For a floating body, V_sub / V_total = ρ_body / ρ_fluid."
            ),
            law(
                id = "phy_17_l3", name = "Bernoulli's Principle", scientist = "Daniel Bernoulli",
                statement = "Along a streamline of an ideal fluid, pressure energy + kinetic energy + potential energy per unit volume remains constant.",
                simple = "Where fluid speeds up, its pressure drops.",
                expression = "P + ½ρv² + ρgh = constant",
                conditions = listOf("Steady, incompressible, non-viscous, irrotational flow along a streamline"),
                limitations = listOf("Fails in turbulent or highly viscous flows"),
                applications = listOf("Venturimeter, airplane lift, perfume atomizer, Magnus effect"),
                specialCase = "Gives Torricelli's efflux speed v = √(2gh) for a small hole at depth h."
            ),
            law(
                id = "phy_17_l4", name = "Stokes' Law of Viscosity", scientist = "George Gabriel Stokes",
                statement = "The viscous drag force on a smooth sphere moving slowly through a fluid is 6πηrv.",
                simple = "Small spheres reach steady terminal velocity when drag + buoyancy balances weight.",
                expression = "F_v = 6πηrv,   v_t = (2/9) r²(ρ − σ)g / η",
                conditions = listOf("Laminar (low Reynolds number) flow around a smooth sphere"),
                limitations = listOf("Fails for turbulent high-speed fall or non-spherical shapes"),
                applications = listOf("Raindrop terminal speed, Millikan oil-drop experiment"),
                specialCase = "Terminal velocity v_t ∝ r²!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_17_f1", chapterId = "phy_17", subtopic = "Hydrostatics",
                name = "Hydrostatic Pressure & Equation of Continuity",
                expr = "P = P₀ + ρgh,   A₁v₁ = A₂v₂",
                symbols = mapOf("P₀" to "Atmospheric pressure (~1.01×10⁵ Pa)", "ρ" to "Fluid density", "A" to "Cross-section area", "v" to "Flow speed"),
                unit = "Pa, m³/s", dim = "[ML⁻¹T⁻²], [L³T⁻¹]",
                conditions = "Incompressible fluid; hydrostatic pressure depends only on depth h, not container shape.",
                application = "U-tube manometers, dams, hose nozzle speeds.",
                recognize = "Problem gives depth below surface or narrowing pipe diameter.",
                derivation = listOf("Mass conservation: ρA₁v₁Δt = ρA₂v₂Δt ⇒ A₁v₁ = A₂v₂."),
                example = example(
                    q = "Water flows at 2 m/s in a 4 cm radius pipe narrowing to 2 cm radius. Find new speed.",
                    given = "r₁=4 cm, r₂=2 cm, v₁=2 m/s", req = "v₂",
                    concept = "Continuity Equation", formula = "r₁²v₁ = r₂²v₂",
                    reason = "Area scales as r².",
                    sub = "16 × 2 = 4 × v₂", calc = listOf("v₂ = 8 m/s"),
                    ans = "8", unit = "m/s", mistake = "Using r instead of r²."
                ),
                mistake = "Thinking wider base holds more pressure at the same depth (hydrostatic paradox!).",
                tip = "Remember absolute pressure P = P₀ + gauge pressure ρgh.",
                diff = DifficultyLevel.FOUNDATION, comparisonGroup = "fluid_flow"
            ),
            formula(
                id = "phy_17_f2", chapterId = "phy_17", subtopic = "Efflux",
                name = "Torricelli's Theorem & Efflux Range",
                expr = "v = √(2gh),   R = 2√[h(H − h)]",
                symbols = mapOf("H" to "Total liquid depth", "h" to "Hole depth below free surface"),
                unit = "m/s, m", dim = "[LT⁻¹], [L]",
                conditions = "Tiny hole area a ≪ tank area A.",
                application = "Tank leakage speed and horizontal jet distance.",
                recognize = "Open tank with small orifice at depth h below top.",
                derivation = listOf("Apply Bernoulli between top (v₁≈0, P₀) and hole (P₀, depth h): ρgh = ½ρv² ⇒ v = √(2gh)."),
                example = example(
                    q = "Water tank has height H = 8 m. At what hole depth h is horizontal range maximum?",
                    given = "H = 8 m", req = "h",
                    concept = "Torricelli Range", formula = "R = 2√[h(H−h)]",
                    reason = "Product h(H−h) peaks at h = H/2.",
                    sub = "h = 8 / 2 = 4 m", calc = listOf("R_max = 2√(16) = 8 m = H"),
                    ans = "4", unit = "m", mistake = "Assuming bottom hole gives max range (t_fall becomes 0!)."
                ),
                mistake = "Ignoring factor a/A when hole is not tiny.",
                tip = "Maximum range is always equal to tank height H when hole is at midpoint H/2!",
                diff = DifficultyLevel.JEE_MAIN, comparisonGroup = "fluid_flow"
            ),
            formula(
                id = "phy_17_f3", chapterId = "phy_17", subtopic = "Surface Tension",
                name = "Capillary Rise (Jurin's Law)",
                expr = "h = (2T cos θ) / (rρg)",
                symbols = mapOf("T" to "Surface tension", "θ" to "Contact angle", "r" to "Tube radius", "ρ" to "Liquid density"),
                unit = "m", dim = "[L]",
                conditions = "Narrow cylindrical capillary tube; meniscus weight ignored.",
                application = "Water rising in glass tubes, blotting paper, soil moisture.",
                recognize = "Keywords: 'capillary tube', 'contact angle', 'rises to height h'.",
                derivation = listOf("Upward rim pull 2πrT cos θ balances liquid column weight πr²hρg ⇒ h = 2T cos θ / (rρg)."),
                example = example(
                    q = "Water rises 6 cm in a capillary tube. If tube radius is doubled, find new rise.",
                    given = "h₁ = 6 cm, r₂ = 2r₁", req = "h₂",
                    concept = "Jurin's Law", formula = "h·r = constant",
                    reason = "T, θ, ρ, g unchanged.",
                    sub = "h₂ = 6 / 2", calc = listOf("3 cm"),
                    ans = "3", unit = "cm", mistake = "Using h ∝ 1/r² instead of 1/r."
                ),
                mistake = "Expecting mercury (θ > 90°, cos θ < 0) to rise instead of depress.",
                tip = "If tube length L < h, liquid NEVER overflows—its meniscus flattens so R_eff = Rh/L!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_17_q1", chapterId = "phy_17", diff = DifficultyLevel.JEE_MAIN,
                prompt = "Two rain drops of radius r fall at terminal velocity v. If they coalesce into one single drop, its new terminal velocity is:",
                options = listOf("v", "2^(1/3) v", "2^(2/3) v", "4v"),
                correctIdx = 2, hint = "Volume doubles so R = 2^(1/3) r, and v_t ∝ r².",
                formulaUsed = "v_t ∝ r²", conceptTested = "Coalescing terminal speed",
                steps = listOf("R³ = 2r³ ⇒ R = 2^(1/3) r", "v' = v × (R/r)² = 2^(2/3) v.")
            ),
        ),
        keyShortcuts = listOf("Soap bubble excess P = 4T/R; drop = 2T/R", "8 small drops merge: R = 2r, energy released = 4πR²T(n^(1/3) − 1)"),
        commonMistakes = listOf("Using 2T/R for soap bubble", "Forgetting atmospheric pressure when asked absolute pressure"),
        frequentlyTested = listOf("Bernoulli & Torricelli", "Capillary tube height cut short", "Coalescing drops surface energy")
    ),
)
