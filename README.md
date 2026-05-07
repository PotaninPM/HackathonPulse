# Pulse

![](./snapshots/share1.png)

**Brief Description:**

A mobile application that helps users follow investment content, complete short market training exercises, earn XP for activity, and collect rewards.

[Screenshots and testing recordings](snapshots/tests_video.mp4)

[.apk file](app/release/app-release.apk)

Main user scenario:

1. The user signs in using a pre-configured test account.
2. The service opens a personalized feed:
   • posts and articles from authors,
   • stock recommendations,
   • training exercises.
3. The user interacts with content:
   • reacts to posts,
   • subscribes to authors,
   • opens profiles and author cards.
4. The user answers questions in the training exercise, earns XP, and navigates to the rewards and tasks screen.

Architecture: MVVM, Kotlin Coroutines, Dagger Hilt for DI, Retrofit + OkHttp for networking, modular `core/common/feature` structure. UI is implemented with Jetpack Compose.

[More about the architecture](docs/architecture.md)

Functionality and completeness: base and extra features are described separately, and the scenarios that are guaranteed to be connected to the backend are explicitly listed.

[Functionality and completeness description](docs/functionality.md)

[User scenarios and API](docs/user-scenarios-api.md)

Testing: manual testing was conducted based on user scenarios with recorded results.

[More about tests](docs/tests.md)

---

# Screen List

In this document, a screen is considered from a product perspective. A screen can be either a full application screen or an independent entity within a user journey, such as a training exercise card.

## 1. Authorization Screen

**Product purpose:** Quick sign-in to the application via a test account without complex registration.

**Main functionality:**

- Displaying the sign-in screen
- Opening the test account selection dialog
- Confirming sign-in
- Displaying an error on unsuccessful authorization

**Connection with other screens:**

This screen serves as the entry point for unauthorized users.

Can navigate to:

- Main screen

**Backend connection:**

- POST `/api/auth/sign-in` — sign in to the application

---

## 2. Main Screen

**Product purpose:** The main feed of the application with content, social mechanics, and quick access to the training exercise and gamification.

**Main functionality:**

- Displaying the header with user data
- Displaying XP progress and daily streak
- Displaying the feed with posts, articles, recommendations, and game cards
- Liking and disliking content
- Subscribing to and unsubscribing from authors
- Loading the next batch of cards
- Navigating to the profile, XP screen, and author screen

**Connection with other screens:**

Can be accessed from:

- Authorization screen

Can navigate to:

- Profile screen
- Author screen
- Gamification screen

**Backend connection:**

- GET `/api/users/me` — loading current user data
- GET `/api/feed` — loading the feed
- GET `/api/xp/prizes/next` — loading progress toward the next reward
- POST `/api/streak/check-in` — retrieving daily streak data
- POST `/api/users/{userId}/subscribe` — subscribing to an author
- DELETE `/api/users/{userId}/subscribe` — unsubscribing from an author
- POST `/api/content/{contentId}/reaction` — adding a reaction
- DELETE `/api/content/{contentId}/reaction` — removing a reaction
- GET `/api/lottie` — loading a popup element for the main screen

---

## 3. Training Exercise Card

**Product purpose:** Helping users learn quickly through game-based questions embedded in the feed.

**Main functionality:**

- Loading a set of game cards
- Selecting an answer option
- Showing the result and explanation
- Forward-only navigation via the `Next` button
- Updating XP after a correct answer
- Loading the next batch of training cards

**Connection with other screens:**

This entity is embedded in the main screen and is part of the feed.

**Backend connection:**

- GET `/api/games` — loading game cards
- POST `/api/games/{gameId}/answer` — submitting the user's answer

---

## 4. Profile Screen

**Product purpose:** The user's personal space with favorite content and a list of subscriptions.

**Main functionality:**

- Displaying user data
- Viewing the `Likes` tab
- Viewing the `Subscriptions` tab
- Subscribing to and unsubscribing from users in the list
- Navigating to the XP screen
- Navigating to the author screen

**Connection with other screens:**

Can be accessed from:

- Main screen

Can navigate to:

- Main screen
- Gamification screen
- Author screen

**Backend connection:**

- GET `/api/users/me/profile` — loading the user profile
- POST `/api/users/{userId}/subscribe` — subscribing to a user
- DELETE `/api/users/{userId}/subscribe` — unsubscribing from a user

---

## 5. Author Screen

**Product purpose:** Viewing author information and their publications.

**Main functionality:**

- Displaying author data
- Displaying the list of the author's posts
- Navigating back
- Retrying on network error

**Connection with other screens:**

Can be accessed from:

- Main screen
- Profile screen

Can navigate to:

- Main screen
- Profile screen

**Backend connection:**

- GET `/api/users/{userId}/posts` — loading author data and their publications

---

## 6. Gamification Screen

**Product purpose:** Displaying the user's progress, available tasks, and rewards for activity.

**Main functionality:**

- Displaying current XP
- Displaying the list of tasks
- Completing tasks
- Displaying the list of rewards
- Claiming a reward when sufficient XP is available

**Connection with other screens:**

Can be accessed from:

- Main screen
- Profile screen

Can navigate to:

- Main screen
- Profile screen

**Backend connection:**

- GET `/api/xp/tasks` — loading the list of tasks
- GET `/api/xp/prizes` — loading the list of rewards
- POST `/api/xp/tasks/complete` — completing a task
- POST `/api/xp/prizes/claim` — claiming a reward
