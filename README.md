# Circus Escape 🎪

A dark, atmospheric text-based adventure game built with the KorGE game engine. Escape from the mysterious "Time Enders Circus" through exploration, puzzle-solving, and careful decision-making.

## 🎮 Game Features

- **Immersive Story**: Navigate through a dark circus setting with rich narrative and dialogue choices
- **Inventory System**: Collect and use items to solve puzzles and progress through the game
- **Room Exploration**: Explore 10+ interconnected rooms, each with unique challenges and secrets
- **Branching Dialogue**: Your choices matter - different responses lead to different story paths
- **Puzzle Mechanics**: Use collected items to unlock new areas and advance the story
- **Atmospheric Design**: Dark circus theme with mysterious characters and haunting atmosphere

## 🎯 Gameplay

You find yourself trapped in the "Time Enders Circus" after being lured in by a mysterious ringmaster. With the help of a white crow companion, you must navigate through various rooms, solve puzzles, and find a way to escape. Collect items, make strategic choices, and uncover the dark secrets of the circus.

## 🛠️ Technical Details

- **Engine**: [KorGE](https://docs.korge.org/korge/) (Kotlin Game Engine)
- **Language**: Kotlin
- **Build System**: Gradle with Kotlin DSL
- **Platforms**: JVM, JavaScript, WebAssembly, Desktop, iOS, Android
- **Architecture**: Scene-based with XML dialogue system

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- IntelliJ IDEA (recommended) or any Kotlin-compatible IDE

### Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/jalshrestha/Circus-Escape.git
   cd Circus-Escape
   ```

2. Open the project in IntelliJ IDEA by opening the `build.gradle.kts` file

3. Run the game:
   ```bash
   ./gradlew runJvm
   ```

### Building for Different Platforms
- **Desktop**: `./gradlew runDesktop`
- **Web**: `./gradlew runJs` (outputs to `kotlin-js-store/`)
- **Android**: `./gradlew runAndroid`

## 🎨 Game Structure

- `src/main.kt` - Main game entry point and scene management
- `src/Rooms.kt` - Room definitions and game logic
- `src/Dialogue.kt` - Dialogue system and XML parsing
- `src/Inventory.kt` - Inventory management and UI
- `src/CustomUI.kt` - Custom UI components
- `resources/` - Game assets, images, and XML dialogue files

## 📝 Story Overview

After years of wandering, you find yourself at a mysterious circus. What starts as curiosity quickly becomes a trap as you're captured and blindfolded. With the help of a white crow companion, you must navigate through the circus's many rooms, solve puzzles, and find a way to escape from the eternal performance that is the Time Enders Circus.

## 🎭 Characters

- **The Traveler** (You) - A wandering soul seeking purpose
- **The White Crow** - Your companion and guide through the circus
- **The Ringmaster** - The mysterious master of the circus
- **The Marionette** - A broken puppet seeking its missing leg
- **Various Circus Performers** - Each with their own dark secrets

## 📋 Controls

- **Mouse**: Click to interact with dialogue options and inventory
- **Keyboard**: Navigate through text and make selections

## 🤝 Contributing

Contributions are welcome! Feel free to:
- Report bugs
- Suggest new features
- Improve documentation
- Add new rooms or story content

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Built with the [KorGE](https://github.com/korlibs/korge) game engine
- Based on the KorGE Hello World template
- Inspired by classic text adventure games and dark circus themes

---

**Escape the circus. Find your freedom.**
