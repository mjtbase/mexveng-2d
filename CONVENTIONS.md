# Mexveng — Implementation Conventions

> Technical conventions for map authoring, data formats, and engine behaviour. Companion to `DESIGN.md`. When a convention here conflicts with `DESIGN.md`, flag it before changing either document.

---

## Tiled Map Conventions

### Layer structure

Every map must have the following layers, in this order (top to bottom in Tiled's layer panel):

| Layer name | Type | Purpose |
|---|---|---|
| `entities` | Object layer | Spawn points, transition zones, NPC markers |
| `collision` | Object layer | Rectangle objects defining impassable areas |
| `roofs` | Tile layer | Building roofs — rendered above everything else |
| `buildings` | Tile layer | Building walls and structures |
| `objects` | Tile layer | Decorative objects, furniture, trees |
| `paths` | Tile layer | Roads and dirt paths |
| `ground` | Tile layer | Base terrain |

The engine reads `collision` and `entities` by name. All tile layers are rendered automatically by `OrthogonalTiledMapRenderer` in bottom-to-top order. Not all layers need to contain tiles — empty layers are fine.

### Spawn points

- Spawn points are **Point objects** placed in the `entities` object layer
- The name is set in the built-in Tiled object name field (not a custom property)
- Every map must have a point named `spawn_default` — this is where the player is placed when no specific arrival point is specified
- Transition arrival points are named `spawn_<origin_map_name>` where `<origin_map_name>` is the filename of the map the player is arriving from, without the `.tmx` extension
- Example: a player arriving from `tavern.tmx` will be placed at the point named `spawn_tavern`

### Transition trigger zones

- Transition zones are **Rectangle objects** placed in the `entities` object layer
- Each zone has a custom property `target_map` (String) — the filename of the destination map including `.tmx` extension
- Each zone has a custom property `spawn_point` (String) — the name of the spawn point to use on the destination map
- Example: a doorway rectangle with `target_map = tavern.tmx` and `spawn_point = spawn_caldaris`

### Map file structure

- One TMX file per area — the city, each building interior, each cave/dungeon floor, and the wilderness are separate files
- Map files live in `assets/maps/`
- Naming: lowercase with hyphens — e.g. `caldaris.tmx`, `caldaris-tavern.tmx`, `cave-floor-1.tmx`

### Tilesets

- All tileset TSX files and their referenced PNG images must live inside `assets/tilesets/`
- TSX files must use **relative paths** for image sources — absolute paths are forbidden and will break JAR builds
- Tileset images with colour variation at tile edges may exhibit 1px seams at non-integer zoom levels — this is a known issue tracked for Phase 6 (tile extrusion)

### NPC markers

- NPC markers are **Point objects** placed in the `entities` object layer
- Each marker has a custom property `type` (String) set to `npc`
- Each marker has a custom property `dialogue` (String) — path to the NPC's dialogue JSON file, relative to `assets/` (e.g. `dialogue/guard.json`)
- Each marker has a custom property `behaviour` (String) — either `static` (NPC does not move) or `wander` (NPC roams around its home position)
- Wandering NPCs require an additional custom property `wanderRadius` (Float) — the radius in tiles within which the NPC will roam from its home position
- Each marker has an optional custom property `interactRadius` (Float) — the distance in pixels at which the player can interact with this NPC. Defaults to `48.0` if not set.

---

## Dialogue JSON Conventions

Dialogue files live in `assets/dialogue/`. Each NPC references one file by path in its Tiled `dialogue` property.

### File format

```json
{
  "nodes": [
    {
      "id": "start",
      "speaker": "Guard",
      "text": "Halt. State your business.",
      "responses": [
        { "text": "Just passing through.", "next": "passing" },
        { "text": "None of your concern.", "next": "rude" }
      ]
    },
    {
      "id": "passing",
      "speaker": "Guard",
      "text": "Very well. Move along.",
      "responses": []
    }
  ]
}
```

### Rules

- Every conversation must have a node with `id: "start"` — this is always the entry point
- An empty `responses` array ends the conversation when the player confirms
- A single response with one entry advances linearly — no visible choice presented
- Multiple responses present numbered options to the player
- `next` must match the `id` of another node in the same file — a broken reference ends the conversation
- `speaker` is displayed as the NPC name header in the dialogue box
- Dialogue files must be valid JSON — malformed files will crash on load

---

*Companion document to `DESIGN.md`. Updated as conventions are established.*
