package com.itinerary.common.quiz

import kotlinx.serialization.Serializable

/**
 * Question data for the personality quiz
 */
data class QuizQuestion(
    val id: Int,
    val question: String,
    val category: QuestionCategory,
    val options: List<QuizOption>
)

data class QuizOption(
    val id: Int,
    val text: String,
    val traits: Map<PersonalityTrait, Int> // Trait -> score contribution
)

enum class QuestionCategory {
    CHARACTER,
    FOOD,
    EVENTS,
    EXPLORATION,
    TRAVEL_STYLE,
    SOCIAL_PREFERENCE
}

/**
 * Core personality traits used in categorization
 */
enum class PersonalityTrait {
    ADVENTUROUS,      // Explores new things vs comfort zone
    SOCIAL,           // Enjoys group activities vs solo
    CREATIVE,         // Artistic expression vs practical
    LEADERSHIP,       // Takes charge vs follows
    SPONTANEITY,      // Impromptu vs planned
    OPENNESS,         // New experiences vs familiarity
    COLLABORATIVE,    // Team player vs independent
    CURIOSITY         // Seeks knowledge vs enjoys surface level
}

/**
 * Main personality categories (6 groups)
 */
enum class PersonalityCategory {
    EXPLORER,        // High adventurousness & openness
    COLLABORATOR,    // High social & leadership
    CREATOR,         // High creativity & openness
    STRATEGIST,      // High planning & leadership
    HARMONIZER,      // High social & collaborative
    MAVERICK         // High spontaneity & adventurousness
}

/**
 * Personality subcategories (4 per main category)
 */
enum class PersonalitySubcategory {
    // Explorer subcategories
    EXPLORER_TRAILBLAZER,    // Fearless explorer
    EXPLORER_SCHOLAR,        // Knowledge-seeking explorer
    EXPLORER_THRILL_SEEKER,  // Adventure for excitement
    EXPLORER_NATURE_LOVER,   // Outdoor explorer

    // Collaborator subcategories
    COLLABORATOR_LEADER,     // Takes charge in groups
    COLLABORATOR_NETWORKER,  // Builds connections
    COLLABORATOR_MEDIATOR,   // Brings harmony
    COLLABORATOR_ORGANIZER,  // Plans group activities

    // Creator subcategories
    CREATOR_ARTIST,          // Visual/expressive
    CREATOR_STORYTELLER,     // Narrative-focused
    CREATOR_INNOVATOR,       // Pushes boundaries
    CREATOR_CURATOR,         // Curates experiences

    // Strategist subcategories
    STRATEGIST_PLANNER,      // Detailed planning
    STRATEGIST_ANALYST,      // Data-driven decisions
    STRATEGIST_ARCHITECT,    // Builds systems
    STRATEGIST_VISIONARY,    // Big picture thinker

    // Harmonizer subcategories
    HARMONIZER_EMPATH,       // Emotionally aware
    HARMONIZER_PEACEMAKER,   // Resolves conflict
    HARMONIZER_SUPPORTER,    // Helps others
    HARMONIZER_CONNECTOR,    // Builds community

    // Maverick subcategories
    MAVERICK_REBEL,          // Challenges norms
    MAVERICK_RISK_TAKER,     // Bold decisions
    MAVERICK_WILD_CARD,      // Unpredictable
    MAVERICK_DISRUPTOR       // Changes the game
}

/**
 * Quiz question bank - 12 curated questions
 */
object PersonalityQuizBank {
    val questions: List<QuizQuestion> = listOf(
        // Question 1: Character - Decision Making
        QuizQuestion(
            id = 1,
            question = "When faced with an important life decision, you tend to:",
            category = QuestionCategory.CHARACTER,
            options = listOf(
                QuizOption(1, "Trust your gut feeling and act immediately", mapOf(
                    PersonalityTrait.SPONTANEITY to 3,
                    PersonalityTrait.ADVENTUROUS to 2
                )),
                QuizOption(2, "Take time to research and analyze all options", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.OPENNESS to 1
                )),
                QuizOption(3, "Consult with people you trust before deciding", mapOf(
                    PersonalityTrait.COLLABORATIVE to 3,
                    PersonalityTrait.SOCIAL to 2
                )),
                QuizOption(4, "Create a detailed plan and follow it step by step", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.CURIOUS to 1
                ))
            )
        ),

        // Question 2: Food - Dining Preferences
        QuizQuestion(
            id = 2,
            question = "Your ideal dining experience is:",
            category = QuestionCategory.FOOD,
            options = listOf(
                QuizOption(1, "Trying an exotic cuisine you've never experienced before", mapOf(
                    PersonalityTrait.ADVENTUROUS to 3,
                    PersonalityTrait.OPENNESS to 3,
                    PersonalityTrait.CURIOSITY to 2
                )),
                QuizOption(2, "A carefully curated fine dining experience at a renowned restaurant", mapOf(
                    PersonalityTrait.CREATIVITY to 2,
                    PersonalityTrait.LEADERSHIP to 1
                )),
                QuizOption(3, "Sharing plates with friends at a casual, lively venue", mapOf(
                    PersonalityTrait.SOCIAL to 3,
                    PersonalityTrait.COLLABORATIVE to 2
                )),
                QuizOption(4, "Your favorite restaurant where you know the menu by heart", mapOf(
                    PersonalityTrait.OPENNESS to -1,
                    PersonalityTrait.ADVENTUROUS to -1
                ))
            )
        ),

        // Question 3: Events - Social Gatherings
        QuizQuestion(
            id = 3,
            question = "At a social event, you're most likely to:",
            category = QuestionCategory.EVENTS,
            options = listOf(
                QuizOption(1, "Be the person organizing or leading activities", mapOf(
                    PersonalityTrait.LEADERSHIP to 3,
                    PersonalityTrait.COLLABORATIVE to 1
                )),
                QuizOption(2, "Float between different groups, making new connections", mapOf(
                    PersonalityTrait.SOCIAL to 3,
                    PersonalityTrait.SPONTANEITY to 2
                )),
                QuizOption(3, "Engage deeply with a few close friends", mapOf(
                    PersonalityTrait.COLLABORATIVE to 2,
                    PersonalityTrait.SOCIAL to 1
                )),
                QuizOption(4, "Find a quiet corner to observe and listen", mapOf(
                    PersonalityTrait.CREATIVITY to 2,
                    PersonalityTrait.CURIOSITY to 1
                ))
            )
        ),

        // Question 4: Exploration - Travel Style
        QuizQuestion(
            id = 4,
            question = "When traveling to a new place, you prefer to:",
            category = QuestionCategory.EXPLORATION,
            options = listOf(
                QuizOption(1, "Wander off the beaten path and stumble upon hidden gems", mapOf(
                    PersonalityTrait.ADVENTUROUS to 3,
                    PersonalityTrait.SPONTANEITY to 2,
                    PersonalityTrait.OPENNESS to 2
                )),
                QuizOption(2, "Follow a well-researched itinerary with planned activities", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.ADVENTUROUS to -1
                )),
                QuizOption(3, "Go with a group and share experiences together", mapOf(
                    PersonalityTrait.SOCIAL to 2,
                    PersonalityTrait.COLLABORATIVE to 2
                )),
                QuizOption(4, "Visit culturally significant sites and learn about history", mapOf(
                    PersonalityTrait.CURIOSITY to 3,
                    PersonalityTrait.OPENNESS to 1
                ))
            )
        ),

        // Question 5: Character - Conflict Resolution
        QuizQuestion(
            id = 5,
            question = "In a disagreement with others, you typically:",
            category = QuestionCategory.CHARACTER,
            options = listOf(
                QuizOption(1, "Stand firm on your beliefs and defend your position", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.SPONTANEITY to 1
                )),
                QuizOption(2, "Try to understand all perspectives and find common ground", mapOf(
                    PersonalityTrait.COLLABORATIVE to 3,
                    PersonalityTrait.SOCIAL to 1
                )),
                QuizOption(3, "Take time to reflect and craft a thoughtful response", mapOf(
                    PersonalityTrait.CREATIVITY to 2,
                    PersonalityTrait.CURIOSITY to 1
                )),
                QuizOption(4, "Avoid conflict and hope it resolves on its own", mapOf(
                    PersonalityTrait.SPONTANEITY to -1,
                    PersonalityTrait.LEADERSHIP to -1
                ))
            )
        ),

        // Question 6: Food - Food Adventure
        QuizQuestion(
            id = 6,
            question = "When it comes to trying new foods, you:",
            category = QuestionCategory.FOOD,
            options = listOf(
                QuizOption(1, "Will try almost anything at least once", mapOf(
                    PersonalityTrait.ADVENTUROUS to 3,
                    PersonalityTrait.OPENNESS to 2
                )),
                QuizOption(2, "Research the ingredients and preparation before trying", mapOf(
                    PersonalityTrait.CURIOSITY to 2,
                    PersonalityTrait.LEADERSHIP to 1
                )),
                QuizOption(3, "Only try new foods if friends recommend them first", mapOf(
                    PersonalityTrait.SOCIAL to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                )),
                QuizOption(4, "Stick to familiar flavors you know you enjoy", mapOf(
                    PersonalityTrait.OPENNESS to -2,
                    PersonalityTrait.ADVENTUROUS to -2
                ))
            )
        ),

        // Question 7: Events - Party Type Preference
        QuizQuestion(
            id = 7,
            question = "Your ideal event would be:",
            category =  .EVENTS,
            options = listOf(
                QuizOption(1, "A spontaneous adventure or unexpected surprise gathering", mapOf(
                    PersonalityTrait.SPONTANEITY to 3,
                    PersonalityTrait.ADVENTUROUS to 2
                )),
                QuizOption(2, "A themed party where attendees share creative expressions", mapOf(
                    PersonalityTrait.CREATIVITY to 3,
                    PersonalityTrait.OPENNESS to 1
                )),
                QuizOption(3, "A well-organized event with clear agenda and activities", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                )),
                QuizOption(4, "An intimate gathering with meaningful conversations", mapOf(
                    PersonalityTrait.CURIOSITY to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                ))
            )
        ),

        // Question 8: Exploration - Activity Comfort Zone
        QuizQuestion(
            id = 8,
            question = "When considering a new activity or hobby, you:",
            category = QuestionCategory.EXPLORATION,
            options = listOf(
                QuizOption(1, "Jump in immediately without much planning", mapOf(
                    PersonalityTrait.SPONTANEITY to 3,
                    PersonalityTrait.ADVENTUROUS to 2
                )),
                QuizOption(2, "Research extensively to understand before committing", mapOf(
                    PersonalityTrait.CURIOSITY to 3,
                    PersonalityTrait.OPENNESS to 1
                )),
                QuizOption(3, "Find a group or friend to learn it together with", mapOf(
                    PersonalityTrait.SOCIAL to 2,
                    PersonalityTrait.COLLABORATIVE to 2
                )),
                QuizOption(4, "Only try it if it fits into your established routine", mapOf(
                    PersonalityTrait.OPENNESS to -1,
                    PersonalityTrait.SPONTANEITY to -2
                ))
            )
        ),

        // Question 9: Character - Leadership Role
        QuizQuestion(
            id = 9,
            question = "In a group project or team setting, you naturally:",
            category = QuestionCategory.CHARACTER,
            options = listOf(
                QuizOption(1, "Take charge and drive the project forward", mapOf(
                    PersonalityTrait.LEADERSHIP to 3,
                    PersonalityTrait.SPONTANEITY to 1
                )),
                QuizOption(2, "Support team members and ensure everyone is heard", mapOf(
                    PersonalityTrait.COLLABORATIVE to 3,
                    PersonalityTrait.SOCIAL to 2
                )),
                QuizOption(3, "Contribute creative ideas and innovative solutions", mapOf(
                    PersonalityTrait.CREATIVITY to 3,
                    PersonalityTrait.OPENNESS to 1
                )),
                QuizOption(4, "Execute tasks with precision and attention to detail", mapOf(
                    PersonalityTrait.LEADERSHIP to 1,
                    PersonalityTrait.SPONTANEITY to -2
                ))
            )
        ),

        // Question 10: Exploration - Spontaneous Plans
        QuizQuestion(
            id = 10,
            question = "A friend unexpectedly invites you to an impromptu weekend getaway, you:",
            category = QuestionCategory.EXPLORATION,
            options = listOf(
                QuizOption(1, "Say yes immediately and start packing", mapOf(
                    PersonalityTrait.SPONTANEITY to 3,
                    PersonalityTrait.ADVENTUROUS to 2,
                    PersonalityTrait.OPENNESS to 2
                )),
                QuizOption(2, "Ask them to detail the plan before deciding", mapOf(
                    PersonalityTrait.LEADERSHIP to 1,
                    PersonalityTrait.CURIOSITY to 1
                )),
                QuizOption(3, "Go only if multiple friends are going", mapOf(
                    PersonalityTrait.SOCIAL to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                )),
                QuizOption(4, "Politely decline - you prefer planned vacations", mapOf(
                    PersonalityTrait.SPONTANEITY to -3,
                    PersonalityTrait.ADVENTUROUS to -1
                ))
            )
        ),

        // Question 11: Travel & Character - Problem Solving
        QuizQuestion(
            id = 11,
            question = "When something goes wrong during a trip or event, you:",
            category = QuestionCategory.TRAVEL_STYLE,
            options = listOf(
                QuizOption(1, "Improvise creatively and turn it into a new adventure", mapOf(
                    PersonalityTrait.CREATIVITY to 2,
                    PersonalityTrait.SPONTANEITY to 2,
                    PersonalityTrait.ADVENTUROUS to 1
                )),
                QuizOption(2, "Quickly assess and take decisive action to fix it", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.SPONTANEITY to 1
                )),
                QuizOption(3, "Consult with others and find a collaborative solution", mapOf(
                    PersonalityTrait.COLLABORATIVE to 2,
                    PersonalityTrait.SOCIAL to 1
                )),
                QuizOption(4, "Analyze the situation carefully before taking steps", mapOf(
                    PersonalityTrait.CURIOSITY to 2,
                    PersonalityTrait.LEADERSHIP to 1
                ))
            )
        ),

        // Question 12: Social & Character - Preference in Company
        QuizQuestion(
            id = 12,
            question = "Your ideal travel or outing companion is someone who is:",
            category = QuestionCategory.SOCIAL_PREFERENCE,
            options = listOf(
                QuizOption(1, "Equally adventurous and willing to try anything", mapOf(
                    PersonalityTrait.ADVENTUROUS to 2,
                    PersonalityTrait.SPONTANEITY to 1,
                    PersonalityTrait.OPENNESS to 1
                )),
                QuizOption(2, "Organized and ensures everything runs smoothly", mapOf(
                    PersonalityTrait.LEADERSHIP to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                )),
                QuizOption(3, "Fun and brings out your social side", mapOf(
                    PersonalityTrait.SOCIAL to 3,
                    PersonalityTrait.SPONTANEITY to 1
                )),
                QuizOption(4, "Thoughtful and engages in meaningful conversations", mapOf(
                    PersonalityTrait.CURIOSITY to 2,
                    PersonalityTrait.COLLABORATIVE to 1
                ))
            )
        )
    )
}
