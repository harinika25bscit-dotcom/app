package com.learnova.heritage.data

/**
 * Offline-first repository of curated world and cultural heritage items and quiz questions.
 */
object HeritageRepository {

    val heritageItems: List<HeritageItem> = listOf(
        HeritageItem(
            id = "brihadeeswarar",
            title = "Brihadeeswarar Temple",
            subtitle = "Masterpiece of Chola Dravidian Architecture",
            location = "Thanjavur, Tamil Nadu, India",
            era = "1010 CE (Chola Dynasty)",
            category = HeritageCategory.MONUMENTS,
            unescoStatus = "UNESCO World Heritage Site (1987)",
            summary = "Built by Emperor Rajaraja Chola I, the Brihadeeswarar Temple is a towering granite monument dedicated to Lord Shiva. Its 66-meter vimana (temple tower) is one of the tallest in the world and showcases extraordinary stone engineering without mortar.",
            highlights = listOf(
                "Constructed entirely from interlocking granite blocks",
                "Monolithic Nandi statue carved from a single 20-ton rock",
                "Intricate Chola-era frescoes and Tamil inscriptions",
                "Shadow of the main tower never falls on the ground at noon"
            ),
            funFact = "The massive 80-ton capstone (kalasam) at the top of the tower was hauled up using a 6-kilometer-long inclined ramp."
        ),
        HeritageItem(
            id = "hampi",
            title = "Group of Monuments at Hampi",
            subtitle = "Capital of the Vijayanagara Empire",
            location = "Karnataka, India",
            era = "14th–16th Century CE",
            category = HeritageCategory.MONUMENTS,
            unescoStatus = "UNESCO World Heritage Site (1986)",
            summary = "Set amidst a dramatic boulder-strewn landscape along the Tungabhadra River, Hampi was once the prosperous capital of the Vijayanagara Empire, featuring grand stone chariots, musical pillars, and royal enclosures.",
            highlights = listOf(
                "Vittala Temple's iconic Stone Chariot and musical pillars",
                "Virupaksha Temple, continuously active since the 7th century",
                "Sophisticated ancient aqueducts and stepped water tanks",
                "Lotus Mahal blending Hindu and Indo-Islamic styles"
            ),
            funFact = "The 56 musical pillars of the Vittala Temple produce distinct classical notes when gently tapped."
        ),
        HeritageItem(
            id = "taj_mahal",
            title = "Taj Mahal",
            subtitle = "Ivory-White Marble Mausoleum",
            location = "Agra, Uttar Pradesh, India",
            era = "1632–1653 CE (Mughal Era)",
            category = HeritageCategory.MONUMENTS,
            unescoStatus = "UNESCO World Heritage Site (1983)",
            summary = "Commissioned by Mughal Emperor Shah Jahan, the Taj Mahal is celebrated for its symmetrical proportions, pietra dura semi-precious stone inlays, and formal Charbagh gardens.",
            highlights = listOf(
                "Translucent Makrana marble that shifts hue with daylight",
                "Pietra dura floral inlays using jasper, jade, and lapis lazuli",
                "Four minarets tilted slightly outward to protect the main tomb",
                "Calligraphic verses proportioned to appear uniform from below"
            ),
            funFact = "Over 20,000 artisans and 1,000 elephants worked together to transport materials and craft the monument."
        ),
        HeritageItem(
            id = "petra",
            title = "Petra",
            subtitle = "The Rose-Red City Carved in Stone",
            location = "Ma'an Governorate, Jordan",
            era = "c. 300 BCE (Nabataean Kingdom)",
            category = HeritageCategory.MONUMENTS,
            unescoStatus = "UNESCO World Heritage Site (1985)",
            summary = "Half-built, half-carved into rose-colored sandstone cliffs, Petra was the thriving caravan capital of the Nabataeans, famed for its water conduit system and monumental facades like Al-Khazneh (The Treasury).",
            highlights = listOf(
                "Al-Khazneh (The Treasury) carved directly into sandstone cliff",
                "Ingenious Nabataean dams, cisterns, and terracotta pipes",
                "The Siq, a 1.2-kilometer natural gorge entrance",
                "800+ carved tombs, temples, and a rock-cut amphitheater"
            ),
            funFact = "Petra's water engineering allowed a desert city of 30,000 people to sustain lush gardens and public baths."
        ),
        HeritageItem(
            id = "machu_picchu",
            title = "Machu Picchu",
            subtitle = "Incan Citadel in the Clouds",
            location = "Cusco Region, Peru",
            era = "c. 1450 CE (Inca Empire)",
            category = HeritageCategory.MONUMENTS,
            unescoStatus = "UNESCO World Heritage Site (1983)",
            summary = "Perched at 2,430 meters in the Andes Mountains, Machu Picchu is an extraordinary example of dry-stone Inca masonry aligned with astronomical solstices.",
            highlights = listOf(
                "Ashlar masonry where stones fit together without mortar",
                "Intihuatana stone used as an astronomical clock",
                "700+ agricultural terraces preventing mountain erosion",
                "Earthquake-resistant trapezoidal doorways and windows"
            ),
            funFact = "The Inca built Machu Picchu without iron tools, wheels, or draft animals."
        ),
        HeritageItem(
            id = "bharatanatyam",
            title = "Bharatanatyam",
            subtitle = "Classical Dance of Storytelling & Rhythm",
            location = "Tamil Nadu, India",
            era = "2nd Century BCE – Present",
            category = HeritageCategory.TRADITIONS,
            unescoStatus = "Intangible Cultural Heritage",
            summary = "Rooted in the ancient Natya Shastra, Bharatanatyam combines expressive facial gestures (abhinaya), intricate footwork (adavu), and geometric postures to narrate timeless epics.",
            highlights = listOf(
                "Three core elements: Nritta (rhythm), Nritya (expression), Natya (drama)",
                "Accompanied by Carnatic music, mridangam, and nattuvangam",
                "Mudras (hand gestures) forming a complete visual vocabulary",
                "Preserved through temple traditions and modern global stages"
            ),
            funFact = "Every Bharatanatyam performance traditionally begins with Alarippu, a rhythmic invocation that warms up the dancer's body."
        ),
        HeritageItem(
            id = "kalaripayattu",
            title = "Kalaripayattu",
            subtitle = "Ancient Martial Art of Kerala",
            location = "Kerala, India",
            era = "c. 3rd Century BCE – Present",
            category = HeritageCategory.TRADITIONS,
            unescoStatus = "Living Martial Heritage",
            summary = "Considered one of the oldest surviving martial arts, Kalaripayattu blends physical agility, weapon mastery, and traditional Ayurvedic healing within a sunken training arena called a kalari.",
            highlights = listOf(
                "Focuses on balance, flexibility, and marmas (vital pressure points)",
                "Includes unarmed combat, wooden staffs, and the flexible urumi sword",
                "Integrates oil massages and herbal medicine for recovery",
                "Influenced classical dance forms like Kathakali"
            ),
            funFact = "Training traditionally starts with body conditioning using herbal oils to make joints supple."
        ),
        HeritageItem(
            id = "indus_valley",
            title = "Indus Valley Civilization",
            subtitle = "Bronze Age Urban Planners",
            location = "South Asia (Harappa, Mohenjo-daro, Dholavira)",
            era = "3300–1300 BCE",
            category = HeritageCategory.CIVILIZATIONS,
            unescoStatus = "UNESCO World Heritage (Mohenjo-daro & Dholavira)",
            summary = "One of the world's earliest urban civilizations, renowned for grid-planned cities, standardized baked bricks, covered drainage systems, and undeciphered steatite seals.",
            highlights = listOf(
                "Grid-pattern streets and multi-story brick houses",
                "Advanced covered sewer and public bath systems",
                "Standardized weights and measures for maritime trade",
                "Dholavira's massive rock-cut water reservoirs"
            ),
            funFact = "Unlike other Bronze Age civilizations, Indus cities show remarkably little evidence of warfare or royal palaces."
        ),
        HeritageItem(
            id = "chola_dynasty",
            title = "The Chola Maritime Empire",
            subtitle = "Masters of Bronze, Temples & Sea Trade",
            location = "Southern India & Southeast Asia",
            era = "9th–13th Century CE",
            category = HeritageCategory.CIVILIZATIONS,
            unescoStatus = "Great Living Chola Temples (UNESCO)",
            summary = "The Cholas united South India and projected maritime influence across Sri Lanka, Malaysia, and Indonesia, leaving behind monumental granite temples and exquisite lost-wax bronze sculptures.",
            highlights = listOf(
                "Lost-wax (cire perdue) Chola bronze Nataraja sculptures",
                "Local village self-governance recorded in Uttaramerur inscriptions",
                "Blue-water navy securing Indian Ocean spice trade routes",
                "Patronage of Tamil literature, poetry, and temple music"
            ),
            funFact = "The Uttaramerur inscriptions detail a 1,000-year-old democratic election system using palm-leaf ballots in a pot."
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            question = "Which empire built the Brihadeeswarar Temple in Thanjavur?",
            options = listOf("Mughal Empire", "Chola Dynasty", "Vijayanagara Empire", "Maurya Empire"),
            correctIndex = 1,
            explanation = "Emperor Rajaraja Chola I completed the Brihadeeswarar Temple in 1010 CE."
        ),
        QuizQuestion(
            id = "q2",
            question = "What is unique about the 56 pillars of the Vittala Temple in Hampi?",
            options = listOf(
                "They are made of pure gold",
                "They float on water",
                "They produce musical notes when tapped",
                "They were brought from Egypt"
            ),
            correctIndex = 2,
            explanation = "The Vittala Temple's stone pillars are carved to resonate with distinct classical musical notes."
        ),
        QuizQuestion(
            id = "q3",
            question = "Which ancient civilization is famous for grid-planned cities and covered drainage systems?",
            options = listOf("Inca Empire", "Indus Valley Civilization", "Nabataean Kingdom", "Sparta"),
            correctIndex = 1,
            explanation = "Indus Valley cities like Mohenjo-daro and Dholavira pioneered urban sanitation and grid layouts."
        ),
        QuizQuestion(
            id = "q4",
            question = "In which country is the rock-cut city of Petra located?",
            options = listOf("Peru", "Jordan", "Cambodia", "Greece"),
            correctIndex = 1,
            explanation = "Petra was carved into rose-red sandstone cliffs in southern Jordan by the Nabataeans."
        ),
        QuizQuestion(
            id = "q5",
            question = "What are the three core elements of Bharatanatyam?",
            options = listOf(
                "Nritta, Nritya, and Natya",
                "Yoga, Kalari, and Silambam",
                "Raga, Tala, and Pallavi",
                "Sutra, Mantra, and Tantra"
            ),
            correctIndex = 0,
            explanation = "Bharatanatyam weaves together Nritta (pure rhythm), Nritya (expression), and Natya (dramatic storytelling)."
        )
    )

    fun getById(id: String): HeritageItem? = heritageItems.find { it.id == id }
}
