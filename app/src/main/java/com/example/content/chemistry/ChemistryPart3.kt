package com.example.content.chemistry

import com.example.content.concept
import com.example.content.example
import com.example.content.formula
import com.example.content.intro
import com.example.content.law
import com.example.content.mcq
import com.example.model.Chapter
import com.example.model.DifficultyLevel
import com.example.model.SubjectId

val chemistryPart3: List<Chapter> = listOf(
    // 13. Hydrocarbons
    Chapter(
        id = "chem_13", subjectId = SubjectId.CHEMISTRY, number = 13, title = "Hydrocarbons",
        subtopics = listOf("Alkanes (Halogenation, Wurtz)", "Alkenes (Markovnikov, Ozonolysis)", "Alkynes (Acidic H, Hydration)", "Benzene & Electrophilic Substitution"),
        simulation = null,
        intro = intro(
            overview = "Alkanes, alkenes, alkynes, and aromatic hydrocarbons are the backbone of organic synthesis and petrochemical energy.",
            whatItStudies = "Preparation, addition/substitution mechanisms, ozonolysis puzzle solving, and directing groups on benzene.",
            whyImportant = "High-scoring reaction map chapter driving almost every Class 12 conversion!",
            applications = listOf("LPG/CNG fuels", "Plastics (polyethene)", "Industrial aromatic synthesis"),
            prerequisites = listOf("IUPAC", "GOC", "Isomerism"),
            connections = listOf("All Class 12 Organic Chemistry chapters")
        ),
        concepts = listOf(
            concept(
                id = "chem_13_c1", name = "Reductive Ozonolysis Shortcut",
                simple = "Chop every C=C double bond right in half and stick an oxygen (=O) on each cut end!",
                scientific = "Alkene + O₃ followed by Zn/H₂O cleaves π and σ bonds cleanly into aldehydes/ketones.",
                explanation = "Works in reverse too: erase the =O oxygens and stitch the carbons back together to find the original alkene.",
                significance = "Fastest puzzle solver in Organic Chemistry.",
                siUnit = "—", dimension = "—",
                example = "2-butene → 2 molecules of ethanal (CH₃CHO).",
                application = "Identifying unknown double-bond positions.",
                misconception = "Forgetting oxidative ozonolysis (H₂O₂) pushes aldehydes further to carboxylic acids."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_13_l1", name = "Markovnikov & Anti-Markovnikov (Peroxide) Rules", scientist = "Vladimir Markovnikov & Morris Kharasch",
                statement = "Electrophilic HX adds so H joins the carbon with MORE hydrogens (via stabler carbocation); HBr + peroxide reverses regioselectivity via free radicals.",
                simple = "Rich gets richer (H goes to more-H carbon); HBr+peroxide flips it!",
                expression = "CH₃CH=CH₂ + HBr → 2-bromopropane  |  + HBr/ROOR → 1-bromopropane",
                conditions = "Peroxide effect works ONLY for HBr (never HCl or HI due to thermodynamics!).",
                limitations = listOf("Rearrangement happens in ionic Markovnikov if a stabler carbocation is nearby"),
                applications = listOf("Targeted synthesis of 1- vs 2-bromoalkanes"),
                specialCase = "Saytzeff rule: elimination gives more substituted (more stable) alkene as major product."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_13_f1", chapterId = "chem_13", subtopic = "Key Reactions",
                name = "Diagnostic Tests & Master Hydrocarbon Reactions",
                expr = "Terminal alkyne + AgNO₃/NH₄OH → White ppt | Alkene + Cold KMnO₄ → Brown ppt",
                symbols = mapOf("Baeyer's reagent" to "Cold dilute alkaline KMnO₄", "Wurtz" to "2RX + 2Na/dry ether → R−R"),
                unit = "—", dim = "—",
                conditions = "Tollen's/Fehling's detect terminal −C≡CH; Wurtz best for symmetrical alkanes.",
                application = "Distinguishing alkane vs alkene vs terminal alkyne.",
                recognize = "Keywords: 'gives white precipitate with ammoniacal AgNO₃', 'decolorizes Br₂ water'.",
                derivation = listOf("sp-hybridized terminal carbon has 50% s-character, making H weakly acidic."),
                example = example(
                    q = "How do you distinguish But-1-yne from But-2-yne?",
                    given = "Terminal vs internal alkyne", req = "Chemical test",
                    concept = "Terminal Alkyne Acidity", formula = "R−C≡CH + [Ag(NH₃)₂]⁺ → R−C≡CAg↓",
                    reason = "Only But-1-yne has an acidic terminal hydrogen.",
                    sub = "Ammoniacal AgNO₃ (Tollen's)", calc = listOf("But-1-yne gives white ppt; But-2-yne no reaction"),
                    ans = "Ammoniacal AgNO₃", unit = "test", mistake = "Using Br₂ water (both decolorize it!)."
                ),
                mistake = "Applying peroxide effect to HCl or HI (only HBr works!).",
                tip = "Lindlar catalyst (Pd/BaSO₄) → CIS alkene; Birch/Na+liq NH₃ → TRANS alkene!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_13_q1", chapterId = "chem_13", diff = DifficultyLevel.JEE_MAIN,
                prompt = "Hydrogenation of but-2-yne using Na / liquid NH₃ yields predominantly:",
                options = listOf("cis-But-2-ene", "trans-But-2-ene", "Butane", "But-1-ene"),
                correctIdx = 1, hint = "Birch/dissolving-metal reduction is anti-addition.",
                formulaUsed = "Na/liq NH₃ → trans", conceptTested = "Stereoselective alkyne reduction",
                steps = listOf("Na/liq NH₃ gives trans-alkene; Lindlar gives cis-alkene.")
            ),
        ),
        keyShortcuts = listOf("Lindlar = cis, Na/liq NH₃ = trans", "Peroxide works ONLY with HBr", "Friedel-Crafts fails on strongly deactivated rings (nitrobenzene/aniline)"),
        commonMistakes = listOf("Using peroxide effect on HCl", "Missing carbocation rearrangement in HBr addition"),
        frequentlyTested = listOf("Ozonolysis", "Anti-Markovnikov HBr", "Directing effects on benzene")
    ),

    // 14. Hydrogen
    Chapter(
        id = "chem_14", subjectId = SubjectId.CHEMISTRY, number = 14, title = "Hydrogen",
        subtopics = listOf("Isotopes & Ortho/Para H₂", "Hydrides", "Hard vs Soft Water", "Hydrogen Peroxide (H₂O₂)", "Volume Strength"),
        simulation = null,
        intro = intro(
            overview = "Hydrogen is the simplest and most abundant element in the universe, forming water, hydrides, and H₂O₂.",
            whatItStudies = "Protium/deuterium/tritium, ionic/covalent/metallic hydrides, water hardness removal, and H₂O₂ volume strength.",
            whyImportant = "Quick scoring MHT-CET & JEE Main numericals (especially volume strength of H₂O₂!).",
            applications = listOf("Fuel cells", "Water softening", "Antiseptic H₂O₂"),
            prerequisites = listOf("Mole Concept", "Redox Reactions"),
            connections = listOf("S-Block Elements", "Environmental Chemistry")
        ),
        concepts = listOf(
            concept(
                id = "chem_14_c1", name = "Hydrogen Peroxide Structure",
                simple = "An 'open-book' shape that keeps lone pairs on oxygens far apart.",
                scientific = "Non-planar skewed structure; dihedral angle 111.5° (gas) and 90.2° (solid).",
                explanation = "Acts as BOTH oxidizing and reducing agent because oxygen is at intermediate state −1.",
                significance = "Explains its dipole moment and chemical versatility.",
                siUnit = "deg", dimension = "[1]",
                example = "2H₂O₂ → 2H₂O + O₂ (light-catalyzed, stored in dark wax-lined bottles).",
                application = "Bleaching and disinfection.",
                misconception = "Thinking H₂O₂ is flat/planar."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_14_l1", name = "Hardness Classification", scientist = "Standard Water Chemistry",
                statement = "Temporary hardness is due to bicarbonates of Ca²⁺/Mg²⁺; permanent hardness is due to chlorides and sulfates.",
                simple = "Boiling removes temporary hardness; permanent needs washing soda, Calgon, or ion-exchange resins.",
                expression = "Ca(HCO₃)₂ —(heat)→ CaCO₃↓ + H₂O + CO₂",
                conditions = listOf("Clark's method uses calculated slaked lime Ca(OH)₂"),
                limitations = listOf("Excess lime causes hardness to return"),
                applications = listOf("Industrial boilers & drinking water plants"),
                specialCase = "Heavy water (D₂O) acts as moderator in nuclear reactors."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_14_f1", chapterId = "chem_14", subtopic = "H₂O₂ Strength",
                name = "Volume Strength of H₂O₂ Shortcut",
                expr = "Volume Strength = 11.2 × M = 5.6 × N",
                symbols = mapOf("M" to "Molarity", "N" to "Normality (n_f = 2)"),
                unit = "V (L of O₂ per L solution at STP)", dim = "[1]",
                conditions = "STP defined at 0°C, 1 atm (22.4 L/mol).",
                application = "Converting '10 V H₂O₂' or '20 V H₂O₂' immediately into Molarity & Normality.",
                recognize = "Label reads '10 V', '20 V', or '30 V' H₂O₂.",
                derivation = listOf("2 mol H₂O₂ → 1 mol O₂ (22.4 L) ⇒ 1 M H₂O₂ gives 11.2 L O₂."),
                example = example(
                    q = "Find Molarity and Normality of 22.4 V H₂O₂.",
                    given = "Vol Strength = 22.4 V", req = "M and N",
                    concept = "H₂O₂ Strength", formula = "V = 11.2M = 5.6N",
                    reason = "Direct stoichiometric shortcut.",
                    sub = "M = 22.4/11.2, N = 22.4/5.6", calc = listOf("M = 2 M, N = 4 N"),
                    ans = "2 M, 4 N", unit = "M, N", mistake = "Swapping 11.2 and 5.6."
                ),
                mistake = "Forgetting H₂O₂ n-factor is 2.",
                tip = "Remember: % w/v = (17/56) × Volume Strength ≈ 0.304 × V.",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_14_q1", chapterId = "chem_14", diff = DifficultyLevel.MHT_CET,
                prompt = "The normality of a '11.2 V' hydrogen peroxide solution is:",
                options = listOf("0.5 N", "1 N", "2 N", "4 N"),
                correctIdx = 2, hint = "Volume Strength = 5.6 × N.",
                formulaUsed = "V = 5.6 × N", conceptTested = "H₂O₂ volume strength",
                steps = listOf("N = 11.2 / 5.6 = 2 N.")
            ),
        ),
        keyShortcuts = listOf("H₂O₂: V = 11.2 M = 5.6 N", "Hardness: Temporary (HCO₃⁻), Permanent (Cl⁻, SO₄²⁻)"),
        commonMistakes = listOf("Thinking D₂O is used as coolant only (it's primarily a neutron moderator)"),
        frequentlyTested = listOf("Volume strength numericals", "Open-book structure", "Permanent hardness methods")
    ),

    // 15. S-Block Elements
    Chapter(
        id = "chem_15", subjectId = SubjectId.CHEMISTRY, number = 15, title = "S-Block Elements",
        subtopics = listOf("Alkali Metals (Group 1)", "Alkaline Earth Metals (Group 2)", "Flame Colours", "Liquid NH₃ Solutions", "Diagonal Relationship", "Important Compounds"),
        simulation = null,
        intro = intro(
            overview = "Group 1 and 2 metals are light, soft, fiercely reactive, and paint fireworks in vivid flame colours.",
            whatItStudies = "Hydration vs lattice enthalpy, diagonal pairs (Li–Mg, Be–Al), oxides/peroxides/superoxides, and Solvay process.",
            whyImportant = "Pure memory-to-marks return in JEE Main & MHT-CET.",
            applications = listOf("Plaster of Paris casts", "Solvay washing soda", "Biochemistry of Na⁺/K⁺ pumps"),
            prerequisites = listOf("Periodic Table", "Chemical Bonding"),
            connections = listOf("P-Block Elements", "Redox Reactions")
        ),
        concepts = listOf(
            concept(
                id = "chem_15_c1", name = "Alkali Metals in Liquid Ammonia",
                simple = "Dissolving Na or K in liquid NH₃ turns it deep blue and electrically conducting!",
                scientific = "Solvated electrons [e(NH₃)ᵧ]⁻ absorb red light (emitting deep blue) and cause paramagnetism.",
                explanation = "At higher concentration (>3 M), color shifts bronze and becomes diamagnetic.",
                significance = "Classic favorite JEE/MHT-CET inorganic question.",
                siUnit = "—", dimension = "—",
                example = "M + (x+y)NH₃ → [M(NH₃)ₓ]⁺ + [e(NH₃)ᵧ]⁻.",
                application = "Used in Birch reduction of alkynes & benzene.",
                misconception = "Thinking the metal cation causes the blue color (it's the solvated electron!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_15_l1", name = "Diagonal Relationship", scientist = "Periodic Property Trend",
                statement = "Period 2 elements show striking chemical similarity to elements diagonally below-right in Period 3 (Li~Mg, Be~Al).",
                simple = "Moving right shrinks size; moving down grows it—the two effects cancel!",
                expression = "Polarizing Power (q/r): Li ≈ Mg,   Be ≈ Al",
                conditions = "Holds prominently for Period 2 vs Period 3 pairs.",
                limitations = listOf("Weakens further down the periodic table"),
                applications = listOf("Li & Mg both form nitrides (Li₃N, Mg₃N₂); BeO & Al₂O₃ are amphoteric"),
                specialCase = "Beryllium chloride (BeCl₂) is covalent and polymeric in solid state."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_15_f1", chapterId = "chem_15", subtopic = "Key Compounds",
                name = "Hydration, Oxide Type & Plaster of Paris",
                expr = "Li→Li₂O, Na→Na₂O₂, K/Rb/Cs→MO₂ | POP: CaSO₄·½H₂O",
                symbols = mapOf("Gypsum" to "CaSO₄·2H₂O", "Dead-burnt plaster" to "Anhydrous CaSO₄"),
                unit = "—", dim = "—",
                conditions = "Solvay process fails for K₂CO₃ because KHCO₃ is too soluble in water!",
                application = "Quickly matching Group 1 oxides, solubility trends, and flame tests.",
                recognize = "Flame colours: Li crimson, Na golden yellow, K lilac, Ca brick red, Sr crimson, Ba apple green.",
                derivation = listOf("Smaller Li⁺ stabilizes tiny O²⁻; larger K⁺/Cs⁺ stabilize bigger O₂⁻ superoxide ion."),
                example = example(
                    q = "Which alkali metal ion has the LOWEST ionic mobility in aqueous solution?",
                    given = "Li⁺, Na⁺, K⁺, Cs⁺ in water", req = "Lowest mobility",
                    concept = "Hydration Energy", formula = "Smaller gaseous ion = HUGE hydration shell",
                    reason = "Li⁺ attracts the thickest cloak of water molecules.",
                    sub = "Hydrated size: Li⁺(aq) > Na⁺ > K⁺ > Cs⁺", calc = listOf("Biggest cloak moves slowest → Li⁺"),
                    ans = "Li⁺(aq)", unit = "ion", mistake = "Thinking smallest gas ion moves fastest in water!"
                ),
                mistake = "Thinking K₂CO₃ can be made by Solvay process.",
                tip = "Hydroxide solubility INCREASES down Group 2; sulfate solubility DECREASES down Group 2!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_15_q1", chapterId = "chem_15", diff = DifficultyLevel.MHT_CET,
                prompt = "The blue colour of dilute sodium solution in liquid ammonia is due to:",
                options = listOf("Na⁺ ions", "Ammoniated electrons", "NaNH₂", "H₂ gas"),
                correctIdx = 1, hint = "Look for free unpaired electron species.",
                formulaUsed = "M → M⁺(am) + e⁻(am)", conceptTested = "Liquid NH₃ solution",
                steps = listOf("Ammoniated electrons absorb red wavelength, making the solution deep blue and paramagnetic.")
            ),
        ),
        keyShortcuts = listOf("Flame: Li(crimson), Na(yellow), K(violet), Ba(green)", "Group 2: OH⁻ solubility ↑ down; SO₄²⁻ solubility ↓ down"),
        commonMistakes = listOf("Mixing up gaseous radius vs hydrated radius order"),
        frequentlyTested = listOf("Liquid NH₃ solutions", "Superoxide formation", "Be & Li diagonal anomalies")
    ),

    // 16. P-Block Elements — Groups 13 and 14
    Chapter(
        id = "chem_16", subjectId = SubjectId.CHEMISTRY, number = 16, title = "P-Block Elements — Groups 13 and 14",
        subtopics = listOf("Inert Pair Effect", "Boron & Diborane (3c–2e⁻)", "Borax Bead Test", "Carbon Allotropes", "Silicones & Silicates"),
        simulation = null,
        intro = intro(
            overview = "Groups 13 and 14 bridge metals to non-metals—famous for electron-deficient diborane, inert pair effect, and carbon's endless frameworks.",
            whatItStudies = "Atomic anomalies (Ga < Al!), inert pair stability, banana bonds in B₂H₆, boric acid, diamond/graphite/fullerene, and silicones.",
            whyImportant = "High-yield JEE Main conceptual facts asked directly every year.",
            applications = listOf("Pyrex borosilicate glass", "Graphite lubricants & solar Si", "Silicone medical sealants"),
            prerequisites = listOf("Periodic Table", "Chemical Bonding"),
            connections = listOf("Class 12 P-Block Groups 15–18")
        ),
        concepts = listOf(
            concept(
                id = "chem_16_c1", name = "Inert Pair Effect",
                simple = "At the bottom of Groups 13 & 14, outer s² electrons refuse to participate in bonding!",
                scientific = "Poor shielding by inner d and f electrons pulls ns² electrons closer to nucleus, stabilizing lower oxidation state (M⁺ for Tl, M²⁺ for Pb).",
                explanation = "Makes Tl⁺ much stabler than Tl³⁺, and Pb²⁺ much stabler than Pb⁴⁺ (so PbO₂ is a strong oxidizer!).",
                significance = "Explains why SnCl₂ reduces while PbCl₄ oxidizes.",
                siUnit = "—", dimension = "—",
                example = "Group 13 +1 stability: B < Al < Ga < In < Tl.",
                application = "Predicting redox behavior of heavy p-block salts.",
                misconception = "Thinking Pb⁴⁺ is stabler than Pb²⁺."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_16_l1", name = "Boric Acid Lewis Acidity", scientist = "Standard Inorganic Principle",
                statement = "H₃BO₃ (B(OH)₃) is a weak MONOBASIC Lewis acid—it accepts OH⁻ from water instead of donating H⁺.",
                simple = "It borrows an OH⁻ to complete boron's octet, releasing one H⁺.",
                expression = "B(OH)₃ + 2H₂O ⇌ [B(OH)₄]⁻ + H₃O⁺",
                conditions = "Can be titrated sharply only after adding cis-diols (glycerol/mannitol).",
                limitations = listOf("Never releases 3 H⁺ ions!"),
                applications = listOf("Eye washes, carrom board lubricant, borosilicate glass"),
                specialCase = "Basicity of H₃BO₃ is 1, NOT 3!"
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_16_f1", chapterId = "chem_16", subtopic = "Key Structures",
                name = "Diborane Banana Bonds & Lewis Acidity",
                expr = "B₂H₆: 4 terminal (2c–2e⁻) + 2 bridge (3c–2e⁻)  |  BF₃ < BCl₃ < BBr₃ < BI₃",
                symbols = mapOf("3c–2e⁻" to "Three-center two-electron banana bond"),
                unit = "—", dim = "—",
                conditions = "BF₃ is weakest Lewis acid due to strongest 2pπ–2pπ back-bonding from F to B!",
                application = "Answering bonding & acidity questions in Group 13.",
                recognize = "Keywords: 'banana bond', 'back bonding', 'Ga vs Al radius'.",
                derivation = listOf("Back-bonding fills Boron's empty p-orbital best with matching-size 2p F orbital."),
                example = example(
                    q = "Why is the atomic radius of Gallium (135 pm) slightly smaller than Aluminium (143 pm)?",
                    given = "Ga lies below Al after 3d series", req = "Reason",
                    concept = "d-Orbital Poor Shielding", formula = "Poor shielding ⇒ higher Z_eff",
                    reason = "Ten inner 3d electrons shield poorly, pulling Ga's outer shell inward.",
                    sub = "Radius: B < Ga < Al < In < Tl", calc = listOf("IE₁ also spikes slightly at Ga"),
                    ans = "Poor shielding by 3d electrons", unit = "concept", mistake = "Assuming smooth increase down Group 13."
                ),
                mistake = "Thinking BF₃ is the strongest Lewis acid because F is most electronegative.",
                tip = "Note: Graphite is sp² (conductor); Diamond is sp³ (hardest insulator); Fullerene C₆₀ has 12 pentagons + 20 hexagons!",
                diff = DifficultyLevel.JEE_MAIN
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_16_q1", chapterId = "chem_16", diff = DifficultyLevel.JEE_MAIN,
                prompt = "The number of 3-center-2-electron (banana) bonds in one molecule of diborane (B₂H₆) is:",
                options = listOf("1", "2", "3", "4"),
                correctIdx = 1, hint = "Two bridging H atoms connect the two borons.",
                formulaUsed = "B₂H₆ bridging", conceptTested = "Electron-deficient bonding",
                steps = listOf("B₂H₆ has two B–H–B banana bonds and four terminal B–H bonds.")
            ),
        ),
        keyShortcuts = listOf("Lewis acidity: BF₃ < BCl₃ < BBr₃ < BI₃", "C₆₀: 12 pentagons + 20 hexagons", "H₃BO₃ is monobasic!"),
        commonMistakes = listOf("Calling boric acid tribasic", "Calling BF₃ strongest Lewis acid"),
        frequentlyTested = listOf("Diborane bonding", "Inert pair effect", "Back-bonding in boron halides")
    ),

    // 17. Environmental Chemistry
    Chapter(
        id = "chem_17", subjectId = SubjectId.CHEMISTRY, number = 17, title = "Environmental Chemistry",
        subtopics = listOf("Tropospheric & Stratospheric Pollution", "Acid Rain & Smog", "Greenhouse Gases", "Ozone Depletion", "BOD & Water Pollution"),
        simulation = null,
        intro = intro(
            overview = "Chemistry meets planetary stewardship—explaining acid rain, smog, ozone holes, and clean water metrics.",
            whatItStudies = "Air pollutants, classical vs photochemical smog, CFC ozone breakdown, greenhouse gases, and BOD.",
            whyImportant = "Easy direct question often appearing in JEE Main & MHT-CET.",
            applications = listOf("Air Quality Index monitoring", "Wastewater treatment", "Ozone-safe refrigerants"),
            prerequisites = listOf("Periodic Table", "Redox basics"),
            connections = listOf("Atmospheric Physics & Biology")
        ),
        concepts = listOf(
            concept(
                id = "chem_17_c1", name = "Biochemical Oxygen Demand (BOD)",
                simple = "How much oxygen microbes need to chew up organic waste in water.",
                scientific = "Amount of dissolved O₂ (ppm) consumed by aerobic bacteria over 5 days at 20°C.",
                explanation = "Clean water: BOD < 5 ppm. Heavily polluted sewage: BOD ≥ 17 ppm!",
                significance = "Standard global indicator of river/lake health.",
                siUnit = "ppm (mg/L)", dimension = "[1]",
                example = "Excess nitrates/phosphates trigger algae bloom → eutrophication → O₂ depletion.",
                application = "Municipal water quality testing.",
                misconception = "Thinking high BOD means healthy oxygen-rich water (high BOD means heavily POLLUTED!)."
            ),
        ),
        laws = listOf(
            law(
                id = "chem_17_l1", name = "Ozone Depletion Chain Reaction", scientist = "Molina, Rowland & Crutzen",
                statement = "UV light frees Cl• radicals from CFCs; each Cl• destroys thousands of O₃ molecules catalytically.",
                simple = "One chlorine radical loops repeatedly tearing ozone apart.",
                expression = "Cl• + O₃ → ClO• + O₂;   ClO• + O → Cl• + O₂",
                conditions = "Occurs intensely over Antarctica during polar spring via polar stratospheric clouds.",
                limitations = listOf("Montreal Protocol phased out CFCs"),
                applications = listOf("Stratospheric UV-B protection monitoring"),
                specialCase = "Acid rain pH is strictly below 5.6 (due to H₂SO₄ & HNO₃; normal rainwater is ~5.6 from H₂CO₃)."
            ),
        ),
        formulas = listOf(
            formula(
                id = "chem_17_f1", chapterId = "chem_17", subtopic = "Environmental Benchmarks",
                name = "Classic vs Photochemical Smog & Clean Water Limits",
                expr = "Acid rain pH < 5.6 | Clean BOD < 5 ppm | Drinking: F⁻ ≈ 1 ppm, Pb < 50 ppb, NO₃⁻ < 50 ppm",
                symbols = mapOf("Classical smog" to "Cool humid, reducing (SO₂ + smoke)", "Photochemical smog" to "Warm sunny, oxidizing (NOₓ + O₃ + PAN)"),
                unit = "ppm / pH", dim = "[1]",
                conditions = "WHO / NCERT drinking water standard limits.",
                application = "Direct fact-matching MCQs.",
                recognize = "Keywords: 'PAN', 'blue baby syndrome (NO₃⁻)', 'mottled teeth (F⁻ > 2 ppm)'.",
                derivation = listOf("Empirical public health safety thresholds."),
                example = example(
                    q = "Excess nitrate (>50 ppm) in drinking water causes which condition in infants?",
                    given = "NO₃⁻ > 50 ppm", req = "Medical effect",
                    concept = "Water Pollutant Effects", formula = "Methemoglobinemia",
                    reason = "Nitrate binds hemoglobin reducing O₂ transport.",
                    sub = "Blue Baby Syndrome", calc = listOf("Limit = 50 ppm"),
                    ans = "Blue Baby Syndrome", unit = "condition", mistake = "Confusing with excess fluoride (skeletal/dental damage)."
                ),
                mistake = "Confusing reducing classical smog (London) with oxidizing photochemical smog (LA).",
                tip = "Note: Photochemical smog components = O₃, NO, PAN, acrolein, formaldehyde!",
                diff = DifficultyLevel.MHT_CET
            ),
        ),
        questions = listOf(
            mcq(
                id = "chem_17_q1", chapterId = "chem_17", diff = DifficultyLevel.MHT_CET,
                prompt = "Rainwater is classified as acid rain when its pH falls below:",
                options = listOf("7.0", "6.5", "5.6", "4.0"),
                correctIdx = 2, hint = "Dissolved CO₂ naturally makes rain slightly acidic at pH 5.6.",
                formulaUsed = "CO₂ + H₂O ⇌ H₂CO₃", conceptTested = "Acid rain definition",
                steps = listOf("Normal rainwater has pH ~5.6; pH < 5.6 defines acid rain.")
            ),
        ),
        keyShortcuts = listOf("Clean BOD < 5 ppm; Polluted ≥ 17 ppm", "Acid rain pH < 5.6", "Classical = reducing (SO₂); Photochemical = oxidizing (PAN, O₃)"),
        commonMistakes = listOf("Saying normal rain has pH = 7.0", "Thinking high BOD means clean water"),
        frequentlyTested = listOf("BOD values", "Photochemical smog components", "Drinking water ion limits")
    ),
)
