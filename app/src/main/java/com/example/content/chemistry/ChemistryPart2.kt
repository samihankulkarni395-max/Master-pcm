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

val chemistryPart2: List<Chapter> = listOf(
    // 7. Ionic Equilibrium
    Chapter(
        id = "chem_07", subjectId = SubjectId.CHEMISTRY, number = 7, title = "Ionic Equilibrium",
        subtopics = listOf("Ostwald Dilution Law", "pH Calculations", "Buffer Solutions & Henderson Eq.", "Salt Hydrolysis", "Solubility Product Ksp"),
        simulation = SimulationType.EQUILIBRIUM,
        intro = intro(
            overview = "Aqueous acids, bases, buffers, and sparingly soluble salts run our blood pH, oceans, and chemical analysis labs.",
            whatItStudies = "pH of strong/weak acids, buffer action, salt hydrolysis, and precipitation conditions via K_sp.",
            whyImportant = "Notoriously tricky JEE Advanced favorite—master these 4 master formulas to ace every problem!",
            applications = listOf("Blood bicarbonate buffer (pH 7.4)", "Kidney stone precipitation", "Water hardness analysis"),
            prerequisites = listOf("Chemical Equilibrium", "Logarithms"),
            connections = listOf("Electrochemistry (Class 12)", "Redox Titrations")
        ),
        concepts = listOf(
            concept(
                id = "chem_07_c1", name = "Buffer Solution & Common Ion Effect",
                simple = "A solution that stubbornly resists pH swings when small acid or base is added.",
                scientific = "Weak acid + its conjugate base salt (or weak base + conjugate acid salt); max buffer capacity when pH = pK_a.",
                explanation = "Common ion pushes weak acid dissociation backward, stabilizing [H⁺].",
                significance = "Crucial for biological systems and analytical titrations.",
                siUnit = "pH units", dimension = "[1]",
                example = "CH₃COOH + CH₃COONa acts as an acidic buffer around pH 4.76.",
                application = "Human blood maintains pH 7.35–7.45 via H₂CO₃/HCO₃⁻.",
                misconception = "Thinking adding water to a buffer changes its pH (the [Salt]/[Acid] ratio stays constant!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_07_l1", name = "Ostwald's Dilution Law", scientist = "Wilhelm Ostwald",
                statement = "For a weak electrolyte, degree of dissociation α increases upon dilution: α = √(K_a / C).",
                simple = "Diluting a weak acid helps more of its molecules split into ions.",
                expression = "K_a = Cα² / (1 − α) ≈ Cα²  (if α < 0.05)",
                conditions = listOf("Strictly for WEAK electrolytes only (never strong acids!)"),
                limitations = listOf("Fails when α is large unless exact quadratic is solved"),
                applications = listOf("Calculating [H⁺] = √(K_a · C) for acetic acid"),
                specialCase = "For 10⁻⁸ M HCl, ALWAYS include water's 10⁻⁷ M H⁺ (pH ≈ 6.98, NOT 8!)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_07_f1", chapterId = "chem_07", subtopic = "pH & Buffers",
                name = "Henderson–Hasselbalch & Weak Acid pH",
                expr = "pH_weak = ½(pK_a − log C),   pH_buffer = pK_a + log([Salt]/[Acid])",
                symbols = mapOf("pK_a" to "−log₁₀(K_a)", "C" to "Initial molar concentration"),
                unit = "pH", dim = "[1]",
                conditions = "Buffer effective range is pK_a ± 1; max capacity when [Salt] = [Acid].",
                application = "Calculating exact pH of buffers and titration equivalence curves.",
                recognize = "Keywords: 'weak acid + sodium salt', 'half-equivalence point', 'buffer'.",
                derivation = listOf("Take −log₁₀ of K_a = [H⁺][A⁻]/[HA] to isolate pH."),
                example = example(
                    q = "Find pH of a buffer with 0.1 M CH₃COOH (pK_a = 4.76) and 0.1 M CH₃COONa.",
                    given = "[Salt] = [Acid] = 0.1 M, pK_a = 4.76", req = "pH",
                    concept = "Henderson Equation", formula = "pH = pK_a + log([Salt]/[Acid])",
                    reason = "Weak acid plus its conjugate base salt.",
                    sub = "4.76 + log(1)", calc = listOf("4.76 + 0 = 4.76"),
                    ans = "4.76", unit = "pH", mistake = "Inverting log([Acid]/[Salt])."
                ),
                mistake = "Reporting pH = 8 for 10⁻⁸ M HCl (acid cannot be basic!).",
                tip = "At 25°C, K_w = 10⁻¹⁴ ⇒ pH + pOH = 14. At 90°C, K_w ≈ 10⁻¹² ⇒ neutral pH = 6!",
                diff = DifficultyLevel.JEE_MAIN
            ),
            formula(
                id = "chem_07_f2", chapterId = "chem_07", subtopic = "Solubility",
                name = "Solubility Product (K_sp) Master Formula",
                expr = "AₓBᵧ(s) ⇌ xAʸ⁺ + yBˣ⁻   ⇒   K_sp = xˣ · yʸ · S^(x+y)",
                symbols = mapOf("S" to "Molar solubility (mol/L)", "Q_sp" to "Ionic product"),
                unit = "(mol/L)^(x+y)", dim = "Variable",
                conditions = "Precipitation occurs ONLY when Q_sp > K_sp.",
                application = "Comparing salt solubilities and selective precipitation.",
                recognize = "Keywords: 'sparingly soluble', 'K_sp', 'precipitate begins'.",
                derivation = listOf("[A] = xS, [B] = yS ⇒ K_sp = (xS)ˣ(yS)ʸ."),
                example = example(
                    q = "Write K_sp in terms of solubility S for Ag₂CrO₄ (x=2, y=1).",
                    given = "x=2, y=1", req = "K_sp(S)",
                    concept = "Solubility Product", formula = "xˣ·yʸ·S^(x+y)",
                    reason = "1 mole gives 2 Ag⁺ and 1 CrO₄²⁻.",
                    sub = "2² × 1¹ × S³", calc = listOf("K_sp = 4S³"),
                    ans = "4S³", unit = "mol³/L³", mistake = "Writing K_sp = 2S³."
                ),
                mistake = "Comparing K_sp values directly for salts of different types (1:1 vs 1:2)—always compare S!",
                tip = "Standard patterns: AB→S², AB₂→4S³, AB₃→27S⁴, A₂B₃→108S⁵.",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_07_q1", chapterId = "chem_07", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The pH of a 10⁻⁸ M aqueous HCl solution at 25°C is approximately:",
                options = listOf("8.0", "7.0", "6.98", "6.0"),
                correctIdx = 2, hint = "Include 10⁻⁷ M H⁺ from water self-ionization.",
                formulaUsed = "[H⁺] = 10⁻⁸ + ~0.95×10⁻⁷", conceptTested = "Ultra-dilute strong acid",
                steps = listOf("Total [H⁺] ≈ 1.05×10⁻⁷ M ⇒ pH ≈ −log(1.05×10⁻⁷) ≈ 6.98 (just under 7).")
            ),
        ),
        keyShortcuts = listOf("K_sp patterns: S², 4S³, 27S⁴, 108S⁵", "Buffer max capacity at pH = pK_a", "Neutral pH = ½pK_w"),
        commonMistakes = listOf("Giving pH > 7 for dilute acid", "Comparing K_sp instead of S for unequal stoichiometries"),
        frequentlyTested = listOf("Buffer pH", "Salt hydrolysis (pH = 7 + ½pK_a − ½pK_b)", "Common ion effect on solubility")
    ),

    // 8. Thermodynamics (Chemistry)
    Chapter(
        id = "chem_08", subjectId = SubjectId.CHEMISTRY, number = 8, title = "Thermodynamics",
        subtopics = listOf("Enthalpy & Internal Energy", "Hess's Law", "Bond Enthalpies", "Entropy & Second Law", "Gibbs Free Energy"),
        simulation = SimulationType.THERMODYNAMICS_PV,
        intro = intro(
            overview = "Will a chemical reaction happen on its own, and how much heat does it release? Chemical thermodynamics answers both with ΔH, ΔS, and ΔG.",
            whatItStudies = "Chemistry First Law (ΔU = q + w), enthalpy, Hess's law, entropy, spontaneity, and Gibbs energy.",
            whyImportant = "Connects energetics directly to Chemical Equilibrium via ΔG° = −RT ln K.",
            applications = listOf("Fuel calorimetry", "Blast furnace metallurgy", "ATP biochemical energy"),
            prerequisites = listOf("Mole Concept", "Chemical Equilibrium"),
            connections = listOf("Physics: Thermodynamics", "Electrochemistry (ΔG° = −nFE°)")
        ),
        concepts = listOf(
            concept(
                id = "chem_08_c1", name = "Gibbs Free Energy & Spontaneity",
                simple = "The ultimate boss equation deciding whether a reaction happens spontaneously.",
                scientific = "ΔG = ΔH − TΔS; negative ΔG means spontaneous at constant T and P.",
                explanation = "Exothermic (ΔH < 0) + Disorder increasing (ΔS > 0) = ALWAYS spontaneous at all T!",
                significance = "Links heat, disorder, and equilibrium constant.",
                siUnit = "kJ/mol", dimension = "[ML²T⁻²N⁻¹]",
                example = "At equilibrium, ΔG = 0 so T_eq = ΔH / ΔS.",
                application = "Predicting melting/boiling points and Ellingham diagrams.",
                misconception = "Assuming every exothermic reaction is spontaneous (need ΔG < 0, not just ΔH < 0!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_08_l1", name = "Hess's Law of Constant Heat Summation", scientist = "Germain Hess",
                statement = "Total enthalpy change of a reaction is the same whether it occurs in one step or multiple steps.",
                simple = "Enthalpy is a state function—take any detour you want!",
                expression = "ΔH_rxn = ∑ΔH_f(products) − ∑ΔH_f(reactants)",
                conditions = listOf("Constant pressure, same initial & final states"),
                limitations = listOf("Keep all phases (s, l, g) matched strictly"),
                applications = listOf("Born–Haber cycle, indirect heats of formation"),
                specialCase = "Bond enthalpy form: ΔH = ∑BE(reactants) − ∑BE(products) — REVERSED order!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_08_f1", chapterId = "chem_08", subtopic = "Enthalpy & Gibbs",
                name = "ΔH–ΔU, Gibbs Free Energy & Equilibrium",
                expr = "ΔH = ΔU + Δn_g RT,   ΔG = ΔH − TΔS,   ΔG° = −RT ln K",
                symbols = mapOf("Δn_g" to "Gas mole change", "K" to "Equilibrium constant"),
                unit = "J/mol or kJ/mol", dim = "[ML²T⁻²N⁻¹]",
                conditions = "MATCH UNITS! ΔH is usually kJ, while ΔS is usually J/K (divide ΔS by 1000!).",
                application = "Calculating heats of combustion and spontaneity crossover temperatures.",
                recognize = "Problem gives ΔH, ΔS, and asks if reaction is spontaneous at T.",
                derivation = listOf("Combine First & Second Law at constant T, P: G = H − TS ⇒ ΔG = ΔH − TΔS."),
                example = example(
                    q = "If ΔH = +30 kJ/mol and ΔS = +100 J/(mol·K), find temperature above which reaction is spontaneous.",
                    given = "ΔH = 30,000 J/mol, ΔS = 100 J/mol·K", req = "T",
                    concept = "Spontaneity Crossover", formula = "ΔG = 0 ⇒ T = ΔH / ΔS",
                    reason = "Endothermic + positive ΔS becomes spontaneous at HIGH T.",
                    sub = "30,000 / 100", calc = listOf("T > 300 K"),
                    ans = "300", unit = "K", mistake = "Dividing 30 by 100 and getting 0.3 K!"
                ),
                mistake = "Mixing kJ (for ΔH) with J (for ΔS) — classic #1 Chemistry trap!",
                tip = "Note sign convention in Chemistry: ΔU = q + w, where w = −P_ext ΔV.",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_08_q1", chapterId = "chem_08", diff = DifficultyLevel.MHT_CET,
                prompt = "For a reaction with ΔH < 0 and ΔS > 0, the reaction is spontaneous:",
                options = listOf("Only at low T", "Only at high T", "At all temperatures", "Never"),
                correctIdx = 2, hint = "Check sign of ΔG = ΔH − TΔS.",
                formulaUsed = "ΔG = ΔH − TΔS", conceptTested = "Spontaneity criteria",
                steps = listOf("Both ΔH and −TΔS are negative, so ΔG < 0 at EVERY temperature.")
            ),
        ),
        keyShortcuts = listOf("Bond enthalpy: Reactants − Products; Formation enthalpy: Products − Reactants", "Convert ΔS to kJ/K before plugging into ΔG = ΔH − TΔS"),
        commonMistakes = listOf("Unit mismatch between kJ and J", "Mixing bond enthalpy and formation enthalpy subtraction order"),
        frequentlyTested = listOf("ΔH = ΔU + Δn_g RT", "Born-Haber cycle", "Spontaneity T crossover")
    ),

    // 9. States of Matter — Gaseous State
    Chapter(
        id = "chem_09", subjectId = SubjectId.CHEMISTRY, number = 9, title = "States of Matter — Gaseous State",
        subtopics = listOf("Gas Laws", "Ideal Gas Equation", "Dalton's Partial Pressures", "Graham's Diffusion", "Real Gases & van der Waals"),
        simulation = SimulationType.THERMODYNAMICS_PV,
        intro = intro(
            overview = "Ideal gases obey clean laws at high temperature and low pressure—while real gases deviate due to molecular size and attraction.",
            whatItStudies = "Boyle/Charles/Avogadro laws, Dalton's partial pressure, Graham's effusion, compressibility Z, and van der Waals equation.",
            whyImportant = "Connects straight to Physics KTG and Thermodynamics.",
            applications = listOf("Scuba tank mixtures", "Uranium isotope diffusion", "Liquefying industrial gases"),
            prerequisites = listOf("Mole Concept"),
            connections = listOf("Physics: KTG & Thermodynamics")
        ),
        concepts = listOf(
            concept(
                id = "chem_09_c1", name = "Compressibility Factor (Z)",
                simple = "A score showing how far a real gas drifts from ideal behavior (Z = 1 is ideal).",
                scientific = "Z = PV / (nRT) = V_real / V_ideal.",
                explanation = "Z < 1 means attractive forces dominate (more compressible, easy to liquefy). Z > 1 means repulsive volume exclusion dominates.",
                significance = "H₂ and He always show Z > 1 at room temp!",
                siUnit = "Dimensionless", dimension = "[1]",
                example = "At Boyle temperature T_B = a/(Rb), real gas acts ideal over moderate pressures.",
                application = "Natural gas pipeline engineering.",
                misconception = "Thinking real gas always has Z < 1."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_09_l1", name = "Graham's Law of Diffusion / Effusion", scientist = "Thomas Graham",
                statement = "Rate of diffusion or effusion of a gas is inversely proportional to the square root of its molar mass.",
                simple = "Lighter gases zip out of tiny pinholes much faster.",
                expression = "r₁ / r₂ = √(M₂ / M₁) = √(d₂ / d₁)",
                conditions = "Same temperature and pressure.",
                limitations = listOf("For unequal pressures, include P: r₁/r₂ = (P₁/P₂)√(M₂/M₁)"),
                applications = listOf("Gas leak speed comparison, NH₃ + HCl white ring tube problem"),
                specialCase = "H₂ diffuses 4 times faster than O₂ (√(32/2) = 4)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_09_f1", chapterId = "chem_09", subtopic = "Real Gases",
                name = "van der Waals Equation & Critical Constants",
                expr = "(P + an²/V²)(V − nb) = nRT,   T_c = 8a/(27Rb),   Z_c = 3/8",
                symbols = mapOf("a" to "Intermolecular attraction (L²·atm/mol²)", "b" to "Excluded volume (~4 × mol vol)"),
                unit = "atm, L, K", dim = "Various",
                conditions = "Higher 'a' ⇒ easier to liquefy (higher critical temp T_c)!",
                application = "Predicting real-gas behavior and liquefaction order.",
                recognize = "Keywords: 'real gas', 'van der Waals constant a, b', 'critical temperature'.",
                derivation = listOf("Subtract excluded volume nb and add internal pressure correction an²/V² to ideal PV = nRT."),
                example = example(
                    q = "Gas A diffuses 2× faster than O₂ (M = 32). Find molar mass of gas A.",
                    given = "r_A / r_O₂ = 2, M_O₂ = 32", req = "M_A",
                    concept = "Graham's Law", formula = "r₁/r₂ = √(M₂/M₁)",
                    reason = "Square both sides.",
                    sub = "4 = 32 / M_A", calc = listOf("M_A = 8 g/mol"),
                    ans = "8", unit = "g/mol", mistake = "Inverting M₁ and M₂."
                ),
                mistake = "Forgetting b = 4 × (actual volume of 1 mol of spherical molecules).",
                tip = "At low P: Z ≈ 1 − a/(RTV). At high P: Z ≈ 1 + Pb/(RT).",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_09_q1", chapterId = "chem_09", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The ratio of rates of diffusion of He (M = 4) to CH₄ (M = 16) under identical T and P is:",
                options = listOf("1 : 4", "1 : 2", "2 : 1", "4 : 1"),
                correctIdx = 2, hint = "√(16/4).",
                formulaUsed = "r₁/r₂ = √(M₂/M₁)", conceptTested = "Graham's Law",
                steps = listOf("r_He / r_CH4 = √(16/4) = √4 = 2 : 1.")
            ),
        ),
        keyShortcuts = listOf("Ideal gas density: d = PM/(RT)", "Critical Z_c = 3/8 = 0.375", "T_B = a/(Rb)"),
        commonMistakes = listOf("Using R = 8.314 when pressure is in atm (use 0.0821!)"),
        frequentlyTested = listOf("Z vs P graphs", "Graham's NH₃/HCl tube", "Real gas constants a, b comparisons")
    ),

    // 10. IUPAC Nomenclature
    Chapter(
        id = "chem_10", subjectId = SubjectId.CHEMISTRY, number = 10, title = "IUPAC Nomenclature",
        subtopics = listOf("Principal Chain Selection", "Numbering Priority Rules", "Functional Group Priority", "Cyclic & Bicyclic Names", "Substituents"),
        simulation = null,
        intro = intro(
            overview = "Every organic molecule needs one unambiguous global name—IUPAC nomenclature gives you a deterministic recipe.",
            whatItStudies = "Parent chain selection, lowest locant set, functional group priority table, prefixes/suffixes, and alphabetical ordering.",
            whyImportant = "Guaranteed easy mark in MHT-CET and foundation for every Organic Chemistry question.",
            applications = listOf("Reading drug labels & chemical safety sheets", "Interpreting JEE question structures accurately"),
            prerequisites = listOf("Chemical Bonding (carbon valency 4)"),
            connections = listOf("Isomerism", "General Organic Chemistry", "Hydrocarbons")
        ),
        concepts = listOf(
            concept(
                id = "chem_10_c1", name = "Functional Group Priority Order",
                simple = "When multiple groups compete, the highest-priority boss gets the suffix at the end of the name.",
                scientific = "−COOH > −SO₃H > Ester > Acid halide > Amide > −CN > −CHO > >C=O > −OH > −NH₂ > C=C > C≡C > Halo/Nitro/Alkyl.",
                explanation = "All lower-priority groups become prefixes (e.g., hydroxy-, oxo-, amino-).",
                significance = "Prevents wrong numbering in polyfunctional molecules.",
                siUnit = "—", dimension = "—",
                example = "CH₃−CO−CH₂−COOH is 3-oxobutanoic acid (−COOH beats ketone!).",
                application = "Naming complex drugs and biomolecules.",
                misconception = "Alphabetizing prefixes like di-, tri-, sec-, tert- (only alphabetize the root name, e.g., methyl vs ethyl; ignore di-/tri- except iso/neo!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_10_l1", name = "Lowest Locant Set Rule", scientist = "IUPAC",
                statement = "Number the parent chain from the end giving the principal functional group—then multiple bonds, then substituents—the lowest possible number at the FIRST point of difference.",
                simple = "Compare locant lists left-to-right; pick the first smaller number (never sum them!).",
                expression = "Prefix(es) + Word Root + Primary Suffix + Secondary Suffix",
                conditions = "Carbons of −COOH, −CHO, −CN, −CONH₂ must be numbered 1 when principal.",
                limitations = listOf("When directly on a ring, use suffix -carboxylic acid / -carbaldehyde"),
                applications = listOf("Naming every organic structure accurately"),
                specialCase = "If double and triple bonds tie from both ends, double bond (−ene) gets the lower locant!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_10_f1", chapterId = "chem_10", subtopic = "Formula Check",
                name = "Degree of Unsaturation (DU / IHD)",
                expr = "DU = C + 1 − (H + X − N) / 2",
                symbols = mapOf("C, H, N, X" to "Atom counts (ignore O & S!)"),
                unit = "Dimensionless", dim = "[1]",
                conditions = "Each ring = +1 DU, each π-bond = +1 DU, benzene ring = 4 DU!",
                application = "Instant sanity check for naming, isomer counting, and structure puzzles.",
                recognize = "Problem gives molecular formula like C₆H₁₀O and asks possible rings/double bonds.",
                derivation = listOf("Compare hydrogen count against saturated alkane CₙH₂ₙ₊₂; every 2 missing H = 1 DU."),
                example = example(
                    q = "Find Degree of Unsaturation of benzene C₆H₆ and pyridine C₅H₅N.",
                    given = "C₆H₆; C₅H₅N", req = "DU",
                    concept = "IHD Formula", formula = "C + 1 − (H + X − N)/2",
                    reason = "Identifies rings + π bonds instantly.",
                    sub = "Benzene: 7 − 3 = 4; Pyridine: 6 − (5−1)/2 = 4", calc = listOf("Both have 1 ring + 3 π bonds = 4 DU"),
                    ans = "4", unit = "DU", mistake = "Forgetting to subtract N."
                ),
                mistake = "Including oxygen atoms in DU formula (divalent O does not change H count!).",
                tip = "Every DU ≥ 4 strongly hints at a benzene ring!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_10_q1", chapterId = "chem_10", diff = DifficultyLevel.MHT_CET,
                prompt = "The IUPAC name of CH₃−CH=CH−C≡CH is:",
                options = listOf("Pent-2-en-4-yne", "Pent-3-en-1-yne", "Pent-1-yn-3-ene", "Pent-4-yn-2-ene"),
                correctIdx = 1, hint = "Numbering from right gives locant 1 (vs 2 from left).",
                formulaUsed = "Lowest locant rule", conceptTested = "Alkene vs alkyne numbering",
                steps = listOf("From right: 1-yne, 3-ene ⇒ locant set (1,3) beats (2,4). Name: Pent-3-en-1-yne.")
            ),
        ),
        keyShortcuts = listOf("Always drop terminal 'e' in '-ane/-ene/-yne' before a vowel suffix (-ol, -al, -one, -oic acid)", "Double bond wins tie over triple bond"),
        commonMistakes = listOf("Summing locants instead of comparing first point of difference", "Giving triple bond priority over double bond when locants tie"),
        frequentlyTested = listOf("Polyfunctional naming", "DU calculation", "Ene–yne tie-breaking")
    ),

    // 11. General Organic Chemistry
    Chapter(
        id = "chem_11", subjectId = SubjectId.CHEMISTRY, number = 11, title = "General Organic Chemistry",
        subtopics = listOf("Inductive Effect (−I/+I)", "Resonance & Mesomeric Effect", "Hyperconjugation", "Aromaticity (Hückel's Rule)", "Acidity & Basicity", "Carbocation Stability"),
        simulation = null,
        intro = intro(
            overview = "GOC is the physics engine of Organic Chemistry—understand where electrons move, and you will predict EVERY reaction without rote memorization.",
            whatItStudies = "Electronic effects (I, R/M, H), aromaticity, reactive intermediates, acidic/basic strength comparisons.",
            whyImportant = "Highest ROI chapter in all of Organic Chemistry!",
            applications = listOf("Predicting major products & rearrangements", "Ranking drug pK_a values"),
            prerequisites = listOf("Chemical Bonding", "IUPAC Nomenclature"),
            connections = listOf("Isomerism", "Hydrocarbons", "All Class 12 Organic Chemistry")
        ),
        concepts = listOf(
            concept(
                id = "chem_11_c1", name = "Electronic Effect Strength Hierarchy",
                simple = "Usually: Resonance (strongest) > Hyperconjugation > Inductive (weakest & fades with distance).",
                scientific = "Delocalization of π electrons dominates σ-bond polarization; exception: halogens (−I > +M).",
                explanation = "For carbocations, radicals, and alkenes: more α-hydrogens = more hyperconjugation = higher stability!",
                significance = "Solves 90% of acid/base/stability comparisons instantly.",
                siUnit = "—", dimension = "—",
                example = "Carbocation stability: 3° (9 α-H) > 2° (6 α-H) > 1° (3 α-H) > CH₃⁺.",
                application = "Predicting carbocation hydride/methyl shifts.",
                misconception = "Thinking halogens activate benzene (+M > −I)—halogens are ring-DEACTIVATING (−I > +M) yet ortho/para directing!"
            ),
        ),
        laws = listOf(
            law(
                id = "chem_11_l1", name = "Hückel's Rule of Aromaticity", scientist = "Erich Hückel",
                statement = "A cyclic, planar, fully conjugated molecule with (4n + 2) π electrons is aromatic and extraordinarily stable.",
                simple = "Ring + Flat + Unbroken loop + 2, 6, 10, 14 π electrons = Aromatic!",
                expression = "π electrons = 4n + 2  (aromatic)   vs   4n  (anti-aromatic, unstable!)",
                conditions = listOf("Cyclic, planar (sp² or lone-pair conjugated), completely conjugated"),
                limitations = listOf("Large non-planar rings like cyclooctatetraene become non-aromatic"),
                applications = listOf("Benzene (6π), cyclopentadienyl anion (6π), tropylium cation (6π)"),
                specialCase = "Stability order: Aromatic > Non-aromatic > Anti-aromatic."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_11_f1", chapterId = "chem_11", subtopic = "Acidity & Basicity",
                name = "Acidity, Basicity & Stability Golden Rules",
                expr = "Acid Strength ∝ Stability of Conjugate Base ∝ (−M, −I) / (+M, +I)",
                symbols = mapOf("−M/−I" to "Electron-withdrawing groups (NO₂, CN, CHO)", "+M/+I" to "Electron-donating groups (OH, OCH₃, NH₂, R)"),
                unit = "pK_a", dim = "[1]",
                conditions = "Higher acid strength = lower pK_a; higher base strength = lower pK_b.",
                application = "Comparing substituted phenols, benzoic acids, and amines.",
                recognize = "Problem asks 'arrange in increasing order of acidic/basic strength'.",
                derivation = listOf("Stabilizing the anion A⁻ shifts HA ⇌ H⁺ + A⁻ forward."),
                example = example(
                    q = "Arrange in increasing acidic strength: Phenol, p-nitrophenol, p-cresol (p-methylphenol).",
                    given = "−NO₂ is −M/−I; −CH₃ is +H/+I", req = "Acidic order",
                    concept = "Conjugate Base Stability", formula = "EWG boosts acidity; EDG lowers acidity",
                    reason = "NO₂ stabilizes phenoxide ion strongly.",
                    sub = "p-cresol < Phenol < p-nitrophenol", calc = listOf("−NO₂ strongly pulls negative charge"),
                    ans = "p-cresol < Phenol < p-nitrophenol", unit = "order", mistake = "Thinking EDG boosts acidity."
                ),
                mistake = "Applying inductive effect stronger than resonance for −NO₂ or −OH.",
                tip = "Aqueous basicity of methylamines: 2° > 1° > 3° > NH₃; ethylamines: 2° > 3° > 1° > NH₃!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_11_q1", chapterId = "chem_11", diff = DifficultyLevel.JEE_MAIN,
                prompt = "Which species is aromatic according to Hückel's rule?",
                options = listOf("Cyclobutadiene (4π)", "Cyclopentadienyl cation (4π)", "Cyclopentadienyl anion (6π)", "Cyclooctatetraene (non-planar)"),
                correctIdx = 2, hint = "Count cyclic conjugated π electrons = 4n+2.",
                formulaUsed = "4n + 2 π electrons", conceptTested = "Aromaticity",
                steps = listOf("Cyclopentadienyl anion has 2 double bonds + 1 lone pair = 6π (n = 1), planar & cyclic → Aromatic!")
            ),
        ),
        keyShortcuts = listOf("Aromatic > Non-aromatic > Anti-aromatic", "Halogens: −I > +M (deactivating, o/p directing)", "Hyperconjugation count = α-H atoms"),
        commonMistakes = listOf("Calling cyclooctatetraene anti-aromatic (it bends tub-shaped → non-aromatic!)"),
        frequentlyTested = listOf("Aromaticity", "Acidic strength (ortho effect)", "Carbocation rearrangement")
    ),

    // 12. Isomerism
    Chapter(
        id = "chem_12", subjectId = SubjectId.CHEMISTRY, number = 12, title = "Isomerism",
        subtopics = listOf("Structural Isomerism", "Geometrical (Cis–Trans / E–Z)", "Optical Isomerism & Chirality", "R/S & Meso Compounds", "Conformational (Ethane / Butane)"),
        simulation = null,
        intro = intro(
            overview = "Same molecular formula, dramatically different 3D shape—and sometimes completely different biological effect (medicine vs poison!).",
            whatItStudies = "Chain/position/functional/metamerism, tautomerism, cis-trans/E-Z, chirality, enantiomers, diastereomers, and conformations.",
            whyImportant = "High-yield JEE Advanced spatial visualization chapter.",
            applications = listOf("Chiral drug safety (ibuprofen, thalidomide)", "Polymer flexibility", "Vitamin A vision switch (cis→trans)"),
            prerequisites = listOf("IUPAC Nomenclature", "General Organic Chemistry"),
            connections = listOf("Hydrocarbons", "Haloalkanes & Biomolecules (Class 12)")
        ),
        concepts = listOf(
            concept(
                id = "chem_12_c1", name = "Enantiomers vs Diastereomers vs Meso",
                simple = "Enantiomers are non-superimposable mirror images; Meso has chiral centers yet a symmetry plane makes it optically INACTIVE.",
                scientific = "Chiral molecules lack plane (POS) and center of symmetry (COS). Diastereomers are stereoisomers that are NOT mirror images.",
                explanation = "Enantiomers share identical melting/boiling points but rotate plane-polarized light equally in opposite directions.",
                significance = "Crucial for counting exact stereoisomers.",
                siUnit = "deg (optical rotation)", dimension = "[1]",
                example = "Tartaric acid has 2 chiral centers → 3 stereoisomers (d, l pair + 1 inactive meso!).",
                application = "Racemic mixture resolution.",
                misconception = "Assuming every molecule with chiral carbons must be optically active (meso compounds aren't!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_12_l1", name = "CIP Sequence Rule (E/Z & R/S)", scientist = "Cahn, Ingold & Prelog",
                statement = "Assign priority by atomic number Z of the directly attached atom; break ties moving outward atom-by-atom.",
                simple = "Heavier atom wins priority #1.",
                expression = "Z (Zusammen = same side) / E (Entgegen = opposite side)",
                conditions = "For R/S, place lowest priority (#4) pointing away from you; 1→2→3 CW = R, CCW = S.",
                limitations = listOf("If #4 lies on horizontal line of Fischer projection, flip the result!"),
                applications = listOf("Unambiguous 3D stereochemical naming"),
                specialCase = "If #4 is vertical in Fischer: CW = R, CCW = S directly."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_12_f1", chapterId = "chem_12", subtopic = "Counting Isomers",
                name = "Maximum Stereoisomer Counting Formulas",
                expr = "Unsymmetrical: Total = 2ⁿ | Symmetrical (even n): 2ⁿ⁻¹ + 2^(n/2−1)",
                symbols = mapOf("n" to "Number of stereocenters (chiral centers + active double bonds)"),
                unit = "Count", dim = "[1]",
                conditions = "Check for plane/center of symmetry first!",
                application = "Fastest counting trick for multi-chiral JEE questions.",
                recognize = "Asks 'total number of stereoisomers / optically active isomers'.",
                derivation = listOf("Subtract duplicate meso forms when molecule splits symmetrically."),
                example = example(
                    q = "How many stereoisomers does CH₃−CH(OH)−CH(OH)−CH₃ (symmetrical, n = 2) have?",
                    given = "n = 2 (even, symmetrical)", req = "Total stereoisomers",
                    concept = "Symmetrical Counting", formula = "Active = 2ⁿ⁻¹, Meso = 2^(n/2−1)",
                    reason = "Identical ends create internal mirror symmetry.",
                    sub = "Active = 2¹ = 2, Meso = 2⁰ = 1", calc = listOf("Total = 2 + 1 = 3"),
                    ans = "3", unit = "isomers", mistake = "Answering 2² = 4 and double-counting the meso form."
                ),
                mistake = "Forgetting cis/trans counts only when BOTH alkene carbons carry two DIFFERENT groups.",
                tip = "Butane conformer stability: Anti > Gauche > Partially Eclipsed > Fully Eclipsed!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_12_q1", chapterId = "chem_12", diff = DifficultyLevel.MHT_CET,
                prompt = "A meso compound is optically inactive because of:",
                options = listOf("External compensation", "Internal compensation", "Zero chiral carbons", "High molecular weight"),
                correctIdx = 1, hint = "One half of the same molecule cancels the other half's rotation.",
                formulaUsed = "POS/COS symmetry", conceptTested = "Meso vs Racemic",
                steps = listOf("Meso cancels internally; racemic mixture cancels externally (50:50 d & l).")
            ),
        ),
        keyShortcuts = listOf("Racemic = external compensation; Meso = internal compensation", "Anti butane most stable (exception: H-bonding like ethylene glycol prefers Gauche!)"),
        commonMistakes = listOf("Assuming chiral center automatically means optical activity"),
        frequentlyTested = listOf("Stereoisomer counts", "R/S & E/Z assignment", "Tautomerism enol content")
    ),
)
