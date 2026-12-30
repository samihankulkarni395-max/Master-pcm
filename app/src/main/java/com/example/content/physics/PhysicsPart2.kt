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

val physicsPart2: List<Chapter> = listOf(
    // 7. Relative Motion
    Chapter(
        id = "phy_07",
        subjectId = SubjectId.PHYSICS,
        number = 7,
        title = "Relative Motion",
        subtopics = listOf("1D Relative Velocity", "River–Boat Crossing", "Rain–Man Problems", "Closest Approach", "Collision Condition"),
        simulation = SimulationType.VECTOR_ADDITION,
        intro = intro(
            overview = "Motion is never absolute—it depends on the observer's frame of reference. Shifting to a moving frame turns two-body chaos into simple one-body geometry.",
            whatItStudies = "Relative position, velocity, acceleration, minimum-drift river crossing, rain-umbrella angle, and distance of closest approach.",
            whyImportant = "Eliminates pages of algebra in JEE chasing, crossing, and collision problems.",
            applications = listOf("Air-traffic collision avoidance", "Marine navigation against currents", "Interception radar"),
            prerequisites = listOf("Vectors", "Kinematics"),
            connections = listOf("Projectile Motion", "Laws of Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_07_c1", name = "Reference Frame Shift",
                simple = "Stop one object mentally by subtracting its velocity from everything else.",
                scientific = "Velocity of A relative to B is v⃗_AB = v⃗_A − v⃗_B (Galilean transformation).",
                explanation = "When two projectiles fly together, a⃗_AB = g⃗ − g⃗ = 0! So one projectile sees the other moving in a straight line at constant velocity.",
                significance = "Instant shortcut for two-projectile collision checks.",
                siUnit = "m/s", dimension = "[LT⁻¹]",
                example = "Two cars moving at 60 km/h and 80 km/h in same direction have relative speed 20 km/h.",
                application = "Solving overtaking and train-crossing problems.",
                misconception = "Adding velocities when objects move in the same direction (subtract them!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_07_l1", name = "Galilean Velocity Transformation", scientist = "Galileo Galilei",
                statement = "The velocity of object A relative to frame B equals velocity of A minus velocity of B in the ground frame.",
                simple = "Subtract the observer's motion to see what the observer sees.",
                expression = "v⃗_AB = v⃗_A − v⃗_B,   a⃗_AB = a⃗_A − a⃗_B",
                conditions = listOf("Non-relativistic speeds (v ≪ c)"),
                limitations = listOf("Breaks down near speed of light (requires Lorentz transformation)"),
                applications = listOf("River-boat, wind-aircraft, rain-man"),
                specialCase = "For two freely falling bodies, a⃗_rel = 0."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_07_f1", chapterId = "phy_07", subtopic = "River-Boat",
                name = "Minimum Time & Minimum Drift River Crossing",
                expr = "t_min = d / v_br,   sin θ = v_r / v_br (zero drift if v_br > v_r)",
                symbols = mapOf("d" to "River width", "v_br" to "Swimmer/boat speed in still water", "v_r" to "River flow speed", "θ" to "Upstream angle from perpendicular"),
                unit = "s, rad", dim = "[T], [1]",
                conditions = "Zero drift requires v_br > v_r. If v_br < v_r, drift cannot be zero.",
                application = "Boat navigation and airplane crosswind heading.",
                recognize = "Keywords: 'shortest time', 'shortest path', 'directly opposite point', 'drift'.",
                derivation = listOf(
                    "Across river component = v_br cos θ ⇒ t = d / (v_br cos θ).",
                    "Time is minimum when cos θ = 1 (θ = 0°): t_min = d / v_br.",
                    "Drift x = (v_r − v_br sin θ)t. Set x = 0 ⇒ sin θ = v_r / v_br."
                ),
                example = example(
                    q = "A river is 200 m wide flowing at 3 m/s. A swimmer swims at 5 m/s in still water. Find time to cross along shortest path.",
                    given = "d = 200 m, v_r = 3 m/s, v_br = 5 m/s", req = "t",
                    concept = "Zero-Drift Crossing", formula = "sin θ = v_r/v_br, t = d/(v_br cos θ)",
                    reason = "v_br > v_r so zero drift is possible.",
                    sub = "sin θ = 3/5 ⇒ cos θ = 4/5", calc = listOf("t = 200 / (5 × 4/5) = 200 / 4 = 50 s"),
                    ans = "50", unit = "s", mistake = "Using t_min = 200/5 = 40 s for shortest path."
                ),
                mistake = "Assuming shortest time and shortest path happen together.",
                tip = "Minimum drift when v_br < v_r occurs at sin θ = v_br / v_r (note the inverted ratio!).",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_07_f2", chapterId = "phy_07", subtopic = "Closest Approach",
                name = "Minimum Distance of Closest Approach",
                expr = "d_min = |r⃗_rel × v̂_rel| = d₀ sin α,   t = −(r⃗_rel · v⃗_rel) / |v⃗_rel|²",
                symbols = mapOf("r⃗_rel" to "Initial relative position", "v⃗_rel" to "Relative velocity"),
                unit = "m, s", dim = "[L], [T]",
                conditions = "Constant relative velocity (a⃗_rel = 0).",
                application = "Two ships, aircraft, or vehicles moving at constant velocities.",
                recognize = "Asks 'minimum distance between the two' or 'time of closest approach'.",
                derivation = listOf("Drop perpendicular from stationary observer to the relative velocity line."),
                example = example(
                    q = "Ship A is 10 km east of B, moving north at 30 km/h. B moves east at 40 km/h. Find d_min.",
                    given = "r⃗_AB = 10î km, v⃗_AB = −40î + 30ĵ km/h", req = "d_min",
                    concept = "Closest Approach", formula = "d_min = |r⃗ × v⃗| / |v⃗|",
                    reason = "Relative velocity has constant speed 50 km/h.",
                    sub = "|10î × (−40î + 30ĵ)| / 50", calc = listOf("300 / 50 = 6 km"),
                    ans = "6", unit = "km", mistake = "Forgetting to subtract B's velocity from A's."
                ),
                mistake = "Forgetting absolute value or sign in dot product.",
                tip = "They collide if and only if d_min = 0 (r⃗_rel anti-parallel to v⃗_rel).",
                diff = DifficultyLevel.JEE_ADVANCED
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_07_q1", chapterId = "phy_07", diff = DifficultyLevel.MHT_CET,
                prompt = "Rain falls vertically at 4 m/s. A man walks horizontally at 3 m/s. At what angle to the vertical must he hold his umbrella?",
                options = listOf("37° forward", "53° forward", "37° backward", "45° forward"),
                correctIdx = 0, hint = "v_rm = v_r − v_m.",
                formulaUsed = "tan θ = v_m / v_r", conceptTested = "Rain-man relative velocity",
                steps = listOf("tan θ = 3/4 ⇒ θ = 37° tilted forward (into the apparent slant).")
            ),
        ),
        keyShortcuts = listOf("Relative acceleration between two projectiles in air is always ZERO", "Shortest time crossing = d / v_br (aim straight across)"),
        commonMistakes = listOf("Tilting umbrella away from the direction of running"),
        frequentlyTested = listOf("River-boat min drift & min time", "Closest approach", "Mid-air projectile separation")
    ),

    // 8. Laws of Motion
    Chapter(
        id = "phy_08",
        subjectId = SubjectId.PHYSICS,
        number = 8,
        title = "Laws of Motion",
        subtopics = listOf("Newton's Three Laws", "Free-Body Diagrams", "Connected Blocks & Pulleys", "Constraint Relations", "Pseudo Force", "Spring Cutting"),
        simulation = SimulationType.INCLINED_PLANE,
        intro = intro(
            overview = "Forces cause acceleration. Newton's laws connect geometry (free-body diagrams) to dynamics across blocks, strings, pulleys, wedges, and accelerating elevators.",
            whatItStudies = "Inertia, momentum change, net force, action–reaction pairs, string constraints, and non-inertial pseudo forces.",
            whyImportant = "The backbone of all classical mechanics—every later chapter relies on drawing correct FBDs.",
            applications = listOf("Elevator cables", "Atwood machines", "Rocket thrust & variable mass"),
            prerequisites = listOf("Vectors", "Kinematics"),
            connections = listOf("Friction", "Circular Motion", "Work, Energy & Power", "Rotational Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_08_c1", name = "Normal Reaction & Tension",
                simple = "Contact push perpendicular to surfaces; pulling force inside taut strings.",
                scientific = "Constraint forces that self-adjust magnitude up to breaking limits to enforce no penetration or inextensibility.",
                explanation = "Strings only pull, never push. Normal force only pushes perpendicular to contact surfaces.",
                significance = "Form the internal force unknowns in almost every FBD.",
                siUnit = "N", dimension = "[MLT⁻²]",
                example = "In a static lift, N = mg; accelerating up at a gives N = m(g + a).",
                application = "Weighing-machine apparent weight problems.",
                misconception = "Thinking Normal force and Weight are an action–reaction pair (they act on the SAME body!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_08_l1", name = "Newton's Second Law of Motion", scientist = "Isaac Newton",
                statement = "The rate of change of linear momentum of a body is directly proportional to the net external force and takes place in its direction.",
                simple = "Net force drives acceleration proportional to mass.",
                expression = "F⃗_net = dp⃗/dt = m·a⃗  (for constant m)",
                conditions = listOf("Inertial frame of reference (or include pseudo force in non-inertial frame)"),
                limitations = listOf("For variable mass systems (rockets), use m(dv/dt) = F_ext + v_rel(dm/dt)"),
                applications = listOf("Pulley dynamics, rockets, vehicle braking"),
                specialCase = "If F_net = 0, body stays in equilibrium (rest or constant velocity)."
            ),
            law(
                id = "phy_08_l2", name = "Newton's Third Law of Motion", scientist = "Isaac Newton",
                statement = "To every action there is always an equal and opposite reaction acting on two different bodies.",
                simple = "Forces always come in mirror pairs on two separate objects.",
                expression = "F⃗_12 = −F⃗_21",
                conditions = listOf("Same type of force, simultaneous, acting on two distinct interacting bodies"),
                limitations = listOf("Never cancel on a single body's free-body diagram"),
                applications = listOf("Walking, swimming, rocket recoil"),
                specialCase = "Holds in both inertial and non-inertial frames for real interaction forces."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_08_f1", chapterId = "phy_08", subtopic = "Pulleys",
                name = "Atwood Machine Acceleration & Tension",
                expr = "a = (m₂ − m₁)g / (m₁ + m₂),   T = 2m₁m₂g / (m₁ + m₂)",
                symbols = mapOf("m₁, m₂" to "Hanging masses (m₂ > m₁)", "T" to "String tension"),
                unit = "m/s², N", dim = "[LT⁻²], [MLT⁻²]",
                conditions = "Massless, frictionless pulley and inextensible, massless string.",
                application = "Classic dual-mass vertical pulley problems.",
                recognize = "Two masses hung over a single fixed pulley.",
                derivation = listOf(
                    "m₂g − T = m₂a and T − m₁g = m₁a.",
                    "Add both equations: (m₂ − m₁)g = (m₁ + m₂)a.",
                    "Substitute a back into T = m₁(g + a) = 2m₁m₂g/(m₁+m₂)."
                ),
                example = example(
                    q = "Masses 3 kg and 5 kg hang over an ideal pulley (g = 10 m/s²). Find a and T.",
                    given = "m₁ = 3, m₂ = 5, g = 10", req = "a, T",
                    concept = "Atwood Machine", formula = "a = (m₂−m₁)g/(m₁+m₂), T = 2m₁m₂g/(m₁+m₂)",
                    reason = "Ideal massless string and pulley.",
                    sub = "a = 20/8; T = 300/8", calc = listOf("a = 2.5 m/s²", "T = 37.5 N"),
                    ans = "2.5 m/s², 37.5 N", unit = "m/s², N", mistake = "Taking T = average weight 40 N."
                ),
                mistake = "Setting T equal to the smaller weight m₁g.",
                tip = "Total downward force on the ceiling pulley clamp is 2T (always less than (m₁+m₂)g when accelerating!).",
                diff = DifficultyLevel.MHT_CET
            ),
            formula(
                id = "phy_08_f2", chapterId = "phy_08", subtopic = "Constraint Relations",
                name = "Virtual Work String Constraint",
                expr = "∑ T⃗ · v⃗ = 0   ⇒   ∑ T⃗ · a⃗ = 0",
                symbols = mapOf("T⃗" to "Tension vector acting on each block", "v⃗, a⃗" to "Velocity & acceleration of each block"),
                unit = "W (power)", dim = "[ML²T⁻³]",
                conditions = "Massless, inextensible strings.",
                application = "Instantly relating accelerations in complex multi-pulley systems.",
                recognize = "Movable pulleys where one block moves twice as fast as another.",
                derivation = listOf("Total work done by internal string tensions in any inextensible network is zero."),
                example = example(
                    q = "A movable pulley supports block A (mass 2m) with 2 upward segments of string tied to block B. Find a_B / a_A.",
                    given = "2T on A (up), T on B (down)", req = "a_B / a_A",
                    concept = "Virtual Work Constraint", formula = "∑ T·a = 0",
                    reason = "Avoids differentiating string lengths.",
                    sub = "2T·a_A − T·a_B = 0", calc = listOf("a_B = 2a_A ⇒ ratio = 2"),
                    ans = "2", unit = "ratio", mistake = "Missing one string segment acting on the movable pulley."
                ),
                mistake = "Mixing up + and − signs between tension and chosen acceleration directions.",
                tip = "If T and a point in same direction, positive; opposite, negative.",
                diff = DifficultyLevel.JEE_ADVANCED, rare = true
            ),
            formula(
                id = "phy_08_f3", chapterId = "phy_08", subtopic = "Non-Inertial Frame",
                name = "Pseudo Force & Apparent Weight in Lift",
                expr = "F⃗_pseudo = −m·a⃗_frame,   N = m(g ± a)",
                symbols = mapOf("a⃗_frame" to "Acceleration of observer's frame"),
                unit = "N", dim = "[MLT⁻²]",
                conditions = "Include ONLY when writing Newton's law from an accelerating frame.",
                application = "Pendulum tilted in accelerating car, wedge-block systems, elevator scales.",
                recognize = "Keywords: 'smooth wedge accelerates horizontally', 'inside an accelerating lift'.",
                derivation = listOf("Rearranging F_real = m(a_rel + a_frame) gives F_real − m·a_frame = m·a_rel."),
                example = example(
                    q = "A 60 kg student stands in a lift accelerating down at 2 m/s² (g = 10 m/s²). Find apparent weight.",
                    given = "m = 60, a = 2 downward", req = "N",
                    concept = "Apparent Weight", formula = "N = m(g − a)",
                    reason = "Pseudo force acts upward when lift accelerates down.",
                    sub = "60(10 − 2)", calc = listOf("60 × 8 = 480 N"),
                    ans = "480", unit = "N", mistake = "Using g + a when moving downward while speeding up."
                ),
                mistake = "Including pseudo force when solving in the ground (inertial) frame.",
                tip = "For a block to stay stationary on a smooth wedge of angle θ, wedge must accelerate at a = g tan θ.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_08_q1", chapterId = "phy_08", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A pendulum hangs from the ceiling of a car accelerating horizontally at a = g/√3. Its equilibrium angle with the vertical is:",
                options = listOf("30°", "45°", "60°", "15°"),
                correctIdx = 0, hint = "Balance T sin θ = ma and T cos θ = mg.",
                formulaUsed = "tan θ = a / g", conceptTested = "Pseudo force equilibrium",
                steps = listOf("tan θ = (g/√3)/g = 1/√3 ⇒ θ = 30°.")
            ),
        ),
        keyShortcuts = listOf("In spring cutting, spring force does NOT change instantaneously; string tension DOES", "For blocks in contact pushed by F: a = F/∑m"),
        commonMistakes = listOf("Confusing N and mg as action-reaction pair", "Using ground acceleration instead of relative acceleration inside lift"),
        frequentlyTested = listOf("Pulley constraint relations", "Spring cutting", "Pseudo force on accelerating wedge")
    ),

    // 9. Friction
    Chapter(
        id = "phy_09",
        subjectId = SubjectId.PHYSICS,
        number = 9,
        title = "Friction",
        subtopics = listOf("Static vs Kinetic Friction", "Angle of Friction & Repose", "Two-Block Systems", "Minimum Force to Pull"),
        simulation = SimulationType.INCLINED_PLANE,
        intro = intro(
            overview = "Friction opposes relative sliding tendency between contacting surfaces. Mastering static self-adjustment versus kinetic friction prevents classic JEE traps.",
            whatItStudies = "Static, limiting, and kinetic friction, angle of repose, minimum pulling force, and stacked two-block slipping.",
            whyImportant = "High-frequency question generator in both JEE and MHT-CET.",
            applications = listOf("Car tire grip & braking", "Conveyor belts", "Walking and ladder equilibrium"),
            prerequisites = listOf("Laws of Motion", "Vectors"),
            connections = listOf("Circular Motion", "Work, Energy & Power", "Rotational Motion")
        ),
        concepts = listOf(
            concept(
                id = "phy_09_c1", name = "Self-Adjusting Static Friction",
                simple = "Static friction only pushes back as hard as needed—up to its maximum limit μₛN.",
                scientific = "0 ≤ fₛ ≤ μₛN; equals applied tangential force until slipping threshold.",
                explanation = "Never blindly substitute fₛ = μₛN! First check whether the applied force exceeds μₛN.",
                significance = "Most common misconception trap in Class 11 Mechanics.",
                siUnit = "N", dimension = "[MLT⁻²]",
                example = "If μₛN = 20 N and you push with 8 N, friction is 8 N (NOT 20 N).",
                application = "Two-block and incline equilibrium tests.",
                misconception = "Always writing f = μN even when the object is at rest under a smaller push."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_09_l1", name = "Coulomb–Amontons Laws of Dry Friction", scientist = "Guillaume Amontons & Charles Coulomb",
                statement = "Limiting and kinetic friction are proportional to normal reaction N and independent of apparent contact area.",
                simple = "Heavier press means stronger grip; wider sole doesn't change ideal friction.",
                expression = "f_max = μₛN,   f_k = μ_k N   (usually μ_k < μₛ)",
                conditions = listOf("Rigid dry surfaces at moderate speeds"),
                limitations = listOf("Does not hold for very soft rubber/adhesives or lubricated fluid films"),
                applications = listOf("Braking, clutches, incline stability"),
                specialCase = "On a rough incline of angle θ, slipping begins when tan θ > μₛ."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_09_f1", chapterId = "phy_09", subtopic = "Inclined Plane",
                name = "Angle of Repose & Angle of Friction",
                expr = "tan θ_repose = μₛ,   tan λ = μₛ,   R_contact = √(N² + f²)",
                symbols = mapOf("θ_repose" to "Max incline angle without slipping", "λ" to "Angle between contact force & normal"),
                unit = "rad or deg", dim = "[1]",
                conditions = "Block placed freely on rough incline with no external push.",
                application = "Determining if a block rests or slides down a ramp.",
                recognize = "Compares incline angle θ directly to μₛ.",
                derivation = listOf("At impending motion: mg sin θ = f_max = μₛ mg cos θ ⇒ tan θ = μₛ."),
                example = example(
                    q = "A block rests on an incline of μₛ = 1/√3. Find maximum angle before sliding.",
                    given = "μₛ = 1/√3", req = "θ_max",
                    concept = "Angle of Repose", formula = "tan θ = μₛ",
                    reason = "Impending slip occurs when gravity component matches limiting friction.",
                    sub = "tan θ = 1/√3", calc = listOf("θ = 30°"),
                    ans = "30", unit = "deg", mistake = "Using sin θ = μₛ instead of tan θ = μₛ."
                ),
                mistake = "Setting f = μₛ mg instead of μₛ mg cos θ on an incline.",
                tip = "Minimum force needed to drag a block on a horizontal rough floor is F_min = μₛmg / √(1 + μₛ²) at angle θ = tan⁻¹(μₛ) above horizontal!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_09_q1", chapterId = "phy_09", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A 5 kg block rests on a horizontal floor (μₛ = 0.4, μ_k = 0.3, g = 10 m/s²). A horizontal force of 12 N is applied. The friction force is:",
                options = listOf("20 N", "15 N", "12 N", "0 N"),
                correctIdx = 2, hint = "Compare applied force 12 N with f_max = μₛN = 20 N.",
                formulaUsed = "fₛ ≤ μₛN", conceptTested = "Self-adjusting static friction",
                steps = listOf("f_max = 0.4 × 50 = 20 N", "Since 12 N < 20 N, block stays at rest ⇒ fₛ = 12 N.")
            ),
        ),
        keyShortcuts = listOf("Min pull force on flat floor: μmg / √(1+μ²) at tan⁻¹(μ)", "For block sliding down incline: a = g(sin θ − μ_k cos θ)"),
        commonMistakes = listOf("Blindly writing f = μₛN for static blocks", "Forgetting friction opposes RELATIVE motion, not always total motion"),
        frequentlyTested = listOf("Two-block slipping systems", "Self-adjusting static friction", "Inclined plane with variable force")
    ),

    // 10. Circular Motion
    Chapter(
        id = "phy_10",
        subjectId = SubjectId.PHYSICS,
        number = 10,
        title = "Circular Motion",
        subtopics = listOf("Angular Kinematics", "Centripetal & Tangential Acceleration", "Banking of Roads", "Conical Pendulum", "Vertical Circle"),
        simulation = SimulationType.CIRCULAR_MOTION,
        intro = intro(
            overview = "When force acts perpendicular to velocity, speed may stay constant while direction continuously bends into a circle.",
            whatItStudies = "Angular variables (θ, ω, α), centripetal acceleration, banked curves, conical pendulums, and minimum loop-the-loop speeds.",
            whyImportant = "Connects straight-line dynamics directly to rotation, gravitation, and planetary orbits.",
            applications = listOf("Highway curve banking", "Centrifuges", "Roller-coaster vertical loops"),
            prerequisites = listOf("Vectors", "Laws of Motion", "Friction"),
            connections = listOf("Work, Energy & Power", "Rotational Motion", "Gravitation")
        ),
        concepts = listOf(
            concept(
                id = "phy_10_c1", name = "Centripetal Force",
                simple = "The inward tug that keeps something turning in a circle.",
                scientific = "Not a new fundamental force, but the net radial inward force required to produce a_c = v²/r.",
                explanation = "Gravity provides it for orbits, tension provides it for strings, friction/normal provides it for cars.",
                significance = "Never add 'centripetal force' separately alongside tension/gravity in an inertial FBD!",
                siUnit = "N", dimension = "[MLT⁻²]",
                example = "Stone tied to string: T = mv²/r.",
                application = "Road banking design.",
                misconception = "Drawing centrifugal force inside a ground-frame free-body diagram."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_10_l1", name = "Radial Dynamics Principle", scientist = "Christiaan Huygens",
                statement = "A particle moving on a circle of radius r experiences inward acceleration v²/r = ω²r.",
                simple = "Faster turn or tighter radius needs much stronger inward force.",
                expression = "F_c = mv²/r = mω²r,   a_net = √(a_t² + a_c²)",
                conditions = listOf("Instantaneous circular path of radius r"),
                limitations = listOf("Speed changes require tangential force F_t = m·dv/dt"),
                applications = listOf("Satellites, banked tracks, cyclones"),
                specialCase = "In uniform circular motion, a_t = 0 and speed is constant (though velocity changes)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_10_f1", chapterId = "phy_10", subtopic = "Banking",
                name = "Optimal & Safe Speed on Banked Road",
                expr = "v_ideal = √(rg tan θ),   v_max = √[rg(μ + tan θ)/(1 − μ tan θ)]",
                symbols = mapOf("r" to "Radius of curve", "θ" to "Banking angle", "μ" to "Coefficient of static friction"),
                unit = "m/s", dim = "[LT⁻¹]",
                conditions = "v_max requires 1 − μ tan θ > 0; otherwise no upper limit from slipping.",
                application = "Designing safe highway and velodrome turns.",
                recognize = "Problem gives turn radius, banking angle θ, and friction μ.",
                derivation = listOf(
                    "Balance vertical: N cos θ − f sin θ = mg.",
                    "Radial inward: N sin θ + f cos θ = mv²/r.",
                    "Set f = μN and divide to get v_max."
                ),
                example = example(
                    q = "A curve of radius 100 m is banked at 45° with no friction (g = 10 m/s²). Find ideal speed.",
                    given = "r = 100 m, θ = 45°, g = 10", req = "v_ideal",
                    concept = "Banking of Roads", formula = "v = √(rg tan θ)",
                    reason = "Frictionless optimal speed.",
                    sub = "√(100 × 10 × 1)", calc = listOf("√1000 ≈ 31.62 m/s"),
                    ans = "31.62", unit = "m/s", mistake = "Using v = √(μrg) on a banked frictionless track."
                ),
                mistake = "Flipping signs between v_max (+μ top, −μ bottom) and v_min (−μ top, +μ bottom).",
                tip = "Remember v_ideal = √(rg tan θ) produces zero sideways tire wear!",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_10_f2", chapterId = "phy_10", subtopic = "Vertical Circle",
                name = "Critical Speeds in Vertical Circle (String)",
                expr = "v_bottom ≥ √(5gR),   v_mid = √(3gR),   v_top ≥ √(gR)",
                symbols = mapOf("R" to "Length of string / circle radius"),
                unit = "m/s", dim = "[LT⁻¹]",
                conditions = "Light flexible string (cannot push). For a rigid LIGHT ROD, v_bottom ≥ √(4gR) and v_top ≥ 0!",
                application = "Roller coasters, looping aircraft, buckets of water.",
                recognize = "Keywords: 'just completes the vertical circle'.",
                derivation = listOf(
                    "At top, critical T = 0 ⇒ mg = mv_top²/R ⇒ v_top = √(gR).",
                    "Energy conservation from bottom to top: ½mv_bottom² = ½mv_top² + 2mgR ⇒ v_bottom = √(5gR)."
                ),
                example = example(
                    q = "Find minimum speed at bottom of a 2 m string to complete a vertical circle (g = 10 m/s²).",
                    given = "R = 2 m, g = 10", req = "v_min",
                    concept = "Vertical Circular Motion", formula = "v_min = √(5gR)",
                    reason = "String requires non-negative tension at top.",
                    sub = "√(5 × 10 × 2)", calc = listOf("√100 = 10 m/s"),
                    ans = "10", unit = "m/s", mistake = "Using √(4gR) for a string (that's only for a rigid rod!)."
                ),
                mistake = "Forgetting tension difference T_bottom − T_top = 6mg (independent of launch speed!).",
                tip = "Golden rule: T_bottom − T_top = 6mg always when full circle is completed.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_10_q1", chapterId = "phy_10", diff = DifficultyLevel.JEE_MAIN,
                prompt = "A particle just completes a vertical circle of radius R attached to a massless rod. Its minimum speed at the lowest point is:",
                options = listOf("√(5gR)", "√(4gR)", "√(3gR)", "√(2gR)"),
                correctIdx = 1, hint = "A rigid rod can reach top with v_top = 0.",
                formulaUsed = "½mv² = mg(2R)", conceptTested = "Rod vs string in vertical circle",
                steps = listOf("At top v_top → 0", "½mv_bottom² = 2mgR ⇒ v_bottom = √(4gR).")
            ),
        ),
        keyShortcuts = listOf("T_bottom − T_top = 6mg", "Conical pendulum T = 2π√(L cos θ / g)"),
        commonMistakes = listOf("Confusing rod √(4gR) with string √(5gR)", "Drawing F_c as an extra arrow"),
        frequentlyTested = listOf("Banked curves with friction", "Vertical circle slack point", "Total acceleration √(a_t² + a_c²)")
    ),

    // 11. Work, Energy and Power
    Chapter(
        id = "phy_11",
        subjectId = SubjectId.PHYSICS,
        number = 11,
        title = "Work, Energy and Power",
        subtopics = listOf("Work Done", "Kinetic & Potential Energy", "Work-Energy Theorem", "Conservative Forces & Equilibrium", "Power"),
        simulation = null,
        intro = intro(
            overview = "Energy methods let you jump directly from start to finish without tracking acceleration or time at every intermediate step.",
            whatItStudies = "Work, kinetic & potential energy, spring energy, equilibrium stability, and power.",
            whyImportant = "Often cuts 10-line Newton's law derivations down to 2 clean lines.",
            applications = listOf("Hydroelectric turbines", "Automotive engine power", "Spring bumpers & archery"),
            prerequisites = listOf("Vectors (dot product)", "Integrals", "Laws of Motion"),
            connections = listOf("Collision", "Gravitation", "SHM", "Thermodynamics")
        ),
        concepts = listOf(
            concept(
                id = "phy_11_c1", name = "Conservative Force",
                simple = "A force whose work depends ONLY on start and end points—never the path taken.",
                scientific = "A force field whose closed-loop work vanishes (∮F⃗·dr⃗ = 0), expressible as F = −∇U.",
                explanation = "Gravity, ideal springs, and electrostatic forces are conservative. Friction and air drag are non-conservative.",
                significance = "Allows us to define potential energy U.",
                siUnit = "N", dimension = "[MLT⁻²]",
                example = "Lifting a book straight up or up a winding staircase takes the same work against gravity: mgh.",
                application = "Mechanical energy conservation.",
                misconception = "Defining potential energy for friction (impossible because work is path-dependent!)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_11_l1", name = "Work–Energy Theorem", scientist = "Gaspard-Gustave de Coriolis",
                statement = "The net work done by ALL forces (conservative, non-conservative, external, pseudo) equals the change in kinetic energy.",
                simple = "Total work in equals kinetic energy gained.",
                expression = "W_all = ΔK = ½mv_f² − ½mv_i²",
                conditions = listOf("ALWAYS valid in both inertial and non-inertial frames (include pseudo force work!)"),
                limitations = listOf("Requires careful accounting of work done by every force"),
                applications = listOf("Solving variable-force, friction, and curved-track problems effortlessly"),
                specialCase = "If only conservative forces do work, K_i + U_i = K_f + U_f."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_11_f1", chapterId = "phy_11", subtopic = "Equilibrium",
                name = "Force from Potential Energy & Stability",
                expr = "F = −dU/dx,   Stable: d²U/dx² > 0,   Unstable: d²U/dx² < 0",
                symbols = mapOf("U(x)" to "Potential energy function"),
                unit = "N", dim = "[MLT⁻²]",
                conditions = "Conservative force field in 1D.",
                application = "Finding equilibrium bond lengths, valley traps, and potential graphs.",
                recognize = "Problem gives U(x) = a/x¹² − b/x⁶ or similar graph.",
                derivation = listOf("dU = −dW = −F dx ⇒ F = −dU/dx."),
                example = example(
                    q = "If U(x) = 3x² − 12x + 5 (J), find equilibrium position and stability.",
                    given = "U(x) = 3x² − 12x + 5", req = "x_eq & type",
                    concept = "Potential Equilibrium", formula = "F = −dU/dx = 0",
                    reason = "Equilibrium occurs at zero force.",
                    sub = "dU/dx = 6x − 12 = 0 ⇒ x = 2 m", calc = listOf("d²U/dx² = 6 > 0 → Stable"),
                    ans = "x = 2 m (Stable)", unit = "m", mistake = "Forgetting the minus sign in F = −dU/dx."
                ),
                mistake = "Thinking F = 0 implies U = 0.",
                tip = "A ball in a bowl = U minimum (stable); balanced on a hill = U maximum (unstable).",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_11_f2", chapterId = "phy_11", subtopic = "Power",
                name = "Instantaneous Power",
                expr = "P = dW/dt = F⃗ · v⃗ = Fv cos θ",
                symbols = mapOf("F⃗" to "Applied force", "v⃗" to "Instantaneous velocity"),
                unit = "W (J/s)", dim = "[ML²T⁻³]",
                conditions = "Valid instantaneously; average power = W_total / t_total.",
                application = "Maximum speed of cars against drag, water pumps.",
                recognize = "Keywords: 'constant power engine', 'water pumped per second'.",
                derivation = listOf("P = d(F⃗·dr⃗)/dt = F⃗ · (dr⃗/dt) = F⃗ · v⃗."),
                example = example(
                    q = "A car moves at constant 20 m/s under 1500 N resistive force. Find engine power.",
                    given = "F = 1500 N, v = 20 m/s", req = "P",
                    concept = "Instantaneous Power", formula = "P = Fv",
                    reason = "Constant speed implies engine force equals resistance.",
                    sub = "1500 × 20", calc = listOf("30,000 W = 30 kW"),
                    ans = "30", unit = "kW", mistake = "Forgetting to convert watts to kilowatts."
                ),
                mistake = "Assuming constant power gives constant acceleration (a ∝ 1/v!).",
                tip = "Under constant power from rest: v ∝ t^(1/2) and x ∝ t^(3/2)!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_11_q1", chapterId = "phy_11", diff = DifficultyLevel.JEE_ADVANCED,
                prompt = "A particle moves from rest under a constant power source. Its displacement s varies with time t as:",
                options = listOf("s ∝ t", "s ∝ t^(3/2)", "s ∝ t²", "s ∝ t^(1/2)"),
                correctIdx = 1, hint = "P = mv(dv/dt) = constant ⇒ v² ∝ t.",
                formulaUsed = "P = Fv = mv(dv/dt)", conceptTested = "Constant power kinematics",
                steps = listOf("∫v dv = ∫(P/m)dt ⇒ ½v² = Pt/m ⇒ v ∝ t^(1/2)", "Integrate again: s ∝ t^(3/2).")
            ),
        ),
        keyShortcuts = listOf("Spring energy: U = ½kx²", "Work by static friction on a system of two blocks sums to zero"),
        commonMistakes = listOf("Forgetting minus sign in F = −dU/dx", "Dropping work done by pseudo force in non-inertial WET"),
        frequentlyTested = listOf("Work-Energy Theorem with friction", "U(x) stability graphs", "Constant power motion")
    ),

    // 12. Centre of Mass
    Chapter(
        id = "phy_12",
        subjectId = SubjectId.PHYSICS,
        number = 12,
        title = "Centre of Mass",
        subtopics = listOf("Discrete & Continuous COM", "Cavity Problems", "Motion of COM", "Conservation of Linear Momentum", "Variable Mass (Rocket)"),
        simulation = null,
        intro = intro(
            overview = "Even a tumbling, exploding object obeys a miraculously simple law: its Centre of Mass moves as if all mass sat at that single point and all external forces acted there.",
            whatItStudies = "Locating COM for discrete/continuous bodies, negative-mass cavity tricks, momentum conservation, and rocket propulsion.",
            whyImportant = "Essential bridge to collisions and rotational dynamics.",
            applications = listOf("Rocket staging & thrust", "Bomb explosion fragments", "Naval stability"),
            prerequisites = listOf("Integration", "Vectors", "Laws of Motion"),
            connections = listOf("Collision", "Rotational Motion", "Gravitation")
        ),
        concepts = listOf(
            concept(
                id = "phy_12_c1", name = "Centre of Mass (COM)",
                simple = "The mass-weighted average balance point of a system.",
                scientific = "The point r⃗_cm = (∑mᵢr⃗ᵢ) / (∑mᵢ) where internal forces cancel completely in Newton's second law.",
                explanation = "COM does not have to lie inside solid material (e.g., center of a hollow ring).",
                significance = "Simplifies many-body dynamics to single-point motion.",
                siUnit = "m", dimension = "[L]",
                example = "Two equal masses have COM exactly at their midpoint.",
                application = "Tracking fragment explosions where F_ext = mg stays unchanged.",
                misconception = "Thinking COM always coincides with Centre of Gravity (only true in uniform gravity)."
            ),
        ),
        laws = listOf(
            law(
                id = "phy_12_l1", name = "Conservation of Linear Momentum", scientist = "Isaac Newton",
                statement = "When net external force on a system is zero, total linear momentum remains constant.",
                simple = "Internal blasts or pushes cannot move the Centre of Mass.",
                expression = "F⃗_ext = 0 ⇒ P⃗_total = constant,  a⃗_cm = 0",
                conditions = listOf("Net external force along the considered axis is zero"),
                limitations = listOf("Can hold along x even while gravity acts along y!"),
                applications = listOf("Recoil of guns, exploding shells, man walking on boat"),
                specialCase = "If COM starts at rest and F_ext = 0, then ∑mᵢΔr⃗ᵢ = 0."
            ),
        ),
        formulas = listOf(
            formula(
                id = "phy_12_f1", chapterId = "phy_12", subtopic = "Standard COM Positions",
                name = "Standard Continuous Body COMs",
                expr = "Semicircular ring: 2R/π | Disc: 4R/3π | Hollow hemi: R/2 | Solid hemi: 3R/8 | Solid cone: h/4",
                symbols = mapOf("R" to "Radius", "h" to "Height measured from base"),
                unit = "m", dim = "[L]",
                conditions = "Uniform density bodies, measured from flat base/diameter.",
                application = "Instant recall for composite & cavity COM problems.",
                recognize = "Problem combines shapes like cone + hemisphere or cuts a hole from a disc.",
                derivation = listOf("Compute y_cm = (∫y dm) / M using symmetric strips/shells."),
                example = example(
                    q = "A circular hole of radius R/2 is cut touching the edge of a uniform disc of radius R. Find shift in COM.",
                    given = "Disc mass M (at 0), removed disc mass −M/4 (at R/2)", req = "x_cm",
                    concept = "Negative Mass Method", formula = "x_cm = (M·0 − (M/4)(R/2)) / (M − M/4)",
                    reason = "Treat cavity as negative mass.",
                    sub = "(−MR/8) / (3M/4)", calc = listOf("x_cm = −R/6 (shift = R/6 away from hole)"),
                    ans = "R/6", unit = "m", mistake = "Using area ∝ R instead of R²."
                ),
                mistake = "Forgetting hollow vs solid hemisphere (R/2 vs 3R/8).",
                tip = "For cavity problems, always use negative mass: (M₁x₁ − M₂x₂)/(M₁ − M₂).",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "phy_12_f2", chapterId = "phy_12", subtopic = "Rocket",
                name = "Rocket Propulsion (Tsiolkovsky Equation)",
                expr = "F_thrust = v_rel |dm/dt|,   v = v₀ + v_rel ln(m₀/m) − gt",
                symbols = mapOf("v_rel" to "Exhaust speed relative to rocket", "m₀, m" to "Initial & instantaneous mass"),
                unit = "N, m/s", dim = "[MLT⁻²], [LT⁻¹]",
                conditions = "Uniform exhaust velocity relative to rocket.",
                application = "Multi-stage orbital launch vehicles.",
                recognize = "Keywords: 'fuel ejected', 'sand leaks from cart', 'variable mass'.",
                derivation = listOf("From m(dv/dt) = −mg − v_rel(dm/dt), integrate from m₀ to m."),
                example = example(
                    q = "A rocket ejects gas at 1000 m/s relative to itself at 5 kg/s. Find thrust force.",
                    given = "v_rel = 1000 m/s, dm/dt = 5 kg/s", req = "F_thrust",
                    concept = "Rocket Thrust", formula = "F = v_rel |dm/dt|",
                    reason = "Rate of momentum ejected creates reaction thrust.",
                    sub = "1000 × 5", calc = listOf("5000 N"),
                    ans = "5000", unit = "N", mistake = "Multiplying by total rocket mass."
                ),
                mistake = "Forgetting to subtract mg when computing net upward acceleration.",
                tip = "At lift-off, acceleration a = (F_thrust − m₀g) / m₀.",
                diff = DifficultyLevel.JEE_MAIN, rare = true
            ),
        ),
        questions = listOf(
            mcq(
                id = "phy_12_q1", chapterId = "phy_12", diff = DifficultyLevel.MHT_CET,
                prompt = "A 50 kg boy stands on one end of a 100 kg, 6 m long boat floating in still water. He walks to the other end. How far does the boat shift?",
                options = listOf("1 m", "2 m", "3 m", "4 m"),
                correctIdx = 1, hint = "COM stays fixed: m₁Δx₁ + m₂Δx₂ = 0.",
                formulaUsed = "x_boat = m·L / (m + M)", conceptTested = "COM stays stationary",
                steps = listOf("x = (50 × 6)/(50 + 100) = 300/150 = 2 m opposite to boy.")
            ),
        ),
        keyShortcuts = listOf("Boat shift = mL/(m+M)", "Hollow cone COM = h/3, Solid cone COM = h/4"),
        commonMistakes = listOf("Measuring hemisphere COM from apex instead of base"),
        frequentlyTested = listOf("Cavity negative mass method", "Exploding projectile COM continuation", "Boat shift")
    ),
)
