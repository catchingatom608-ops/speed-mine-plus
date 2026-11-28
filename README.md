# ⛏️ Speed Mine +

**Tired of normal Meteor speed mine? We made Speed Mine + — mostly for donut SMP.net — and please join the Discord: https://discord.gg/tuffclientreal**

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-62b47b?style=for-the-badge)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/Fabric-Loader-e8b33a?style=for-the-badge)](https://fabricmc.net/)
[![Meteor Client](https://img.shields.io/badge/Meteor-Client-ff5555?style=for-the-badge)](https://meteorclient.com/)
[![Built with AI](https://img.shields.io/badge/Built%20with-AI-9b59b6?style=for-the-badge)](#-ai-notice)
[![Author](https://img.shields.io/badge/By-catchingatom608-blue?style=for-the-badge)]()
[![Discord](https://img.shields.io/badge/Discord-join%20here-5865F2?style=for-the-badge)](https://discord.gg/tuffclientreal)

---

> [!IMPORTANT]
> ## 🤖 AI Notice
> **This addon was made by AI.** The Java code, metadata, and documentation were written by an
> AI assistant (OpenCode / Big Pickle) at the request of **catchingatom608**. No human hand-wrote
> the source files. Use it, fork it, improve it — just know it came from a machine. 🤖

---

## 🍩 Why we made it

Tired of normal meteor speed mine , we made speed mine + mostly for **donut smp.net** and to pls join the dc 👉 https://discord.gg/tuffclientreal

---

## ✨ What it does

Tired of one mining speed for every block? **Speed Mine +** applies a Haste effect to your player
and lets you choose a different Haste level for each block.

- Break `dirt` at **Haste 1**
- Break `deepslate` at **Haste 7**
- Everything else uses your general level

It detects the block you are *actually* breaking (via a tiny mixin), with a crosshair fallback, so
the right Haste level kicks in at the right moment. Toggle the module off and your original Haste
effect is restored.

## 📦 Features

| Feature | Description |
| --- | --- |
| New section | **speed mine+** appears in the Meteor module list |
| Module | **Speed Mine+** (`speed-mine+`) |
| `speed-mine-level` | General Haste level, `0`–`10` (`0` = off) |
| `exception-block` | Pick any block to filter |
| `exception-level` | Haste level for the picked block |
| **Add Exception** | One-click button that saves `block → level` |
| Exceptions group | Inline level editing, remove, and reset buttons |
| `use-crosshair` | Use the looked-at block when not actively breaking |
| `show-particles` | Toggle Haste particles |

## 🚀 Quick start

1. Install **Fabric Loader** + **Meteor Client** for **Minecraft 1.21.11**.
2. Drop `speed-mine-plus-1.0.0.jar` into your `mods` folder.
3. Open Meteor with **Right Shift** → **speed mine+** → **Speed Mine+**.
4. Paste the recommended config below (paste button at the bottom, or **Ctrl+V**).
5. Turn the module **on** and start digging. ⛏️

Want another block? Pick it in `exception-block`, set `exception-level`, hit **Add Exception**.
You can also change any level directly in the **Exceptions** group.

## ⚙️ Recommended config (for best)

```text
H4sIAAAAAAAA/4XQTW7DIBAF4KH5cxwprlR11xtUvkD3UY9hURi7qAQQg9Mcv8apIQukbNH3hjdTA9RQEYagzEB72A7ejo5qAHhi0BCKoKw5XR03EiXbZxvJqoK14WeEBq8CXaTtl7bip4LNhesR4eWsDArP+/AhER1pHhAKKY0X1KslBbBL6Ejf9rd13AclNBL7NyyB3Sca9FzD475syTzPLdv0/7T5bWxU26nH3Cf2mDaZLbwVNumUt6azHqEYKS5/J1mSxyzD2Pdl9JrR4DlRd3t+NFAqH8qoyYiCNdPdl/vUp3SZ/HgghyjbGHqHP3okVkc5AgAA
```

This preset sets **deepslate** and **deepslate iron ore** to Haste 7, **dirt / grass / stone / tuff**
to Haste 1, and enables particles.

## 🛠️ Build from source

Requires **JDK 21+** (the project compiles with `--release 21`).

```bat
gradlew build
```

Output: `build/libs/speed-mine-plus-1.0.0.jar`

## 🙌 Credits

- **Requested by:** catchingatom608
- **Written by:** AI (OpenCode, model Big Pickle) 🤖
- **Powered by:** Meteor Client Addon API + Fabric Loom
- Built on the official Meteor addon template pinned to the 1.21.11 commit.
