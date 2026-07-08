# Mexveng — Game Design Document
> Part 1 of a planned 3-part series. This document captures the full design vision for Part 1 and serves as the primary reference for implementation in Claude Code.

---

## 1. Vision & Concept

### Overview
Mexveng is a contained, top-down 2D medieval RPG with a central story-driven quest, a living overworld, and layered environments. The player uncovers a long-buried truth about the kingdom they have arrived in, piecing it together through exploration, NPC interaction, and investigation.

### Tone
- **Surface world:** Lively, colourful, prosperous. Towns and cities feel inhabited and grounded.
- **Deeper environments:** Darker, more atmospheric. Caverns, dungeons, and the layers beneath the city shift the tone significantly.
- The UI, music, and colour palette should reinforce this tonal split.

### Series Arc
| Part | Perspective | Narrative focus |
|---|---|---|
| Part 1 | 2D top-down | Discovering the truth exists |
| Part 2 | 2D isometric | Dismantling the lie |
| Part 3 | 3D | The reckoning |

The visual evolution mirrors the narrative one — as the truth grows larger and harder to contain, the world opens up.

### Long-term notes (beyond Part 3)
- A prequel concept exists explaining why the protagonist moved to Caldaris. Flag for consideration post-Part 3.

---

## 2. Narrative

### The Kingdom — Caldaris
- Medieval setting, prosperous and stable on its public face in Part 1
- Citizens are proud of their kingdom and its history
- The church plays a significant role in maintaining doctrine and public identity
- Cracks exist beneath the surface but are not visible to ordinary citizens

### The Official Founding Myth
Caldaris was born from chaos. Warring factions tore each other apart until a great unifier rose, brought peace, and built the kingdom from that unity. The unifier is framed by the church as divinely chosen. Statues, holidays, and doctrine are built around this story.

**The truth:** The warring factions never existed. The chaos was fabricated. The founding myth was invented to justify the systematic destruction of a prior civilisation — the Vanished People — and to reframe that destruction as bringing order to wilderness.

### The Vanished People
- A civilisation that predated Caldaris, occupying the land the kingdom now calls home
- Highly advanced — their knowledge came from proximity to and study of an ancient shrine beneath what is now the city of Caldaris
- Were systematically destroyed when Caldaris was founded
- Their history was erased and replaced with the fabricated founding myth
- **Their name is currently undecided — placeholder required during implementation**

### The Shrine
- Located directly beneath the city of Caldaris
- Circular structure of near-indestructible material, impossible to destroy
- Built with precise craftsmanship — not by the Vanished People, but by an unknown being that predates them
- The Vanished People found it, studied it, and built their civilisation around it — it was the source of their advanced knowledge
- The founders of Caldaris could not destroy it, so they buried it and built on top of it
- The entire city of Caldaris is constructed around concealing this structure
- **The nature of the unknown being is a deliberate mystery — seeded in Part 1, explored in Part 2, answered in Part 3. Do not resolve it in Part 1.**

### The Descendants
- The Vanished People were not entirely destroyed — descendants survive and live among the population of Caldaris
- They are spread across all walks of life including within the ruling class itself
- They have no idea what they are or that they share a connection with one another
- They are ordinary citizens living ordinary lives
- Some are key NPCs the player must find and speak to across Part 1
- They carry fragmented instinctive knowledge they cannot explain — including an instinctive recognition of the protagonist

### The Establishment
- The current ruling class did not commit the original act — their ancestors did
- They know what happened and actively maintain the cover to protect the dynasty's legitimacy
- They are not cartoonishly evil — they are protecting something they inherited. The lie was handed to them and they chose to keep it.
- They have been quietly collecting and suppressing Vanished People artefacts for generations

### The Protagonist
- Player-named, blank slate at the start
- Characteristics and backstory are uncovered gradually through gameplay
- **Not a descendant of the Vanished People**
- Has a striking blue eye colour — an unusual shade that causes instinctive recognition and trust in descendants when they see it. They cannot explain why they feel this way.
- Arrives in Caldaris as an outsider, drawn into the conspiracy by circumstance
- Has no personal stake at the start — curiosity grows into investment as the truth unfolds

### Vanished People Remnants *(parked — included in Part 1)*
- The Vanished People left physical remnants across the world beyond the shrine
- Forms include: artefacts the player can carry, ruins built from indestructible material, raw material fragments, and inscriptions/writings in their language
- These are currently unrecognised for what they are by ordinary citizens
- The establishment has been actively suppressing and collecting them
- A black market may exist trading unusual objects without understanding their significance
- Scholars may exist who suspect something without having the full picture
- **Detail to be designed during content phase**

---

## 3. World Structure

### Overview
One contained world for Part 1. The world feels large enough to explore meaningfully but is designed with intentional scope. Complexity expands in Parts 2 and 3.

### Top Level — Surface World
| Location | Role |
|---|---|
| Main city of Caldaris | Starting point, political heart, highest NPC density |
| Villages | Quieter, personal stories, some descendants living here unknowingly |
| Outpost | Frontier feel, rougher characters, hints of something older |
| Port town | Trade hub, information flows, slightly more independent feel |
| Ruins | Remnants of the Vanished People's civilisation, mostly unrecognised |
| Wilderness | Forests, mountains, plains, coastline separating settlements |
| The Farlands | Vast territory to the south of the city entrance. Rumoured to contain a dangerous beast. Kingdom citizens largely haven't ventured there. **Not accessible in Part 1 — present as a looming presence only.** |

### Beneath the Surface
- Dungeon and cavern layers scattered across the world
- Something significant directly beneath Caldaris city — **the shrine, endgame territory for Part 1**
- Building floors accessible via fade transitions

### Navigation
- Large continuous overworld — no discrete world map screen for short distances
- Minimap visible during gameplay for navigation
- Fast travel available at specific in-world locations, initiated by the player, unlocked on discovery
- Fade in/out transitions for entering and exiting buildings — near instant

### Map Structure
- One TMX file per level/area (overworld, buildings, caves, dungeon floors etc)
- Transitions between maps handled via Object Layer spawn points defined in Tiled
- Map state persistence (open chests, cleared enemies) tied to save system - Phase 6

---

## 4. Main City of Caldaris

### Arrival
- Player arrives from the East on a dirt/gravel road
- Two guarded turrets flank the entrance with a central road leading into the city
- The road is flanked by fields and farmland
- The road leads directly into the city marketplace
- The Farlands lie to the south of this entrance

### Districts
- Market district — busy, colourful, prosperous, high NPC density, first area the player enters
- Residential area — quieter, personal stories
- Noble/government quarter — grander architecture, more guarded
- Poorer district — rougher, more secrets, less policed
- Religious district — church presence, doctrine visible in the environment

### Key Locations
- **The Marketplace** — first proper environment. Organised and prosperous in feel. Vendor stalls, colour, noise, a sense of commerce and order.
- **The Tavern** — player's home base. Tucked a couple of rows behind the main marketplace. Houses a handful of people — some key to the story, others filler NPCs. Should have a distinct personality. Name TBD.

### UI tone in the city
Clean and noble — parchment textures, gold trim, readable fonts. Shifts to something more worn and rough in dungeons and caverns.

---

## 5. Story Structure & Prelude

### The Prelude
The player is not thrown directly into the main story. The prelude eases them into the world naturally and organically guides them toward the inciting moment.

**Sequence:**
1. Player arrives by cart from the East, dropped at the city entrance turrets
2. Walks the road into the marketplace — introductory NPC interactions, some dropping hints, some purely ambient
3. Guided organically toward a specific building
4. Inside, a chest the player **must** search to advance — contains a weapon, junk, and a mysterious note/book
5. The note/book is the inciting document that starts the main story

**Design intent:** The player feels they are exploring freely but is being funnelled toward this moment. The weapon and junk in the chest mask the importance of the note. Players may almost overlook it. By the time they find it, they have already met NPCs whose significance will be recontextualised later.

### The Mysterious Document
- Exact form undecided — note, book, diary, or similar
- **Parked for content design phase**

### Main Story Arc — Part 1
- The protagonist stumbles onto a thread they weren't meant to find
- They begin locating scattered descendants across the world, earning trust through the instinctive recognition their eyes trigger
- Each descendant holds a fragment — none have the full picture alone
- They follow evidence toward the shrine beneath Caldaris
- By the end of Part 1: the protagonist knows the truth but cannot yet prove it or stop anything
- The establishment notices the protagonist pulling threads — it becomes dangerous

---

## 6. Core Systems

### Movement & Exploration
- Top-down 2D movement
- Player approaches NPCs and items — they highlight with the assigned interaction key
- Doors, chests, and entrances require a prompt to interact
- No day/night cycle — time is static
- Story-triggered environmental changes (e.g. night atmosphere) activate at specific story stages, not on a cycle

### Combat
- **Secondary to story and exploration in Part 1**
- Real time
- Equipment driven — power comes from what the player finds and buys, not from levelling
- Should feel functional and satisfying without being deep
- Reference feel: early Zelda
- Combat complexity deliberately parked — detail to be designed in later phases

### Inventory
- Slot based — dedicated slots for weapon, armour, accessory, plus a general bag with slot limit
- Carry limit by slot count
- **Item categories:**
  - Weapons
  - Armour
  - Consumables
  - Quest items
  - Artefacts — Vanished People remnants, a unique category
- No crafting in Part 1 — items found or bought only
- Currency: coin system, single currency type (name TBD)
- Merchants exist in settlements for buying and selling

### Dialogue & NPC Interaction
- Both linear and branching dialogue depending on NPC
- Key story NPCs have branching dialogue trees
- Wrong dialogue choices loop the conversation back — the player must find the correct conversational path to progress (investigative puzzle structure, not punishment)
- Dialogue choices are presentational — the outcome is the same if the correct path is followed, regardless of order reached
- NPCs react differently after key story events — a descendant who was guarded before a story beat should feel genuinely different afterward
- Quests delivered through dialogue and notice boards

### Quests
- **Types:** Main story quests and side quests only in Part 1
- **Journal:** Player accessible at any time. Logs active quests with relevant info gathered and missing. Shows hints toward unstarted quests to nudge exploration. Captures narrative context not just objectives.
- **Failure states:** All quests always completable. No failure. Story does not branch based on how quests are completed, only whether they are.
- **Rewards:** Coin, items, information. Quest completion may unlock fast travel points, new areas, and new NPCs.

### UI & HUD
**During gameplay:**
- Health indicator
- Equipped weapon/armour slots visible
- Minimap
- Coin count
- Interaction prompt

**Menus:**
- Inventory screen
- Journal / quest log
- Settings
- Separate map screen (in addition to minimap)

**Art direction:** Clean and noble in city areas (parchment, gold trim). Shifts to worn and rough in dungeons and darker areas.

---

## 7. Tech Stack

| Area | Tool / Technology |
|---|---|
| Language | Java 21 |
| Framework | LibGDX |
| Build | Gradle |
| Map editor | Tiled (TMX format) |
| Sprite editor | Aseprite |
| Art assets | Self made and sourced |
| Audio | Self made and sourced |
| Screen management | Screen per game state |
| Dialogue format | JSON (carries over from terminal prototype) |
| Save system | Manual save + autosave on key story events |
| Tile size | 32x32 |

### Save system note
Technical implementation (file format, serialisation approach) to be decided during Phase 6. Design requirement: manual save available to player at any time, autosave triggers on key events.

### Cross-Platform Distribution
- All asset loading via `Gdx.files` — no hardcoded path separators
- All assets inside the `assets/` folder — no absolute paths
- `Viewport` used for all rendering (FitViewport or ExtendViewport) — no fixed resolution assumptions
- Fat JAR built via `maven-shade-plugin` — single `mexveng.jar` runnable on any OS with Java 21+
- Public release packaging via `jpackage` — produces native installers (.exe, .dmg, .deb) with bundled JRE
- Minimum Java version: 21

---

## 8. Development Roadmap

### Phase 1 — Engine Foundations
- LibGDX project setup
- Screen management implementation
- Tiled map loading and rendering
- Player movement
- Camera system

### Phase 2 — World & Exploration
- Main city of Caldaris built in Tiled
- NPC placement and basic behaviour
- Interaction system (highlight on approach, prompt to interact)
- Dialogue system (JSON driven, branching capable)
- Fade transitions for building entry/exit

### Phase 3 — Core Systems
- Inventory system (slot based, categories)
- Equipment system
- Coin and merchant system
- Journal and quest tracking
- Minimap

### Phase 4 — Story & Content
- Prelude sequence
- Main quest chain
- Side quests
- Key NPC dialogue and story flags
- Descendant NPCs and eye-recognition interactions
- Fast travel system

### Phase 5 — Combat
- Real time combat implementation
- Enemy AI (basic)
- Equipment driven progression
- Dungeon/cavern environments

### Phase 6 — Polish
- Audio integration (music and SFX)
- UI refinement and art direction pass
- Save system implementation
- Performance and map optimisation
- Playtesting and pacing pass

---

## 9. Parked — To Be Designed

The following are confirmed for Part 1 but not yet designed in detail. Do not implement until explicitly scoped:

| Item | Notes |
|---|---|
| The Vanished People's name | Placeholder needed during implementation |
| The mysterious document | Note, book, diary — form undecided |
| Vanished People remnants | Artefacts, ruins, materials, writings — detail TBD |
| The unknown being | Deliberate mystery — do not resolve in Part 1 |
| Villages, outpost, port town | World locations — detail TBD in content phase |
| The Farlands | Present as rumour/atmosphere only in Part 1 |
| Tavern name | TBD |
| Kingdom coin name | TBD |
| Save system technical detail | Format and serialisation TBD in Phase 6 |
| Combat detail | Scoped to Phase 5 |
| Crafting | Not in Part 1 |
| Day/night cycle | Not in Part 1 |
| The prequel | Long-term vision, post-Part 3 |

---

*Document produced: June 2026. Designed in Claude.ai, implemented in Claude Code.*
