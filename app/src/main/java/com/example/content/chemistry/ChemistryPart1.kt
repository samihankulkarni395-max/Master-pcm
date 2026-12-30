package com.example.content.chemistry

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

val chemistryPart1: List<Chapter> = listOf(
    // 1. Mole Concept
    Chapter(
        id = "chem_01", subjectId = SubjectId.CHEMISTRY, number = 1, title = "Mole Concept",
        subtopics = listOf("Molar Mass & Avogadro Number", "Stoichiometry & Limiting Reagent", "Empirical & Molecular Formula", "Concentration Terms", "Percentage Yield"),
        simulation = null,
        intro = intro(
            overview = "The mole is the bridge between the atomic world we cannot see and the grams/litres we weigh in the laboratory.",
            whatItStudies = "Counting atoms/molecules, balancing reactions, limiting reagents, empirical formulas, and solution concentrations.",
            whyImportant = "Required in almost every physical chemistry numerical across JEE & MHT-CET.",
            applications = listOf("Pharmaceutical dosing", "Industrial reaction yields", "Titration analysis"),
            prerequisites = listOf("Basic arithmetic", "Periodic table atomic masses"),
            connections = listOf("Redox Reactions", "Chemical & Ionic Equilibrium", "Gaseous State", "Solutions (Class 12)")
        ),
        concepts = listOf(
            concept(
                id = "chem_01_c1", name = "Limiting Reagent",
                simple = "The reactant that runs out first and halts the entire reaction.",
                scientific = "The reactant with the smallest ratio of (moles available / stoichiometric coefficient).",
                explanation = "Never just pick the reactant with fewer grams or fewer moles—always divide by its balanced equation coefficient!",
                significance = "Controls maximum possible product formed.",
                siUnit = "mol", dimension = "[N]",
                example = "In 2H₂ + O₂ → 2H₂O, 3 mol H₂ + 2 mol O₂: H₂/2 = 1.5 < O₂/1 = 2 ⇒ H₂ is limiting.",
                application = "Industrial chemical cost optimization.",
                misconception = "Picking the reactant with fewer moles without dividing by stoichiometric coefficient."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_01_l1", name = "Law of Conservation of Mass & POAC", scientist = "Antoine Lavoisier",
                statement = "Matter is neither created nor destroyed in a chemical reaction; moles of each atom stay conserved (POAC).",
                simple = "Atom count before reaction equals atom count after reaction.",
                expression = "n_atoms(reactants) = n_atoms(products)",
                conditions = listOf("Chemical reactions (non-nuclear)"),
                limitations = listOf("Does not apply to nuclear reactions where ΔE = Δmc²"),
                applications = listOf("Solving multi-step reactions without balancing every equation"),
                specialCase = "1 mole of any ideal gas at STP (273.15 K, 1 atm) occupies 22.4 L (or 22.7 L at 1 bar)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_01_f1", chapterId = "chem_01", subtopic = "Core Mole Formulas",
                name = "Three Golden Ways to Compute Moles",
                expr = "n = w / M = N / N_A = V_STP / 22.4 L",
                symbols = mapOf("w" to "Mass in g", "M" to "Molar mass (g/mol)", "N_A" to "6.022 × 10²³ mol⁻¹"),
                unit = "mol", dim = "[N]",
                conditions = "V / 22.4 L valid strictly for ideal gases at 0°C, 1 atm (22.7 L at 1 bar).",
                application = "Converting between mass, particle count, and gas volume.",
                recognize = "Keywords: 'number of molecules', 'volume at STP', 'limiting reagent'.",
                derivation = listOf("Defined so 1 mole of ¹²C weighs exactly 12 g and contains N_A atoms."),
                example = example(
                    q = "Find number of oxygen atoms in 88 g of CO₂.",
                    given = "w = 88 g, M(CO₂) = 44 g/mol", req = "N(O atoms)",
                    concept = "Mole & Atom Count", formula = "n = w/M; O atoms = 2 × n × N_A",
                    reason = "Each CO₂ contains 2 oxygen atoms.",
                    sub = "n = 88/44 = 2 mol ⇒ 4 N_A", calc = listOf("4 × 6.022×10²³ = 2.41×10²⁴ atoms"),
                    ans = "4 N_A", unit = "atoms", mistake = "Forgetting to multiply by 2 for oxygen atoms."
                ),
                mistake = "Using 22.4 L for liquids or solids!",
                tip = "For density-based Molarity shortcut: M = (10 × %w/w × d) / M_solute.",
                diff = DifficultyLevel.FOUNDATION
            ),
            formula(
                id = "chem_01_f2", chapterId = "chem_01", subtopic = "Concentration",
                name = "Molarity, Molality & Dilution Law",
                expr = "M = n / V(L),   m = n / W_solvent(kg),   M₁V₁ = M₂V₂",
                symbols = mapOf("M" to "Molarity (temp-dependent)", "m" to "Molality (temp-independent)"),
                unit = "mol/L, mol/kg", dim = "[NL⁻³], [NM⁻¹]",
                conditions = "Molality and mole fraction do NOT change with temperature!",
                application = "Lab dilutions and colligative properties.",
                recognize = "Keywords: 'temperature-independent', 'diluted to', 'molality'.",
                derivation = listOf("Total solute moles stay fixed when pure solvent is added: n₁ = n₂ ⇒ M₁V₁ = M₂V₂."),
                example = example(
                    q = "How much water must be added to 100 mL of 2 M HCl to make it 0.5 M?",
                    given = "M₁=2, V₁=100 mL, M₂=0.5", req = "V_added",
                    concept = "Dilution", formula = "M₁V₁ = M₂V₂",
                    reason = "Moles of HCl stay constant.",
                    sub = "2 × 100 = 0.5 × V₂ ⇒ V₂ = 400 mL", calc = listOf("Added water = 400 − 100 = 300 mL"),
                    ans = "300", unit = "mL", mistake = "Reporting final volume 400 mL instead of added water 300 mL."
                ),
                mistake = "Confusing Molarity (solution L) with Molality (solvent kg).",
                tip = "Temperature-independent units: molality (m), mole fraction (χ), %w/w.",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_01_q1", chapterId = "chem_01", diff = DifficultyLevel.MHT_CET,
                prompt = "Which concentration term is strictly independent of temperature?",
                options = listOf("Molarity", "Normality", "Molality", "Formality"),
                correctIdx = 2, hint = "Look for mass only, no volume.",
                formulaUsed = "m = n / W_solvent(kg)", conceptTested = "Temperature dependence",
                steps = listOf("Volume expands with heat, so M, N, and F change; molality uses mass only.")
            ),
        ),
        keyShortcuts = listOf("Molarity = (10 × d × %w/w) / M_solute", "1/m = (d/M) − (M_solute/1000)"),
        commonMistakes = listOf("Using 22.4 L for liquid water", "Confusing total volume with volume of water added"),
        frequentlyTested = listOf("Limiting reagent", "Empirical formula", "Molarity–molality conversion")
    ),

    // 2. Atomic Structure
    Chapter(
        id = "chem_02", subjectId = SubjectId.CHEMISTRY, number = 2, title = "Atomic Structure",
        subtopics = listOf("Bohr Model & Hydrogen Spectrum", "Photoelectric Effect", "de Broglie Wavelength", "Heisenberg Uncertainty", "Quantum Numbers & Orbitals"),
        simulation = SimulationType.BOHR_ATOM,
        intro = intro(
            overview = "Inside the atom, classical physics gives way to quantized energy levels, wave-particle duality, and probabilistic orbitals.",
            whatItStudies = "Bohr orbits, Rydberg emission lines, photoelectric thresholds, matter waves, and all four quantum numbers.",
            whyImportant = "High-weightage chapter in both Chemistry and Class 12 Modern Physics!",
            applications = listOf("Neon signs & spectroscopy", "Solar cells", "Electron microscopes & lasers"),
            prerequisites = listOf("Mole Concept", "Waves basics"),
            connections = listOf("Periodic Table", "Chemical Bonding", "Physics: Dual Nature & Atoms")
        ),
        concepts = listOf(
            concept(
                id = "chem_02_c1", name = "Four Quantum Numbers (n, l, m_l, m_s)",
                simple = "The complete postal address of an electron inside an atom.",
                scientific = "n = shell (1,2,…), l = subshell (0 to n−1), m_l = orbital (−l to +l), m_s = spin (±½).",
                explanation = "No two electrons in an atom can share the same set of all four quantum numbers (Pauli exclusion).",
                significance = "Generates the entire Periodic Table structure!",
                siUnit = "Dimensionless", dimension = "[1]",
                example = "Radial nodes = n − l − 1; Angular nodes = l; Total nodes = n − 1.",
                application = "Writing electron configurations & counting orbital nodes.",
                misconception = "Allowing l = n (e.g., 2d orbital does NOT exist!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_02_l1", name = "Heisenberg's Uncertainty Principle", scientist = "Werner Heisenberg",
                statement = "It is impossible to simultaneously measure exact position and exact momentum of a quantum particle.",
                simple = "The sharper you pin down position, the blurrier momentum becomes.",
                expression = "Δx · Δp ≥ h / (4π)   ⇔   Δx · Δv ≥ h / (4πm)",
                conditions = listOf("Applies to all matter, significant only for tiny masses like electrons"),
                limitations = listOf("Does NOT stem from faulty instruments—it is a fundamental quantum law"),
                applications = listOf("Rules out sharp circular Bohr orbits for electrons"),
                specialCase = "Energy–time form: ΔE · Δt ≥ h / (4π)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_02_f1", chapterId = "chem_02", subtopic = "Bohr Model",
                name = "Bohr Radius, Velocity & Energy Levels",
                expr = "rₙ = 0.529·n²/Z Å,   Eₙ = −13.6·Z²/n² eV,   1/λ = R_H Z²(1/n₁² − 1/n₂²)",
                symbols = mapOf("n" to "Shell number", "Z" to "Atomic number", "R_H" to "1.097×10⁷ m⁻¹"),
                unit = "Å, eV, m⁻¹", dim = "[L], [ML²T⁻²], [L⁻¹]",
                conditions = "Valid strictly for ONE-electron hydrogen-like species (H, He⁺, Li²⁺, Be³⁺)!",
                application = "Atomic emission spectra: Lyman (UV, n₁=1), Balmer (Visible, n₁=2), Paschen (IR, n₁=3).",
                recognize = "Problem names He⁺, Li²⁺, or hydrogen transition n₂ → n₁.",
                derivation = listOf("Combine mv²/r = kZe²/r² with Bohr quantization mvr = nh/(2π)."),
                example = example(
                    q = "Find wavelength of photon emitted for n = 2 → 1 in Hydrogen (ΔE = 10.2 eV).",
                    given = "ΔE = 10.2 eV, hc ≈ 1240 eV·nm", req = "λ",
                    concept = "Photon Energy", formula = "λ (nm) = 1240 / ΔE(eV)",
                    reason = "Fastest shortcut in JEE spectra numericals.",
                    sub = "1240 / 10.2", calc = listOf("≈ 121.6 nm (UV, Lyman-α)"),
                    ans = "121.6", unit = "nm", mistake = "Forgetting Bohr works only for 1-electron ions."
                ),
                mistake = "Applying Bohr's formula to neutral He or Li atoms (multi-electron!).",
                tip = "Magic number: E(eV) ≈ 12400 / λ(Å) = 1240 / λ(nm). And max spectral lines from n to 1 = n(n−1)/2.",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "chem_02_f2", chapterId = "chem_02", subtopic = "Wave-Particle Duality",
                name = "de Broglie Wavelength & Orbital Nodes",
                expr = "λ = h / p = h / √(2mK),   Total Nodes = n − 1 (Radial: n−l−1, Angular: l)",
                symbols = mapOf("h" to "6.626×10⁻³⁴ J·s", "K" to "Kinetic energy"),
                unit = "m", dim = "[L]",
                conditions = "Non-relativistic speeds.",
                application = "Electron diffraction & counting nodal surfaces of 3p, 3d, 4s orbitals.",
                recognize = "Mentions accelerated electron across V volts: λ(Å) ≈ 12.27/√V.",
                derivation = listOf("Combine E = hν = hc/λ with E = pc ⇒ λ = h/p."),
                example = example(
                    q = "How many radial and angular nodes does a 4p orbital have?",
                    given = "n = 4, l = 1 (p-subshell)", req = "Nodes",
                    concept = "Orbital Nodes", formula = "Radial = n−l−1, Angular = l",
                    reason = "Direct quantum number count.",
                    sub = "Radial = 4−1−1 = 2; Angular = 1", calc = listOf("Total = 3 nodes"),
                    ans = "2 radial, 1 angular", unit = "nodes", mistake = "Mixing up s(0), p(1), d(2), f(3) values of l."
                ),
                mistake = "Counting 0 radial nodes for 2p (correct: 2−1−1 = 0, angular = 1).",
                tip = "For electrons accelerated through V volts: λ ≈ 12.27 / √V Å.",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_02_q1", chapterId = "chem_02", diff = DifficultyLevel.JEE_MAIN,
                prompt = "An electron in a H-atom jumps from n = 4 to n = 1. What is the maximum number of distinct emission lines possible for a large sample?",
                options = listOf("3", "4", "6", "10"),
                correctIdx = 2, hint = "Use n(n−1)/2.",
                formulaUsed = "n(n−1)/2", conceptTested = "Hydrogen emission lines",
                steps = listOf("4 × 3 / 2 = 6 lines (3 Lyman, 2 Balmer, 1 Paschen).")
            ),
        ),
        keyShortcuts = listOf("λ(nm) = 1240 / E(eV)", "For accelerated e⁻: λ(Å) = 12.27 / √V", "K : U : E in Bohr orbit = 1 : −2 : −1"),
        commonMistakes = listOf("Applying Bohr model to multi-electron atoms", "Mixing radial (n−l−1) with total (n−1) nodes"),
        frequentlyTested = listOf("Hydrogen spectral series", "Quantum numbers validity", "de Broglie wavelength")
    ),

    // 3. Periodic Table
    Chapter(
        id = "chem_03", subjectId = SubjectId.CHEMISTRY, number = 3, title = "Periodic Table",
        subtopics = listOf("Effective Nuclear Charge", "Atomic & Ionic Radii", "Ionization Enthalpy", "Electron Gain Enthalpy", "Electronegativity & Exceptions"),
        simulation = null,
        intro = intro(
            overview = "The Periodic Table compresses all of inorganic chemistry into predictable trends across periods and down groups—plus a handful of famous exceptions.",
            whatItStudies = "Slater's screening rule, atomic/ionic size, ionization energy, electron affinity, electronegativity, and oxide acidity.",
            whyImportant = "High-yield factual & conceptual foundation for s-, p-, d-, and f-block chapters.",
            applications = listOf("Predicting bond polarity", "Comparing acidic/basic oxides", "Selecting semiconductors & catalysts"),
            prerequisites = listOf("Atomic Structure"),
            connections = listOf("Chemical Bonding", "S-Block", "P-Block")
        ),
        concepts = listOf(
            concept(
                id = "chem_03_c1", name = "Half-Filled & Full-Filled Stability",
                simple = "Symmetric electron shells (like p³, p⁶, d⁵, d¹⁰) hold tightly to their electrons.",
                scientific = "Extra exchange energy and symmetric shielding raise ionization energy of Be>B and N>O.",
                explanation = "Nitrogen (2p³) has higher IE₁ than Oxygen (2p⁴) even though O lies further right!",
                significance = "One of the single most tested JEE/MHT-CET exceptions.",
                siUnit = "kJ/mol", dimension = "[ML²T⁻²N⁻¹]",
                example = "Period 2 IE₁ order: Li < B < Be < C < O < N < F < Ne.",
                application = "Predicting anomalous electron affinities (Cl > F!).",
                misconception = "Thinking ionization energy increases strictly smoothly left-to-right."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_03_l1", name = "Modern Periodic Law", scientist = "Henry Moseley",
                statement = "Physical and chemical properties of elements are periodic functions of their atomic number (Z).",
                simple = "Protons—not atomic mass—dictate chemistry.",
                expression = "√ν = a(Z − b)   (Moseley's law)",
                conditions = listOf("X-ray emission frequencies establish atomic number"),
                limitations = listOf("Inner transition elements require separate f-block layout"),
                applications = listOf("Correcting Mendeleev's inverted pairs like Ar/K and Co/Ni"),
                specialCase = "Isoelectronic ions shrink smoothly as Z increases: N³⁻ > O²⁻ > F⁻ > Na⁺ > Mg²⁺ > Al³⁺."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_03_f1", chapterId = "chem_03", subtopic = "Periodic Trends",
                name = "Effective Nuclear Charge & Electronegativity Scales",
                expr = "Z_eff = Z − σ,   χ_Mulliken = (IE + EA)/2 (eV),   χ_Pauling ≈ χ_Mulliken / 2.8",
                symbols = mapOf("σ" to "Shielding constant (Slater's rule)", "IE, EA" to "Ionization & Electron affinity in eV"),
                unit = "Dimensionless", dim = "[1]",
                conditions = "Pauling scale assigns F = 4.0 (most electronegative).",
                application = "Predicting % ionic character = 16|Δχ| + 3.5(Δχ)².",
                recognize = "Problem compares ionic size, IE₁, EA, or % ionic character.",
                derivation = listOf("Mulliken defined EN as arithmetic mean of attraction for electrons and hold on its own."),
                example = example(
                    q = "Arrange in increasing negative electron gain enthalpy: F, Cl, Br, I.",
                    given = "Halogens Group 17", req = "Order of |Δ_eg H|",
                    concept = "Compact 2p Repulsion Exception", formula = "I < Br < F < Cl",
                    reason = "Tiny 2p subshell of F repels the incoming electron, so Cl is more exothermic!",
                    sub = "I < Br < F < Cl", calc = listOf("Cl ≈ −349 kJ/mol, F ≈ −328 kJ/mol"),
                    ans = "I < Br < F < Cl", unit = "kJ/mol", mistake = "Placing F above Cl."
                ),
                mistake = "Forgetting Be>B, N>O (IE₁) and Cl>F, S>O (EA).",
                tip = "Remember: Noble gases have POSITIVE electron gain enthalpy; Be, Mg, N have very low/positive EA.",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_03_q1", chapterId = "chem_03", diff = DifficultyLevel.MHT_CET,
                prompt = "Which halogen possesses the highest negative electron gain enthalpy?",
                options = listOf("F", "Cl", "Br", "I"),
                correctIdx = 1, hint = "Small 2p size causes inter-electronic repulsion in F.",
                formulaUsed = "EA exception Cl > F", conceptTested = "Electron gain enthalpy trend",
                steps = listOf("Cl has larger 3p subshell so incoming electron suffers less repulsion than in F.")
            ),
        ),
        keyShortcuts = listOf("IE₁ Period 2: Li < B < Be < C < O < N < F < Ne", "EA order: Cl > F > Br > I", "Neutral oxides: CO, NO, N₂O"),
        commonMistakes = listOf("Ranking F > Cl in electron affinity", "Thinking IE₁(O) > IE₁(N)"),
        frequentlyTested = listOf("Isoelectronic radius", "IE₁ and EA exceptions", "Acidic/amphoteric oxides (Al₂O₃, ZnO, PbO, BeO)")
    ),

    // 4. Chemical Bonding
    Chapter(
        id = "chem_04", subjectId = SubjectId.CHEMISTRY, number = 4, title = "Chemical Bonding",
        subtopics = listOf("VSEPR & Hybridization", "Dipole Moment", "Fajan's Rules", "Molecular Orbital Theory (MOT)", "Hydrogen Bonding"),
        simulation = null,
        intro = intro(
            overview = "How atoms glue together defines molecular shape, polarity, boiling point, magnetism, and reactivity.",
            whatItStudies = "Hybridization, VSEPR geometries, Fajan's covalent character, MOT bond order, and H-bonding.",
            whyImportant = "Highest-yield inorganic chapter in JEE & MHT-CET (often 3–4 questions per paper!).",
            applications = listOf("Water's anomalous boiling point", "DNA double-helix H-bonding", "Paramagnetism of O₂"),
            prerequisites = listOf("Atomic Structure", "Periodic Table"),
            connections = listOf("General Organic Chemistry", "Isomerism", "Coordination Compounds")
        ),
        concepts = listOf(
            concept(
                id = "chem_04_c1", name = "Steric Number & Hybridization",
                simple = "Count attached atoms + lone pairs around the central atom to know its exact 3D shape.",
                scientific = "SN = ½(V + M − C + A) determines electron-pair geometry (sp, sp², sp³, sp³d, sp³d²).",
                explanation = "Lone pairs push harder than bond pairs: lp–lp > lp–bp > bp–bp, squeezing bond angles slightly!",
                significance = "Instant shape & polarity predictor.",
                siUnit = "Dimensionless", dimension = "[1]",
                example = "NH₃: SN=4 (3bp+1lp) → pyramidal (107°); H₂O: SN=4 (2bp+2lp) → bent (104.5°).",
                application = "Explaining why CO₂ is linear (non-polar) while SO₂ is bent (polar).",
                misconception = "Calling H₂O tetrahedral (its electron geometry is tetrahedral, its molecular SHAPE is bent!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_04_l1", name = "Fajan's Rules of Polarization", scientist = "Kazimierz Fajan",
                statement = "Small, highly charged cation + large, easily polarizable anion = higher covalent character.",
                simple = "Tiny dense cation pulls the big soft anion's electron cloud toward itself.",
                expression = "Polarizing power ∝ Charge / Radius",
                conditions = "Pseudo-inert gas cations (18 e⁻ shell like Ag⁺, Cu⁺) polarize even more strongly.",
                limitations = listOf("Qualitative trend predictor"),
                applications = listOf("LiCl covalent vs NaCl ionic; thermal stability of carbonates"),
                specialCase = "Covalent character order: LiCl > NaCl > KCl."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_04_f1", chapterId = "chem_04", subtopic = "MOT",
                name = "Bond Order & Dipole Moment",
                expr = "BO = ½(N_b − N_a),   % Ionic = (μ_obs / μ_calc) × 100%",
                symbols = mapOf("N_b" to "Bonding e⁻", "N_a" to "Antibonding e⁻", "μ" to "Dipole moment (1 D = 3.336×10⁻³⁰ C·m)"),
                unit = "Dimensionless, Debye", dim = "[1], [ITL]",
                conditions = "Remember s-p mixing reverses σ(2p_z) and π(2p) order for ≤ 14 total electrons (B₂, C₂, N₂)!",
                application = "Finding bond strength (∝ BO), bond length (∝ 1/BO), and paramagnetism (unpaired e⁻).",
                recognize = "Asks bond order/magnetism of O₂, O₂⁺, O₂⁻, N₂, CO, NO.",
                derivation = listOf("Shortcut around 14 e⁻: 14→3.0, 13/15→2.5, 12/16→2.0, 11/17→1.5, 10/18→1.0!"),
                example = example(
                    q = "Find bond order and magnetic nature of O₂⁺ (15 e⁻).",
                    given = "Total electrons = 16 − 1 = 15", req = "BO & magnetism",
                    concept = "MOT Shortcut", formula = "14 e⁻ → 3.0; subtract 0.5 per step",
                    reason = "15th electron enters π* antibonding orbital.",
                    sub = "BO = 2.5, 1 unpaired e⁻", calc = listOf("Paramagnetic"),
                    ans = "2.5 (Paramagnetic)", unit = "BO", mistake = "Thinking O₂ is diamagnetic (it has 2 unpaired e⁻!)."
                ),
                mistake = "Forgetting B₂ (10 e⁻) and O₂ (16 e⁻) are paramagnetic!",
                tip = "14-electron rule: 14→3, ±1→2.5, ±2→2, ±3→1.5, ±4→1!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_04_q1", chapterId = "chem_04", diff = DifficultyLevel.JEE_MAIN,
                prompt = "According to MOT, the correct increasing order of bond length is:",
                options = listOf("O₂²⁻ < O₂⁻ < O₂ < O₂⁺", "O₂⁺ < O₂ < O₂⁻ < O₂²⁻", "O₂ < O₂⁺ < O₂⁻ < O₂²⁻", "O₂⁺ < O₂²⁻ < O₂ < O₂⁻"),
                correctIdx = 1, hint = "Higher bond order = shorter bond length.",
                formulaUsed = "BO ∝ 1 / Bond Length", conceptTested = "MOT bond lengths",
                steps = listOf("BO: O₂⁺(2.5) > O₂(2.0) > O₂⁻(1.5) > O₂²⁻(1.0)", "Length order reverses: O₂⁺ < O₂ < O₂⁻ < O₂²⁻.")
            ),
        ),
        keyShortcuts = listOf("14 e⁻ → BO=3.0 (step ±0.5 per electron)", "SN = ½(V + M − C + A)", "B₂ and O₂ are paramagnetic"),
        commonMistakes = listOf("Forgetting s–p mixing flip between N₂ (14 e⁻) and O₂ (16 e⁻)"),
        frequentlyTested = listOf("VSEPR shapes with lone pairs", "MOT bond order & magnetism", "Dipole moment comparisons (NH₃ > NF₃)")
    ),

    // 5. Redox Reactions
    Chapter(
        id = "chem_05", subjectId = SubjectId.CHEMISTRY, number = 5, title = "Redox Reactions",
        subtopics = listOf("Oxidation Number Rules", "Balancing Redox Equations", "Disproportionation", "Equivalent Weight & n-Factor", "Redox Titrations"),
        simulation = null,
        intro = intro(
            overview = "From batteries to cellular respiration, redox reactions run by transferring electrons between oxidizing and reducing agents.",
            whatItStudies = "Oxidation states, half-reaction balancing, n-factor shortcuts, and equivalent-law titrations.",
            whyImportant = "Unlocks Class 12 Electrochemistry and makes titration numericals effortless.",
            applications = listOf("KMnO₄ / K₂Cr₂O₇ titrations", "Rusting & corrosion", "Lithium-ion batteries"),
            prerequisites = listOf("Mole Concept", "Chemical Bonding"),
            connections = listOf("Electrochemistry (Class 12)", "Ionic Equilibrium")
        ),
        concepts = listOf(
            concept(
                id = "chem_05_c1", name = "Disproportionation Reaction",
                simple = "One single element gets BOTH oxidized and reduced in the same reaction!",
                scientific = "A redox reaction where a species in an intermediate oxidation state converts simultaneously into higher and lower states.",
                explanation = "Requires the element to have at least three possible oxidation states.",
                significance = "Explains why F₂ never disproportionates (it has only 0 and −1!).",
                siUnit = "Dimensionless", dimension = "[1]",
                example = "2H₂O₂ → 2H₂O + O₂ (O goes from −1 to −2 and 0).",
                application = "Equivalent weight of disproportionation: 1/n_eff = 1/n_ox + 1/n_red.",
                misconception = "Calculating n-factor of KMnO₄ without checking the medium (acidic=5, neutral=3, basic=1)!"
            ),
        ),
        laws = listOf(
            law(
                id = "chem_05_l1", name = "Law of Chemical Equivalence", scientist = "Jeremias Benjamin Richter",
                statement = "In every redox reaction, gram equivalents of oxidizing agent equal gram equivalents of reducing agent.",
                simple = "Electrons lost always equal electrons gained.",
                expression = "N₁V₁ = N₂V₂   where  N = M × n-factor",
                conditions = listOf("Valid even WITHOUT balancing the entire equation!"),
                limitations = listOf("n-factor depends on the exact reaction pathway"),
                applications = listOf("KMnO₄, K₂Cr₂O₇, iodometric titrations"),
                specialCase = "KMnO₄ n-factor: Acidic (→Mn²⁺) = 5; Neutral/Weakly basic (→MnO₂) = 3; Strongly basic (→MnO₄²⁻) = 1."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_05_f1", chapterId = "chem_05", subtopic = "Equivalent Concept",
                name = "Normality, Equivalent Weight & Titration",
                expr = "E = M / n_f,   N = M × n_f,   N₁V₁ = N₂V₂",
                symbols = mapOf("n_f" to "Total e⁻ lost or gained per mole", "E" to "Equivalent weight"),
                unit = "g/eq, eq/L", dim = "[MN⁻¹], [NL⁻³]",
                conditions = "Check medium carefully for KMnO₄ (5/3/1) and K₂Cr₂O₇ (always 6 in acidic!).",
                application = "Fastest solution method for redox titrations.",
                recognize = "Problem gives volume & molarity of KMnO₄ reacting with oxalate or Fe²⁺.",
                derivation = listOf("Equivalents = moles × n_f; matching e⁻ transferred equates equivalents directly."),
                example = example(
                    q = "Find moles of KMnO₄ needed to oxidize 5 moles of FeC₂O₄ in acidic medium.",
                    given = "n_f(KMnO₄)=5, n_f(FeC₂O₄) = 1(Fe²⁺→³⁺) + 2(C₂O₄²⁻→2CO₂) = 3", req = "n(KMnO₄)",
                    concept = "Law of Equivalence", formula = "n₁ × n_f1 = n₂ × n_f2",
                    reason = "Both Fe and C get oxidized in FeC₂O₄!",
                    sub = "n₁ × 5 = 5 × 3", calc = listOf("n₁ = 3 moles"),
                    ans = "3", unit = "mol", mistake = "Using n_f = 2 for FeC₂O₄ (forgetting Fe²⁺ also oxidizes!)."
                ),
                mistake = "Forgetting peroxide bonds in CrO₅ (−1 peroxy oxygens ⇒ Cr is +6, NOT +10!).",
                tip = "Check max oxidation state: if calculated OS > group max, there is a peroxide (−O−O−) linkage!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_05_q1", chapterId = "chem_05", diff = DifficultyLevel.MHT_CET,
                prompt = "The oxidation state of chromium in CrO₅ (butterfly peroxide) is:",
                options = listOf("+10", "+8", "+6", "+4"),
                correctIdx = 2, hint = "Two peroxy (−O−O−) bonds give 4 oxygens at −1 and 1 oxygen at −2.",
                formulaUsed = "Structure check for OS", conceptTested = "Peroxy linkage exception",
                steps = listOf("x + 4(−1) + 1(−2) = 0 ⇒ x = +6.")
            ),
        ),
        keyShortcuts = listOf("KMnO₄ n-factor: 5 (acid), 3 (neutral), 1 (strong base)", "K₂Cr₂O₇ n-factor (acid) = 6", "FeC₂O₄ n-factor = 3"),
        commonMistakes = listOf("Blindly giving Cr=+10 in CrO₅ or S=+7 in H₂S₂O₈"),
        frequentlyTested = listOf("Equivalence titrations", "Unusual oxidation states (peroxides)", "Disproportionation n-factor")
    ),

    // 6. Chemical Equilibrium
    Chapter(
        id = "chem_06", subjectId = SubjectId.CHEMISTRY, number = 6, title = "Chemical Equilibrium",
        subtopics = listOf("Law of Mass Action", "Kp & Kc Relation", "Reaction Quotient Q", "Degree of Dissociation α", "Le Chatelier's Principle"),
        simulation = SimulationType.EQUILIBRIUM,
        intro = intro(
            overview = "Most chemical reactions stop short of 100% completion—reaching dynamic balance where forward and reverse speeds match.",
            whatItStudies = "Equilibrium constants K_c & K_p, reaction direction via Q, vapour density & α, and Le Chatelier shifts.",
            whyImportant = "High-yield numericals and conceptual questions across every exam.",
            applications = listOf("Haber ammonia synthesis", "Contact process for H₂SO₄", "Hemoglobin O₂ binding"),
            prerequisites = listOf("Mole Concept"),
            connections = listOf("Ionic Equilibrium", "Thermodynamics (ΔG° = −RT ln K)")
        ),
        concepts = listOf(
            concept(
                id = "chem_06_c1", name = "Dynamic Equilibrium & Catalyst Effect",
                simple = "Forward and reverse reactions keep running, just at the exact same speed so totals stay constant.",
                scientific = "r_f = r_r; macroscopic concentrations stay fixed. A catalyst speeds BOTH rates equally and does NOT shift K!",
                explanation = "Pure solids and pure liquids have constant activity = 1 and are omitted from K expressions.",
                significance = "Prevents wrong equilibrium shifts on MCQ tests.",
                siUnit = "Depends on Δn_g", dimension = "Variable",
                example = "In CaCO₃(s) ⇌ CaO(s) + CO₂(g), K_p = P(CO₂) only!",
                application = "Predicting yield changes under pressure/temp.",
                misconception = "Thinking a catalyst increases product yield at equilibrium (it only helps reach equilibrium FASTER!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_06_l1", name = "Le Chatelier's Principle", scientist = "Henry Louis Le Chatelier",
                statement = "When a system in equilibrium is disturbed by changing concentration, pressure, or temperature, it shifts to oppose the change.",
                simple = "Equilibrium pushes back against whatever stress you apply.",
                expression = "Q < K → Forward,   Q > K → Backward",
                conditions = listOf("ONLY temperature changes the numerical value of K!"),
                limitations = listOf("Adding inert gas at CONSTANT volume causes zero shift"),
                applications = listOf("Optimizing industrial ammonia yield (high P, low T)"),
                specialCase = "Higher pressure shifts toward FEWER moles of gas."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_06_f1", chapterId = "chem_06", subtopic = "Equilibrium Constants",
                name = "Kp – Kc Relation & Vapour Density Shortcut",
                expr = "K_p = K_c (RT)^(Δn_g),   α = (D − d) / [(n − 1)d]",
                symbols = mapOf("Δn_g" to "n_gas(products) − n_gas(reactants)", "D, d" to "Theoretical & observed vapour density"),
                unit = "atm^(Δn_g), (mol/L)^(Δn_g)", dim = "Variable",
                conditions = "Use R = 0.0821 L·atm/(mol·K) when P is in atm; T strictly in Kelvin.",
                application = "Converting between K_p and K_c; finding dissociation α from molar mass.",
                recognize = "Problem gives gaseous reaction stoichiometry or abnormal molar mass.",
                derivation = listOf("Substitute P = (n/V)RT = [C]RT into K_p expression."),
                example = example(
                    q = "For N₂(g) + 3H₂(g) ⇌ 2NH₃(g), find Δn_g and relation between K_p and K_c.",
                    given = "Gas moles: products = 2, reactants = 4", req = "K_p vs K_c",
                    concept = "Kp-Kc Relation", formula = "K_p = K_c (RT)^(Δn_g)",
                    reason = "Δn_g = 2 − 4 = −2.",
                    sub = "K_p = K_c / (RT)²", calc = listOf("Since RT > 1 at normal T, K_p < K_c"),
                    ans = "K_p = K_c(RT)⁻²", unit = "atm⁻²", mistake = "Computing reactants − products instead of products − reactants."
                ),
                mistake = "Including solid or liquid moles when computing Δn_g.",
                tip = "Van 't Hoff equation: log(K₂/K₁) = (ΔH° / 2.303R)(1/T₁ − 1/T₂).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_06_q1", chapterId = "chem_06", diff = DifficultyLevel.MHT_CET,
                prompt = "For an exothermic equilibrium reaction, increasing the temperature causes:",
                options = listOf("K to increase", "K to decrease", "K unchanged", "Shift forward"),
                correctIdx = 1, hint = "Heat acts like a product; adding heat pushes backward.",
                formulaUsed = "Le Chatelier & Van't Hoff", conceptTested = "Temperature effect on K",
                steps = listOf("Adding heat drives an exothermic reaction backward, lowering K.")
            ),
        ),
        keyShortcuts = listOf("Only temperature alters K", "Inert gas at const V → no shift; at const P → shifts toward more gas moles"),
        commonMistakes = listOf("Including solids in K_p/K_c", "Thinking catalysts shift equilibrium"),
        frequentlyTested = listOf("K_p = K_c(RT)^Δn_g", "Le Chatelier shifts", "Vapour density & α")
    ),
)
