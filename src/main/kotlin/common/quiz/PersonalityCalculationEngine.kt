package com.itinerary.common.quiz

/**
 * Engine for calculating personality type based on quiz answers
 * Uses trait scores to categorize users into 6 main groups with 4 subcategories each
 */
object PersonalityCalculationEngine {

    /**
     * Calculate personality type based on user answers
     * @param answeredQuestions Map of questionId to selectedOptionId
     * @return PersonalityResult containing category and subcategory
     */
    fun calculatePersonality(answeredQuestions: Map<Int, Int>): PersonalityResult {
        val traitScores = calculateTraitScores(answeredQuestions)
        val category = determineMainCategory(traitScores)
        val subcategory = determineSubcategory(category, traitScores)
        val explanation = generateExplanation(category, subcategory, traitScores)

        return PersonalityResult(
            category = category,
            subcategory = subcategory,
            traitScores = traitScores,
            description = getCategoryDescription(category),
            subdescription = getSubcategoryDescription(subcategory),
            traits = explanation.traits,
            strengths = explanation.strengths,
            travelStyle = explanation.travelStyle,
            recommendedActivities = explanation.recommendedActivities
        )
    }

    /**
     * Calculate total scores for each personality trait based on selected options
     */
    private fun calculateTraitScores(answeredQuestions: Map<Int, Int>): Map<PersonalityTrait, Int> {
        val scores = mutableMapOf<PersonalityTrait, Int>()
        PersonalityTrait.values().forEach { scores[it] = 0 }

        answeredQuestions.forEach { (questionId, optionId) ->
            val question = PersonalityQuizBank.questions.find { it.id == questionId }
            val option = question?.options?.find { it.id == optionId }

            option?.traits?.forEach { (trait, score) ->
                scores[trait] = (scores[trait] ?: 0) + score
            }
        }

        return scores
    }

    /**
     * Determine the main personality category based on trait dominance
     */
    private fun determineMainCategory(traitScores: Map<PersonalityTrait, Int>): PersonalityCategory {
        val normalizedScores = normalizeScores(traitScores)

        return when {
            // EXPLORER: High adventurousness & openness + curiosity
            normalizedS)cores[PersonalityTrait.ADVENTUROUS] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.OPENNESS] ?: 0 > 0.5 -> PersonalityCategory.EXPLORER

            // COLLABORATOR: High social & collaborative
            normalizedScores[PersonalityTrait.SOCIAL] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.COLLABORATIVE] ?: 0 > 0.6 -> PersonalityCategory.COLLABORATOR

            // CREATOR: High creativity & openness
            normalizedScores[PersonalityTrait.CREATIVITY] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.OPENNESS] ?: 0 > 0.5 -> PersonalityCategory.CREATOR

            // STRATEGIST: High leadership & low spontaneity (planned)
            normalizedScores[PersonalityTrait.LEADERSHIP] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.SPONTANEITY] ?: 0 < 0.4 -> PersonalityCategory.STRATEGIST

            // HARMONIZER: High collaborative & low adventurousness
            normalizedScores[PersonalityTrait.COLLABORATIVE] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.ADVENTUROUS] ?: 0 < 0.4 -> PersonalityCategory.HARMONIZER

            // MAVERICK: High spontaneity & adventurousness
            normalizedScores[PersonalityTrait.SPONTANEITY] ?: 0 > 0.6 &&
            normalizedScores[PersonalityTrait.ADVENTUROUS] ?: 0 > 0.5 -> PersonalityCategory.MAVERICK

            // Default fallback: determine by single dominant trait
            else -> {
                val dominantTrait = traitScores.maxByOrNull { it.value }?.key
                when (dominantTrait) {
                    PersonalityTrait.ADVENTUROUS -> PersonalityCategory.EXPLORER
                    PersonalityTrait.SOCIAL -> PersonalityCategory.COLLABORATOR
                    PersonalityTrait.CREATIVITY -> PersonalityCategory.CREATOR
                    PersonalityTrait.LEADERSHIP -> PersonalityCategory.STRATEGIST
                    PersonalityTrait.COLLABORATIVE -> PersonalityCategory.HARMONIZER
                    else -> PersonalityCategory.MAVERICK
                }
            }
        }
    }

    /**
     * Determine the subcategory within a main category
     */
    private fun determineSubcategory(
        category: PersonalityCategory,
        traitScores: Map<PersonalityTrait, Int>
    ): PersonalitySubcategory {
        val normalized = normalizeScores(traitScores)

        return when (category) {
            PersonalityCategory.EXPLORER -> {
                when {
                    normalized[PersonalityTrait.SPONTANEITY] ?: 0 > 0.7 ->
                        PersonalitySubcategory.EXPLORER_THRILL_SEEKER
                    normalized[PersonalityTrait.CURIOSITY] ?: 0 > 0.6 ->
                        PersonalitySubcategory.EXPLORER_SCHOLAR
                    normalized[PersonalityTrait.SOCIAL] ?: 0 > 0.5 ->
                        PersonalitySubcategory.EXPLORER_TRAILBLAZER
                    else -> PersonalitySubcategory.EXPLORER_NATURE_LOVER
                }
            }

            PersonalityCategory.COLLABORATOR -> {
                when {
                    normalized[PersonalityTrait.LEADERSHIP] ?: 0 > 0.6 ->
                        PersonalitySubcategory.COLLABORATOR_LEADER
                    normalized[PersonalityTrait.SOCIAL] ?: 0 > 0.7 ->
                        PersonalitySubcategory.COLLABORATOR_NETWORKER
                    normalized[PersonalityTrait.OPENNESS] ?: 0 > 0.5 ->
                        PersonalitySubcategory.COLLABORATOR_MEDIATOR
                    else -> PersonalitySubcategory.COLLABORATOR_ORGANIZER
                }
            }

            PersonalityCategory.CREATOR -> {
                when {
                    normalized[PersonalityTrait.CREATIVITY] ?: 0 > 0.8 ->
                        PersonalitySubcategory.CREATOR_ARTIST
                    normalized[PersonalityTrait.CURIOSITY] ?: 0 > 0.6 ->
                        PersonalitySubcategory.CREATOR_STORYTELLER
                    normalized[PersonalityTrait.SPONTANEITY] ?: 0 > 0.6 ->
                        PersonalitySubcategory.CREATOR_INNOVATOR
                    else -> PersonalitySubcategory.CREATOR_CURATOR
                }
            }

            PersonalityCategory.STRATEGIST -> {
                when {
                    normalized[PersonalityTrait.CURIOSITY] ?: 0 > 0.7 ->
                        PersonalitySubcategory.STRATEGIST_ANALYST
                    normalized[PersonalityTrait.CREATIVITY] ?: 0 > 0.5 ->
                        PersonalitySubcategory.STRATEGIST_VISIONARY
                    normalized[PersonalityTrait.COLLABORATIVE] ?: 0 > 0.5 ->
                        PersonalitySubcategory.STRATEGIST_ARCHITECT
                    else -> PersonalitySubcategory.STRATEGIST_PLANNER
                }
            }

            PersonalityCategory.HARMONIZER -> {
                when {
                    normalized[PersonalityTrait.CURIOSITY] ?: 0 > 0.6 ->
                        PersonalitySubcategory.HARMONIZER_EMPATH
                    normalized[PersonalityTrait.SOCIAL] ?: 0 > 0.7 ->
                        PersonalitySubcategory.HARMONIZER_CONNECTOR
                    normalized[PersonalityTrait.LEADERSHIP] ?: 0 > 0.5 ->
                        PersonalitySubcategory.HARMONIZER_PEACEMAKER
                    else -> PersonalitySubcategory.HARMONIZER_SUPPORTER
                }
            }

            PersonalityCategory.MAVERICK -> {
                when {
                    normalized[PersonalityTrait.LEADERSHIP] ?: 0 > 0.6 ->
                        PersonalitySubcategory.MAVERICK_DISRUPTOR
                    normalized[PersonalityTrait.CREATIVITY] ?: 0 > 0.6 ->
                        PersonalitySubcategory.MAVERICK_WILD_CARD
                    normalized[PersonalityTrait.CURIOSITY] ?: 0 > 0.5 ->
                        PersonalitySubcategory.MAVERICK_RISK_TAKER
                    else -> PersonalitySubcategory.MAVERICK_REBEL
                }
            }
        }
    }

    /**
     * Normalize trait scores to 0-1 range for comparison
     */
    private fun normalizeScores(traitScores: Map<PersonalityTrait, Int>): Map<PersonalityTrait, Double> {
        val minScore = traitScores.values.minOrNull() ?: 0
        val maxScore = traitScores.values.maxOrNull() ?: 1
        val range = maxScore - minScore
        if (range == 0) return traitScores.mapValues { 0.5 }

        return traitScores.mapValues { (_, value) ->
            ((value - minScore).toDouble() / range)
        }
    }

    /**
     * Generate detailed explanation with strengths and recommendations
     */
    private fun generateExplanation(
        category: PersonalityCategory,
        subcategory: PersonalitySubcategory,
        traitScores: Map<PersonalityTrait, Int>
    ): PersonalityExplanation {
        val topTraits = traitScores.entries.sortedByDescending { it.value }
            .take(3).map { it.key }

        val strengths = generateStrengths(category, subcategory)
        val travelStyle = generateTravelStyle(category, subcategory)
        val activities = generateActivityRecommendations(category, subcategory)

        return PersonalityExplanation(
            traits = topTraits,
            strengths = strengths,
            travelStyle = travelStyle,
            recommendedActivities = activities
        )
    }

    private fun generateStrengths(
        category: PersonalityCategory,
        subcategory: PersonalitySubcategory
    ): List<String> {
        return when (subcategory) {
            PersonalitySubcategory.EXPLORER_TRAILBLAZER -> listOf(
                "Fearless in pursuing new experiences",
                "Inspires others to be adventurous",
                "Thrives in unpredictable situations"
            )
            PersonalitySubcategory.EXPLORER_SCHOLAR -> listOf(
                "Deep understanding of new cultures",
                "Knowledge-driven decision making",
                "Passionate learner"
            )
            PersonalitySubcategory.EXPLORER_THRILL_SEEKER -> listOf(
                "Seeks adrenaline and excitement",
                "Confident in challenging activities",
                "Creates unforgettable memories"
            )
            PersonalitySubcategory.EXPLORER_NATURE_LOVER -> listOf(
                "Appreciates natural beauty",
                "Sustainable and mindful travel",
                "Finds peace in exploration"
            )

            PersonalitySubcategory.COLLABORATOR_LEADER -> listOf(
                "Takes initiative in group settings",
                "Motivates and inspires teams",
                "Clear vision and communication"
            )
            PersonalitySubcategory.COLLABORATOR_NETWORKER -> listOf(
                "Builds meaningful connections",
                "Natural social butterfly",
                "Expands your social circle"
            )
            PersonalitySubcategory.COLLABORATOR_MEDIATOR -> listOf(
                "Brings harmony to disagreements",
                "Understands multiple perspectives",
                "Creates inclusive environments"
            )
            PersonalitySubcategory.COLLABORATOR_ORGANIZER -> listOf(
                "Plans group activities flawlessly",
                "Ensures everyone feels included",
                "Details and logistics expert"
            )

            PersonalitySubcategory.CREATOR_ARTIST -> listOf(
                "Expresses ideas creatively",
                "Unique perspective on experiences",
                "Inspiring and imaginative"
            )
            PersonalitySubcategory.CREATOR_STORYTELLER -> listOf(
                "Crafts compelling narratives",
                "Remembers and shares experiences",
                "Creates emotional connections"
            )
            PersonalitySubcategory.CREATOR_INNOVATOR -> listOf(
                "Pushes creative boundaries",
                "Finds novel solutions",
                "Challenges conventional thinking"
            )
            PersonalitySubcategory.CREATOR_CURATOR -> listOf(
                "Curates meaningful experiences",
                "Aesthetic eye for beauty",
                "Brings culture to life"
            )

            PersonalitySubcategory.STRATEGIST_PLANNER -> listOf(
                "Meticulous trip planning",
                "Nothing falls through the cracks",
                "Maximizes every moment"
            )
            PersonalitySubcategory.STRATEGIST_ANALYST -> listOf(
                "Data-driven decisions",
                "Researches thoroughly",
                "Minimizes risks and surprises"
            )
            PersonalitySubcategory.STRATEGIST_ARCHITECT -> listOf(
                "Builds sustainable systems",
                "Thinks long-term",
                "Creates frameworks for success"
            )
            PersonalitySubcategory.STRATEGIST_VISIONARY -> listOf(
                "Sees big picture possibilities",
                "Inspires ambitious goals",
                "Thinks beyond the present"
            )

            PersonalitySubcategory.HARMONIZER_EMPATH -> listOf(
                "Emotionally aware and sensitive",
                "Understands others' feelings",
                "Creates safe, comfortable spaces"
            )
            PersonalitySubcategory.HARMONIZER_PEACEMAKER -> listOf(
                "Resolves conflicts gracefully",
                "Brings opposing sides together",
                "Promotes understanding"
            )
            PersonalitySubcategory.HARMONIZER_SUPPORTER -> listOf(
                "Supports friends unconditionally",
                "Puts others' needs first",
                "Loyal and dependable"
            )
            PersonalitySubcategory.HARMONIZER_CONNECTOR -> listOf(
                "Builds strong communities",
                "Fosters deep relationships",
                "Creates sense of belonging"
            )

            PersonalitySubcategory.MAVERICK_REBEL -> listOf(
                "Challenges the status quo",
                "Breaks traditional rules",
                "Liberating and unconventional"
            )
            PersonalitySubcategory.MAVERICK_RISK_TAKER -> listOf(
                "Takes calculated risks",
                "Seizes unexpected opportunities",
                "Thrives in uncertainty"
            )
            PersonalitySubcategory.MAVERICK_WILD_CARD -> listOf(
                "Unpredictable and exciting",
                "Keeps life interesting",
                "Surprises and delights"
            )
            PersonalitySubcategory.MAVERICK_DISRUPTOR -> listOf(
                "Changes the game",
                "Leads unconventional movements",
                "Transforms experiences"
            )
        }
    }

    private fun generateTravelStyle(
        category: PersonalityCategory,
        subcategory: PersonalitySubcategory
    ): String {
        return when (subcategory) {
            PersonalitySubcategory.EXPLORER_TRAILBLAZER ->
                "Off-the-beaten-path explorer who loves discovering hidden gems and untouched destinations"
            PersonalitySubcategory.EXPLORER_SCHOLAR ->
                "Cultural deep-diver who immerses in history, traditions, and knowledge of each destination"
            PersonalitySubcategory.EXPLORER_THRILL_SEEKER ->
                "Adventure seeker pursuing extreme activities, safaris, mountain expeditions"
            PersonalitySubcategory.EXPLORER_NATURE_LOVER ->
                "Nature enthusiast who seeks national parks, wildlife, and outdoor immersion"

            PersonalitySubcategory.COLLABORATOR_LEADER ->
                "Group organizer who plans team adventures and ensures everyone has a memorable time"
            PersonalitySubcategory.COLLABORATOR_NETWORKER ->
                "Social traveler who connects with locals and other travelers, building friendships"
            PersonalitySubcategory.COLLABORATOR_MEDIATOR ->
                "Harmonious travel companion who keeps the group balanced and happy"
            PersonalitySubcategory.COLLABORATOR_ORGANIZER ->
                "Detailed planner who coordinates logistics while keeping group dynamics smooth"

            PersonalitySubcategory.CREATOR_ARTIST ->
                "Artistic explorer seeking inspiration, visiting galleries, museums, creative spaces"
            PersonalitySubcategory.CREATOR_STORYTELLER ->
                "Narrative-focused traveler who experiences destinations through stories and perspectives"
            PersonalitySubcategory.CREATOR_INNOVATOR ->
                "Experimental traveler pushing creative boundaries and unconventional experiences"
            PersonalitySubcategory.CREATOR_CURATOR ->
                "Curated experience seeker finding unique, aesthetic, and culturally rich activities"

            PersonalitySubcategory.STRATEGIST_PLANNER ->
                "Detailed itinerary planner with every moment scheduled for maximum efficiency"
            PersonalitySubcategory.STRATEGIST_ANALYST ->
                "Research-driven traveler who analyzes travel guides, reviews, and optimal routes"
            PersonalitySubcategory.STRATEGIST_ARCHITECT ->
                "Long-term planner building sustainable travel goals and itinerary frameworks"
            PersonalitySubcategory.STRATEGIST_VISIONARY ->
                "Big-picture thinker exploring destinations as part of larger personal journey"

            PersonalitySubcategory.HARMONIZER_EMPATH ->
                "Emotionally attuned traveler connecting with people and places on deeper level"
            PersonalitySubcategory.HARMONIZER_PEACEMAKER ->
                "Group harmonizer resolving conflicts and ensuring everyone feels valued"
            PersonalitySubcategory.HARMONIZER_SUPPORTER ->
                "Supportive companion who adjusts plans for group comfort and everyone's wellbeing"
            PersonalitySubcategory.HARMONIZER_CONNECTOR ->
                "Community-builder creating bonds and shared memories with travel companions"

            PersonalitySubcategory.MAVERICK_REBEL ->
                "Unconventional traveler rejecting tourist traps for authentic, raw experiences"
            PersonalitySubcategory.MAVERICK_RISK_TAKER ->
                "Bold adventurer taking spontaneous detours and embracing travel's uncertainties"
            PersonalitySubcategory.MAVERICK_WILD_CARD ->
                "Unpredictable traveler keeping journey fresh with unexpected twists and diversions"
            PersonalitySubcategory.MAVERICK_DISRUPTOR ->
                "Game-changing traveler transforming traditional travel into innovative experiences"
        }
    }

    private fun generateActivityRecommendations(
        category: PersonalityCategory,
        subcategory: PersonalitySubcategory
    ): List<String> {
        return when (subcategory) {
            PersonalitySubcategory.EXPLORER_TRAILBLAZER -> listOf(
                "Backpacking in unexplored regions",
                "Community homestays",
                "Local market explorations",
                "Hidden waterfall hiking"
            )
            PersonalitySubcategory.EXPLORER_SCHOLAR -> listOf(
                "Museum and cultural center tours",
                "Academic travel programs",
                "Archaeology and historical sites",
                "Language immersion courses"
            )
            PersonalitySubcategory.EXPLORER_THRILL_SEEKER -> listOf(
                "Rock climbing and mountaineering",
                "Skydiving and paragliding",
                "Scuba diving expeditions",
                "Safari and wildlife encounters"
            )
            PersonalitySubcategory.EXPLORER_NATURE_LOVER -> listOf(
                "National park tours",
                "Bird watching expeditions",
                "Forest hiking and camping",
                "Sustainable eco-tourism"
            )

            PersonalitySubcategory.COLLABORATOR_LEADER -> listOf(
                "Group adventure tours",
                "Team-building travel experiences",
                "Multi-day group expeditions",
                "Volunteer travel projects"
            )
            PersonalitySubcategory.COLLABORATOR_NETWORKER -> listOf(
                "Networking events and meetups",
                "Social group tours",
                "Hostel experiences",
                "Festival and celebration events"
            )
            PersonalitySubcategory.COLLABORATOR_MEDIATOR -> listOf(
                "Peaceful retreat centers",
                "Group yoga and wellness retreats",
                "Community bonding activities",
                "Harmony-focused workshops"
            )
            PersonalitySubcategory.COLLABORATOR_ORGANIZER -> listOf(
                "Luxury group tours",
                "All-inclusive organized trips",
                "Structured adventure packages",
                "Group activity coordination"
            )

            PersonalitySubcategory.CREATOR_ARTIST -> listOf(
                "Art galleries and exhibitions",
                "Painting and pottery classes",
                "Street art and mural tours",
                "Creative workshops"
            )
            PersonalitySubcategory.CREATOR_STORYTELLER -> listOf(
                "Documentary film tours",
                "Storytelling festivals",
                "Literary landmark visits",
                "Historical narrative tours"
            )
            PersonalitySubcategory.CREATOR_INNOVATOR -> listOf(
                "Experimental art installations",
                "Innovative pop-up experiences",
                "Unconventional gallery events",
                "Future-focused tech museums"
            )
            PersonalitySubcategory.CREATOR_CURATOR -> listOf(
                "Curated city experiences",
                "Designer home tours",
                "Exclusive cultural events",
                "Luxury art fair attendance"
            )

            PersonalitySubcategory.STRATEGIST_PLANNER -> listOf(
                "Detailed planning retreat",
                "Self-improvement courses",
                "Goal-setting workshops",
                "Structured educational tours"
            )
            PersonalitySubcategory.STRATEGIST_ANALYST -> listOf(
                "Data-driven travel experiences",
                "Research-based cultural tours",
                "Analytics-informed activities",
                "Fact-finding expeditions"
            )
            PersonalitySubcategory.STRATEGIST_ARCHITECT -> listOf(
                "Urban planning tours",
                "Architectural landmark visits",
                "System-design workshops",
                "Long-term vision planning"
            )
            PersonalitySubcategory.STRATEGIST_VISIONARY -> listOf(
                "Future-focused tech experiences",
                "Thought leadership conferences",
                "Vision quest retreats",
                "Inspirational landmark visits"
            )

            PersonalitySubcategory.HARMONIZER_EMPATH -> listOf(
                "Meditation and mindfulness retreats",
                "Emotional wellness programs",
                "Community service activities",
                "Sacred and spiritual sites"
            )
            PersonalitySubcategory.HARMONIZER_PEACEMAKER -> listOf(
                "Conflict resolution workshops",
                "Diversity and inclusion programs",
                "Healing retreat centers",
                "Community reconciliation events"
            )
            PersonalitySubcategory.HARMONIZER_SUPPORTER -> listOf(
                "Charity travel programs",
                "Mentorship travel groups",
                "Community care initiatives",
                "Supportive retreat experiences"
            )
            PersonalitySubcategory.HARMONIZER_CONNECTOR -> listOf(
                "Community building events",
                "Social responsibility programs",
                "Connection-focused retreats",
                "Relationship strengthening trips"
            )

            PersonalitySubcategory.MAVERICK_REBEL -> listOf(
                "Counter-culture tours",
                "Underground art scenes",
                "Activist travel programs",
                "Non-conventional experiences"
            )
            PersonalitySubcategory.MAVERICK_RISK_TAKER -> listOf(
                "Last-minute adventure trips",
                "Extreme sport opportunities",
                "Spontaneous road trips",
                "Unexpected opportunity pursuits"
            )
            PersonalitySubcategory.MAVERICK_WILD_CARD -> listOf(
                "Mystery travel box experiences",
                "Spontaneous group adventures",
                "Surprise destination trips",
                "Unpredictable event participation"
            )
            PersonalitySubcategory.MAVERICK_DISRUPTOR -> listOf(
                "Startup and innovation hubs",
                "Revolutionary experience events",
                "Change-making initiatives",
                "Transformative movement participation"
            )
        }
    }
}

data class PersonalityResult(
    val category: PersonalityCategory,
    val subcategory: PersonalitySubcategory,
    val traitScores: Map<PersonalityTrait, Int>,
    val description: String,
    val subdescription: String,
    val traits: List<PersonalityTrait>,
    val strengths: List<String>,
    val travelStyle: String,
    val recommendedActivities: List<String>
)

data class PersonalityExplanation(
    val traits: List<PersonalityTrait>,
    val strengths: List<String>,
    val travelStyle: String,
    val recommendedActivities: List<String>
)

fun getCategoryDescription(category: PersonalityCategory): String = when (category) {
    PersonalityCategory.EXPLORER -> "The Explorer"
    PersonalityCategory.COLLABORATOR -> "The Collaborator"
    PersonalityCategory.CREATOR -> "The Creator"
    PersonalityCategory.STRATEGIST -> "The Strategist"
    PersonalityCategory.HARMONIZER -> "The Harmonizer"
    PersonalityCategory.MAVERICK -> "The Maverick"
}

fun getSubcategoryDescription(subcategory: PersonalitySubcategory): String = when (subcategory) {
    PersonalitySubcategory.EXPLORER_TRAILBLAZER -> "The Trailblazer"
    PersonalitySubcategory.EXPLORER_SCHOLAR -> "The Scholar"
    PersonalitySubcategory.EXPLORER_THRILL_SEEKER -> "The Thrill Seeker"
    PersonalitySubcategory.EXPLORER_NATURE_LOVER -> "The Nature Lover"

    PersonalitySubcategory.COLLABORATOR_LEADER -> "The Leader"
    PersonalitySubcategory.COLLABORATOR_NETWORKER -> "The Networker"
    PersonalitySubcategory.COLLABORATOR_MEDIATOR -> "The Mediator"
    PersonalitySubcategory.COLLABORATOR_ORGANIZER -> "The Organizer"

    PersonalitySubcategory.CREATOR_ARTIST -> "The Artist"
    PersonalitySubcategory.CREATOR_STORYTELLER -> "The Storyteller"
    PersonalitySubcategory.CREATOR_INNOVATOR -> "The Innovator"
    PersonalitySubcategory.CREATOR_CURATOR -> "The Curator"

    PersonalitySubcategory.STRATEGIST_PLANNER -> "The Planner"
    PersonalitySubcategory.STRATEGIST_ANALYST -> "The Analyst"
    PersonalitySubcategory.STRATEGIST_ARCHITECT -> "The Architect"
    PersonalitySubcategory.STRATEGIST_VISIONARY -> "The Visionary"

    PersonalitySubcategory.HARMONIZER_EMPATH -> "The Empath"
    PersonalitySubcategory.HARMONIZER_PEACEMAKER -> "The Peacemaker"
    PersonalitySubcategory.HARMONIZER_SUPPORTER -> "The Supporter"
    PersonalitySubcategory.HARMONIZER_CONNECTOR -> "The Connector"

    PersonalitySubcategory.MAVERICK_REBEL -> "The Rebel"
    PersonalitySubcategory.MAVERICK_RISK_TAKER -> "The Risk Taker"
    PersonalitySubcategory.MAVERICK_WILD_CARD -> "The Wild Card"
    PersonalitySubcategory.MAVERICK_DISRUPTOR -> "The Disruptor"
}
