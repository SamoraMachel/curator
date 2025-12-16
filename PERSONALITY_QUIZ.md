# Personality Quiz System

## Overview

The Curator application includes a comprehensive personality quiz system designed to categorize users into 6 main personality types with 4 subcategories each. This helps users discover their travel style and get personalized activity recommendations.

## Personality Categories

### The 6 Main Categories

1. **The Explorer** - High adventurousness & openness to new experiences
   - The Trailblazer - Fearless explorer discovering hidden gems
   - The Scholar - Knowledge-seeking cultural explorer
   - The Thrill Seeker - Adventure for excitement and adrenaline
   - The Nature Lover - Outdoor and environmental explorer

2. **The Collaborator** - High social engagement & collaborative nature
   - The Leader - Takes charge and motivates groups
   - The Networker - Builds meaningful connections
   - The Mediator - Brings harmony and understanding
   - The Organizer - Plans group activities flawlessly

3. **The Creator** - High creativity & openness to expression
   - The Artist - Expresses ideas creatively
   - The Storyteller - Crafts compelling narratives
   - The Innovator - Pushes creative boundaries
   - The Curator - Curates meaningful experiences

4. **The Strategist** - High leadership & planning, low spontaneity
   - The Planner - Meticulous itinerary planning
   - The Analyst - Data-driven decision maker
   - The Architect - Builds sustainable systems
   - The Visionary - Big picture thinker

5. **The Harmonizer** - High collaborative & supportive, low adventurousness
   - The Empath - Emotionally aware and sensitive
   - The Peacemaker - Resolves conflicts gracefully
   - The Supporter - Supports others unconditionally
   - The Connector - Builds strong communities

6. **The Maverick** - High spontaneity & adventurousness
   - The Rebel - Challenges the status quo
   - The Risk Taker - Takes calculated risks
   - The Wild Card - Unpredictable and exciting
   - The Disruptor - Changes the game

## Personality Traits

The quiz measures 8 core personality traits:

- **ADVENTUROUS** - Explores new things vs comfort zone preference
- **SOCIAL** - Enjoys group activities vs solo preference
- **CREATIVE** - Artistic expression vs practical approach
- **LEADERSHIP** - Takes charge vs follows others
- **SPONTANEITY** - Impromptu vs planned activities
- **OPENNESS** - Seeks new experiences vs familiarity
- **COLLABORATIVE** - Team player vs independent worker
- **CURIOSITY** - Seeks knowledge vs surface level engagement

## Quiz Structure

### 12 Questions covering:
- **CHARACTER (3)** - Decision making, conflict resolution, leadership
- **FOOD (2)** - Dining preferences, food adventure
- **EVENTS (2)** - Social gatherings, party preferences
- **EXPLORATION (3)** - Travel style, activity comfort zone, spontaneity
- **TRAVEL_STYLE (1)** - Problem solving
- **SOCIAL_PREFERENCE (1)** - Companion preferences

### 4 Options per Question
Each option contributes different trait scores, allowing for nuanced personality assessment.

## API Endpoints

### Get All Quiz Questions
```
GET /quiz
```
Returns all 12 personality quiz questions with options.

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "question": "When faced with an important life decision, you tend to:",
      "category": "CHARACTER",
      "options": [
        {
          "id": 1,
          "text": "Trust your gut feeling and act immediately"
        },
        ...
      ]
    }
  ]
}
```

### Get Specific Question
```
GET /quiz/{id}
```
Returns a single quiz question by ID.

### Submit Quiz and Calculate Personality
```
POST /quiz/submit
```
Submit all quiz answers to calculate the user's personality type.

**Request Body:**
```json
{
  "user_id": "user123",
  "answers": [
    {
      "question_id": 1,
      "option_id": 2
    },
    {
      "question_id": 2,
      "option_id": 1
    }
    ...
  ]
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "personality_category": "EXPLORER",
    "personality_subcategory": "EXPLORER_SCHOLAR",
    "category_description": "The Explorer",
    "subcategory_description": "The Scholar",
    "description": "You are The Scholar - Cultural deep-diver...",
    "traits": ["ADVENTUROUS", "CURIOSITY", "OPENNESS"],
    "strengths": [
      "Deep understanding of new cultures",
      "Knowledge-driven decision making",
      "Passionate learner"
    ],
    "travel_style": "Cultural deep-diver who immerses in history...",
    "recommended_activities": [
      "Museum and cultural center tours",
      "Academic travel programs",
      "Archaeology and historical sites"
    ],
    "trait_scores": {
      "ADVENTUROUS": 15,
      "CURIOSITY": 18,
      "SOCIAL": 8,
      ...
    }
  }
}
```

### Get Quiz Progress
```
GET /quiz/progress?answered=5
```
Get progress information on quiz completion.

**Response:**
```json
{
  "success": true,
  "data": {
    "total_questions": 12,
    "answered_questions": 5,
    "remaining_questions": 7,
    "completion_percentage": 42
  }
}
```

## Algorithm Details

### Scoring Mechanism
1. Each question has 4 options
2. Each option contributes specific trait scores (positive or negative)
3. Scores accumulate across all 12 questions
4. Trait scores are normalized to 0-1 range for comparison

### Category Determination Logic
The algorithm uses trait thresholds to determine main category:
- **EXPLORER**: High adventurousness (>0.6) & openness (>0.5)
- **COLLABORATOR**: High social (>0.6) & collaborative (>0.6)
- **CREATOR**: High creativity (>0.6) & openness (>0.5)
- **STRATEGIST**: High leadership (>0.6) & low spontaneity (<0.4)
- **HARMONIZER**: High collaborative (>0.6) & low adventurousness (<0.4)
- **MAVERICK**: High spontaneity (>0.6) & adventurousness (>0.5)

### Subcategory Determination
Within each main category, subcategories are determined by secondary trait dominance:
- Compare remaining traits in order of strength
- Apply specific thresholds based on category context
- Select subcategory matching the secondary trait profile

## Sample Questions

**Question 1: Character - Decision Making**
- "When faced with an important life decision, you tend to:"
  - Trust your gut (SPONTANEITY+3, ADVENTUROUS+2)
  - Research options (LEADERSHIP+2, OPENNESS+1)
  - Consult others (COLLABORATIVE+3, SOCIAL+2)
  - Follow a plan (LEADERSHIP+2)

**Question 4: Exploration - Travel Style**
- "When traveling to a new place, you prefer to:"
  - Off the beaten path (ADVENTUROUS+3, SPONTANEITY+2, OPENNESS+2)
  - Planned itinerary (LEADERSHIP+2, ADVENTUROUS-1)
  - Travel with group (SOCIAL+2, COLLABORATIVE+2)
  - Visit cultural sites (CURIOSITY+3, OPENNESS+1)

## Integration with Profiles

When a user completes the quiz, their personality type is automatically saved to their profile:
- Personality type: `{CATEGORY}_{SUBCATEGORY}`
- Example: `EXPLORER_SCHOLAR`
- Can be updated by taking the quiz again

## Recommended Features (Future)

1. **Personality Matching** - Find compatible travel companions
2. **Itinerary Suggestions** - Recommend itineraries based on personality
3. **Group Personality Analysis** - Analyze group dynamics
4. **Personality Evolution** - Track how personality changes over time
5. **Comparison Tool** - Compare personalities with friends
6. **Detailed Reports** - PDF/email personality reports with expanded guidance
7. **Re-assessment** - Track personality changes year-over-year

## Code Organization

### Core Files
- `common/quiz/PersonalityQuizData.kt` - Question bank and data models
- `common/quiz/PersonalityCalculationEngine.kt` - Scoring and categorization logic
- `presentation/dto/QuizDTO.kt` - API request/response models
- `presentation/route/QuizRoutes.kt` - API endpoints
- `application/usecase/quiz/QuizUseCases.kt` - Business logic
- `common/di/ModuleProvider.kt` - Dependency injection setup

### Usage Example

```kotlin
// Get all questions
val useCase = GetQuizQuestionsUseCase()
val result = useCase()

// Submit answers
val submitUseCase = SubmitQuizAndCalculatePersonalityUseCase()
val answers = mapOf(
    1 to 2,  // Question 1, Option 2
    2 to 1,  // Question 2, Option 1
    // ... rest of answers
)
val personalityResult = submitUseCase(answers)

// Save to profile
val saveUseCase = SavePersonalityToProfileUseCase(profileRepository)
saveUseCase(userId, personalityType)
```

## Testing Scenarios

### Test Case 1: Pure Explorer
Select options emphasizing adventure, spontaneity, and openness:
- Expected Result: EXPLORER category, likely EXPLORER_THRILL_SEEKER

### Test Case 2: Pure Collaborator
Select options emphasizing social interaction and collaboration:
- Expected Result: COLLABORATOR category, likely COLLABORATOR_LEADER

### Test Case 3: Mixed Personality
Select varied options:
- Result depends on dominant trait combination
- Algorithm will find best fit in 6 categories

## Extensibility

To add new categories or modify existing ones:

1. **Add Personality Traits** - Update `PersonalityTrait` enum
2. **Add New Questions** - Update `PersonalityQuizBank.questions`
3. **Modify Categories** - Update `PersonalityCategory` enum
4. **Update Calculation Logic** - Modify thresholds in `PersonalityCalculationEngine`
5. **Add New Descriptions** - Update helper functions for categories

## Performance Considerations

- Quiz data is loaded from `PersonalityQuizBank` (in-memory)
- Calculation is O(n) where n = number of questions
- No database queries required for quiz submission
- Personality save to profile triggers one database write
