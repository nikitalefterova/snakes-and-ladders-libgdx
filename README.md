# 🐍🪜 Snakes and Ladders

### The classic board game, rebuilt for desktop and Android with libGDX 🎲

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![libGDX](https://img.shields.io/badge/libGDX-E74C3C?style=for-the-badge)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)

A digital version of the classic **Snakes and Ladders** board game, built in **Java** with **libGDX** for desktop and Android.

---

## 🎬 Demo



https://github.com/user-attachments/assets/4f69f360-a6dd-4ce2-9792-d0588de3ce0f



---

## 🎮 About the game

Roll the dice 🎲 and move your pawn across a 10×10 board numbered 1–100.

- 🪜 Land at the bottom of a **ladder** to climb up
- 🐍 Land on a **snake's head** and slide back down
- 🏁 Reach square **100** to win!

---

## ✨ Features

- 🎬 **Animated intro screen** and main menu
- 👤 **Player setup**: enter your name and pick a pawn colour (red, blue, green or yellow)
- 🎲 **Animated dice rolls** and drag-and-drop pawn movement
- 🏆 **Leaderboard** with scores saved in a JSON file, ranked by score
- 📊 **Game statistics**: moves, snakes and ladders hit, with bonus points for fewer moves
- 🌗 **Light and dark theme**
- ⏩ **Adjustable dice speed** (slow, normal, fast)
- 💾 **Settings saved** between sessions
- 🎵 **Background music** and sound effects

---

## 🛠️ Technologies

| Area | Used |
|---|---|
| 💻 Language | Java |
| 🎮 Framework | libGDX (desktop + Android) |
| 🎨 UI | Scene2D with a custom skin, Hiero bitmap font |
| 🖼️ Assets | TextureAtlas (TexturePacker), AssetManager |
| 💾 Storage | libGDX Preferences, JSON |

---

## 📁 Project structure

| Folder | Contents |
|---|---|
| `core` | Game logic and all screens |
| `lwjgl3` | Desktop launcher |
| `android` | Android launcher |
| `assets` | Images, sounds, music, fonts and UI skin |

---

## 🚀 How to run

**Desktop:**

```
gradlew lwjgl3:run
```

**Android** (with a connected phone or emulator):

```
gradlew android:installDebug
```

> ☕ Requires **JDK 17**.

---

## 👩‍💻 Author

**Nikita Lefterova**
