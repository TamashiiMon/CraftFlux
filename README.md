# CraftFlux

> [!WARNING]
> **Work in Progress:** CraftFlux is currently heavily in development and serves as a learning project. If you are looking for a stable, fully working energy library right now, please use **[RedstoneFlux](https://github.com/Jadiefication/RedstoneFlux)** instead!

**CraftFlux** is a modern fork of [RedstoneFlux](https://github.com/Jadiefication/RedstoneFlux) (itself a fork of [EnergyLib](https://github.com/Traqueur-dev/EnergyLib)), built to provide seamless compatibility with **CraftEngine**.

This is my very first project written in **Kotlin**! Because I'm still learning the language, the code might not always follow the most idiomatic or "best practice" patterns, but I'm giving it my best to build a clean, high-performance energy system combined with developer-friendly Kotlin DSLs.

---

## ✨ Features

* ⚡ **Universal Energy System:** Standardized energy handling for Bukkit-based Minecraft servers.
* 🚀 **Kotlin-First Design:** Utilizing Kotlin DSLs for a clean and intuitive API.
* 📆 **Paper & Folia Ready:** Full multi-threaded compatibility utilizing FoliaLib.
* 🔍 **High Performance:** Optimized for efficiency and smooth server operation.

### 🔌 CraftEngine Compatibility Goals
CraftFlux is specifically designed to bridge the gap between custom energy logic and CraftEngine. My main goals for this integration are:
1. **Custom Behaviors:** Implementing custom CraftEngine behaviors to easily create functional energy blocks like Consumers, Cables, Generators, and more.
2. **API Hooks:** Utilizing direct API hooks into CraftEngine to prevent or fix typical bugs and ensure smooth interactions.
3. **Seamless Workflow:** Making it as frictionless as possible to combine custom items/blocks with a working energy network.

---

## 🔧 Getting Started

### Requirements

* Minecraft 1.20.6 or newer (Paper / Folia)
* Java 17+
* Gradle or Maven for dependency management

### Installation

Add the repository and dependency to your project:

In your `settings.gradle.kts`:

```kotlin
pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("[https://jitpack.io](https://jitpack.io)")
    }
}

```

In your `build.gradle.kts`:

```kotlin
repositories {
    maven("[https://jitpack.io](https://jitpack.io)")
}

dependencies {
    implementation("com.github.Jadiefication:CraftFlux:<version>")
}

```

---

## 🧱 Project Status

This project is under active development. Expect rapid changes, refactoring, and occasional bugs as I learn Kotlin along the way!

For usage documentation, examples, and API references (once available), check out the project's [wiki](https://www.google.com/search?q=https://github.com/Jadiefication/CraftFlux/wiki).

---

## 📦 Roadmap

* [ ] Project Rename & Version port
* [ ] Initial CraftEngine integration & custom behaviors (Consumers, Cables, Generators)
* [ ] CraftEngine API-Hooks for bug fixes and stability
* [ ] Kotlin DSL refinements and helper functions
* [ ] Example plugins and comprehensive wiki documentation

---

## 💬 Credits

* Forked from [RedstoneFlux by Jadiefication](https://github.com/Jadiefication/RedstoneFlux)
* Originally forked from [EnergyLib by Traqueur-dev](https://github.com/Traqueur-dev/EnergyLib)
* Uses [FoliaLib](https://github.com/TechnicallyCoded/FoliaLib) for Folia support

---

## 📄 License

MIT License. See the `LICENSE` file for more information.