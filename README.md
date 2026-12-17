# Coconut Client 2.3 (Fabric, Minecraft 1.21.11)

Client-side utility mod for private servers that allow cheats. 71 modules in 8 categories, all with settings.

## Build
Put the CONTENTS of this folder at the top level of your GitHub repo (build.gradle must sit next to .github and src).
Actions -> build -> Run workflow -> download the `coconut-client` artifact. Use the jar without `-sources` plus Fabric API.

## The new menu: Coconut Hub (Right Shift)
A completely new layout: one floating glass panel over the space background.
- Left rail: Home, the 8 module categories (with on/total counts) and tools (Block ESP, Keybinds, HUD Editor, Themes, Statistics, Notifications, Library). A pill slides between tabs.
- Modules are cards. Left click = toggle, right click = open the settings drawer, middle click or the star = pin to Home.
- Settings drawer slides in from the right: switches, sliders (drag, right click resets), segmented mode pickers, colour palettes with R/G/B sliders, key capture, Reset module, Expert toggle.
- Search box (Ctrl+F) on module pages, plus All / On / Off filter.
- Block ESP tab: every block in the game in a searchable list. Click blocks to tick them, presets for Ores / Valuables / Storage, Clear, and "Add shown" for whatever your search matches. Open "ESP settings" for range, fill, outline, tracers and colours.
- HUD Editor is a mini screen: drag widgets where you want them.
- Themes: 5 presets, copy/paste theme code, colours, radius, effects.
- UI Scale and Custom Font (Inter) are in the ClickGUI module settings. Custom Font is OFF by default (the menu uses the normal Minecraft font); turn it on to try Inter.

Font: Inter (SIL Open Font License 1.1), subset to plain TrueType and bundled in `assets/coconut/font/`. If it ever fails to load, the menu falls back to the normal Minecraft font by itself.

Config: `config/coconut.json`. Statistics stay on your computer.
Chat commands: `.help`, `.friend`, `.wp`, `.macro`, `.toggle`, `.profile`.

## 2.3
Menu restyle: anti-aliased rounded shapes (no stair-stepped corners), round planet-style logo and category dots, drawn icons instead of letters, frosted-glass depth with nebula glow inside the panel, smoother slider fills.

## 2.4: module rework
- CrystalAura: picks spots by estimated damage (distance, line of sight, difficulty, armor). New settings: Place/Break Range (capped to your real reach), separate Place/Break delays, Min Target Damage, Max Self Damage, Anti Suicide, Smart Break, Target Priority, Auto Switch/Switch Back, Rotate, Swing. Damage is an estimate (no enchantments/effects/shields). Placement now needs one free block above the base, like the real game.
- ChestESP: double chests are one box, boxes match the real chest size, list refreshes every 5 ticks (no ghosts), per-type toggles, fill/outline opacity, distance limit and fade, custom colour, tracers.
- BlockESP: per-chunk cache scanned a few chunks per tick nearest-first, hits re-checked against the world (no ghost boxes), nearest boxes kept when over the cap, ore colour palette, Max Distance, opacity, fade.
- ChunkFinder (replaces ChunkScanner): counts a chosen block or containers per chunk, flags chunks at your threshold, outline + beam + boxes, status panel showing scanned vs loaded chunks, alerts, optional waypoints. It only reports blocks in chunk data your client has loaded; unloaded chunks are never scanned or guessed, and a server that hides or fakes blocks can hide targets.
- Not compiled or tested in-game here. Please test and send any build errors.

## 2.5: Krypton-style windows menu, Freecam, ChunkFinder scoring
- Menu (Right Shift) now opens in Windows view by default: one draggable window per category, rows with a left accent bar and a switch, left click toggles, right click expands the module's settings inline (sliders, switches, dropdowns, RGB sliders plus HEX field, keybind button, reset). Right click a title bar to collapse a window. Window positions are saved. "Hub view" (top right) opens the older panel with Keybinds, HUD Editor, Themes, Statistics, Notifications and Library; ClickGUI > Start In picks which view opens first.
- Block ESP: the separate tab is gone. Open Block ESP's settings and the searchable multi-select block list is right there, with Ores / Valuables / Storage / Clear presets and a colour dot per block (click to cycle, right click to go back). Choices and colours are saved.
- ClickGUI customisation: accent and second accent, background, module background and text colours (RGB sliders or HEX), UI scale, opacity, corner radius, animation speed, toggle style (pill or square), slider style (rounded or flat), shadows, backdrop dim, custom font toggle. There is NO real background blur (no safe way to do it in this version), so "Backdrop Dim" darkens the scene instead.
- Freecam: moves and turns every frame with acceleration and deceleration. Settings: Speed, Vertical Speed, Sprint Boost and Boost Multiplier, Acceleration, Deceleration, Camera Smoothing, Mouse Sensitivity, Collide With Blocks, Freeze Character. Uses your normal movement keys. Your character's view is restored when you turn it off.
- ChunkFinder: new Base Evidence Score mode. Each chunk gets a 0-100 EVIDENCE SCORE built from things players build (shulker boxes, beacons, ender chests, containers, hoppers/droppers/pistons/furnaces, concrete and stained glass, lighting, farmland, obsidian), each with a weight and a cap, every indicator toggleable. This is a ranking, NOT a probability: nothing is calibrated against real data. Villages, mineshafts and strongholds can raise a score, and servers that hide or fake blocks can hide a base. It only reads loaded chunks. Colour bands are fully editable (Band Count 2-8, each band's From score and RGB). Also: outline thickness, fill, labels (size and colour), scan and render distance, sensitivity, alert minimum, status panel that shows the evidence behind the top result.
- ChestESP: per-type colours, outline thickness, distance labels, container names, label size. BlockESP: outline thickness, distance and name labels, per-block colours.

Not tested in-game (nothing here could be run in Minecraft): everything above. See the notes in the chat.
