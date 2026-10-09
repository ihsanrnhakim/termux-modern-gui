# Termux Modern GUI 🚀

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="128" height="128" alt="Termux Modern GUI Logo" />
</p>

<p align="center">
  <b>A next-generation Termux Android terminal client featuring a Termius-inspired UI, multi-session tab bar, extended keyboard dock, Linux distro manager, and a synchronized 15-theme styling system.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%207.0%2B-brightgreen.svg" alt="Platform" />
  <img src="https://img.shields.io/badge/Architecture-arm64--v8a%20%7C%20armeabi--v7a%20%7C%20x86%20%7C%20x86__64-blue.svg" alt="Arch" />
  <img src="https://img.shields.io/badge/UI%20Style-Termius%20%2B%20Glassmorphism-purple.svg" alt="UI Style" />
  <img src="https://img.shields.io/badge/License-GPLv3-orange.svg" alt="License" />
</p>

---

## 🌟 Highlights

**Termux Modern GUI** reimagines the standard Android terminal experience. Combining the rock-solid Unix environment of Termux with the modern productivity workflow of **Termius**, this fork brings intuitive session tabs, quick accessory docks, an extended keyboard drawer, snippet management, and unified styling to power users and developers on Android.

---

## ✨ Features

### 🖥️ 1. Termius-Inspired Terminal Workspace
- **Dynamic Multi-Session Tab Bar**:
  - Top tab chips displaying active session index and custom session names.
  - Live status indicator (green when running, red when stopped).
  - Quick `+` button for instant session creation.
  - One-tap session close `✕` button.
- **Dedicated Bottom Dock (Accessory Bar)**:
  - Quick-access keys: `ESC`, `TAB`, `ALT`, `CTRL`, `←`, `↑`, `↓`, `→`, `HOME`, `END`.
- **Termius Extended Keyboard Panel**:
  - Sliding drawer with Full Keypad, Function Keys (`F1` - `F12`), Navigation Keys (`PgUp`, `PgDn`, `Insert`, `Delete`), and control shortcuts.
- **Snippets & Quick Scripts Manager**:
  - Save frequently used shell commands, scripts, and snippets with categories.
  - Execute snippets into the active terminal with a single tap.
- **Interactive Command History**:
  - Search, view, and recall past commands directly from a dedicated history sheet.

### 🎨 2. Synchronized 15-Theme System & Styling
- **Two-Way Real-Time Theme Sync**:
  - Selecting a theme in **Settings $\rightarrow$ App theme** automatically synchronizes with **Settings $\rightarrow$ Terminal styling & Fonts** and applies instantly across the app without restarting.
- **15 Handcrafted Aesthetic Themes**:
  - `Dark Obsidian Glass` (Default)
  - `Dracula`
  - `One Dark`
  - `Nord`
  - `Monokai`
  - `Gruvbox Dark`
  - `Tokyo Night`
  - `Catppuccin Mocha`
  - `Matrix Green (Cyberpunk)`
  - `Solarized Dark`
  - `Cyberpunk Neon Glass`
  - `Emerald Forest Glass`
  - `Sunset Amber Glass`
  - `Light Crystal Glass`
  - `Classic Termux`
- **Full UI Dynamic Propagation**:
  - Status Bar & Navigation Bar color harmonization.
  - Session tab chips & dock keys adapt to the active theme accent.
  - Left navigation drawer features theme-accented rounded session cards.
  - Custom dialogs (e.g. "Set session name", confirmation dialogs) styled with transparent blurred glass, rounded cards, and themed buttons.
- **Custom Font Importer**:
  - Import external `.ttf` or `.otf` fonts and customize terminal font size dynamically with live preview.

### 🐧 3. Linux Distro Environment Manager
- Manage and switch between PRoot Linux distributions (Ubuntu, Debian, Arch Linux, Kali, Alpine, Fedora).
- Adaptive terminal background watermark with official distro brand icons.

### 🛠️ 4. Quick Tools & Dashboard
- **Saved Tools**: Bookmark command-line workflows with custom icons and tags.
- **System Dashboard**: View terminal environments, active processes, and quick launch actions.

---

## 📸 Screenshots & UI Previews

| Termius Tab Bar & Dock | Theme Selector | Modern Left Drawer |
|:---:|:---:|:---:|
| Multi-session tabs + Dock keys | 15 synchronized themes | Accent-highlighted sessions |

---

## 🛠️ Building from Source

### Prerequisites
- **Android Studio** (Ladybug or newer recommended)
- **JDK**: Java 17 or Java 21
- **Android SDK**: Build tools 34.0.0, Compile SDK 34, NDK 26+
- **CMake**: 3.22.1+

### Build Steps
1. **Clone the repository**:
   ```bash
   git clone https://github.com/<your-username>/termux-modern-gui.git
   cd termux-modern-gui
   ```

2. **Build Debug APK using Gradle**:
   ```bash
   # Windows (PowerShell)
   .\gradlew.bat assembleDebug

   # Linux / macOS
   ./gradlew assembleDebug
   ```

3. **Locate the APK**:
   The output APK will be generated at:
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

4. **Install to device via ADB**:
   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

---

## 📂 Project Architecture

```
termux-modern-gui/
├── app/
│   ├── src/main/java/com/termux/app/
│   │   ├── TermuxActivity.java               # Main terminal activity & Termius tab bar integration
│   │   ├── ui/
│   │   │   ├── styling/                      # TerminalTheme & TerminalStylingActivity
│   │   │   ├── theme/                        # AppUiTheme & AppThemeManager
│   │   │   ├── termius/                      # TermiusExtendedPanelController & Snippet/History dialogs
│   │   │   ├── terminal/                     # Sessions overlay, drawer controllers, watermark
│   │   │   └── home/                         # Modern workspace fragments & dashboards
│   │   └── terminal/                         # Terminal session client & input controllers
│   └── src/main/res/                         # Termius drawables, layouts, and vector assets
├── terminal-emulator/                        # VT100/VT220 terminal emulation engine & JNI
├── terminal-view/                            # Android View rendering terminal screen
└── termux-shared/                            # Shared utilities, preferences, dialogs, extrakeys
```

---

## 🤝 Contributing

Contributions, bug reports, and feature requests are welcome!
1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the **GNU General Public License v3.0** (GPLv3). See the [LICENSE.md](LICENSE.md) file for details.

---

## 🙏 Acknowledgements

- Original [Termux](https://github.com/termux/termux-app) team and contributors.
- Inspired by the terminal UI workflow of [Termius](https://termius.com).

