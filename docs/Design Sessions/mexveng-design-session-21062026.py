from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import mm
from reportlab.lib.colors import HexColor, black, white
from reportlab.platypus import (
    SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle,
    HRFlowable, KeepTogether, PageBreak, Flowable
)
from reportlab.lib.enums import TA_LEFT, TA_CENTER, TA_JUSTIFY
from reportlab.platypus import FrameBreak

# Colours
COL_DARK = HexColor('#1a1a2e')
COL_MID = HexColor('#2d2d44')
COL_ACCENT = HexColor('#c9a84c')
COL_LIGHT_BG = HexColor('#f5f0e8')
COL_MUTED = HexColor('#6b6b7a')
COL_RULE = HexColor('#c9a84c')
COL_TABLE_HEAD = HexColor('#2d2d44')
COL_TABLE_ROW_ALT = HexColor('#f0ece0')
COL_PARKED = HexColor('#e8e4d8')

PAGE_W, PAGE_H = A4
MARGIN = 18 * mm

def build_styles():
    base = getSampleStyleSheet()

    styles = {}

    styles['cover_title'] = ParagraphStyle(
        'cover_title',
        fontName='Helvetica-Bold',
        fontSize=32,
        textColor=COL_ACCENT,
        leading=38,
        alignment=TA_CENTER,
        spaceAfter=4,
    )
    styles['cover_sub'] = ParagraphStyle(
        'cover_sub',
        fontName='Helvetica',
        fontSize=13,
        textColor=white,
        leading=18,
        alignment=TA_CENTER,
        spaceAfter=2,
    )
    styles['cover_meta'] = ParagraphStyle(
        'cover_meta',
        fontName='Helvetica',
        fontSize=9,
        textColor=HexColor('#aaaaaa'),
        leading=13,
        alignment=TA_CENTER,
    )
    styles['section_heading'] = ParagraphStyle(
        'section_heading',
        fontName='Helvetica-Bold',
        fontSize=15,
        textColor=COL_ACCENT,
        leading=20,
        spaceBefore=14,
        spaceAfter=4,
    )
    styles['sub_heading'] = ParagraphStyle(
        'sub_heading',
        fontName='Helvetica-Bold',
        fontSize=11,
        textColor=COL_DARK,
        leading=15,
        spaceBefore=10,
        spaceAfter=3,
    )
    styles['body'] = ParagraphStyle(
        'body',
        fontName='Helvetica',
        fontSize=9.5,
        textColor=HexColor('#222222'),
        leading=14,
        spaceAfter=5,
        alignment=TA_JUSTIFY,
    )
    styles['body_dark'] = ParagraphStyle(
        'body_dark',
        fontName='Helvetica',
        fontSize=9.5,
        textColor=white,
        leading=14,
        spaceAfter=5,
        alignment=TA_JUSTIFY,
    )
    styles['bullet'] = ParagraphStyle(
        'bullet',
        fontName='Helvetica',
        fontSize=9.5,
        textColor=HexColor('#222222'),
        leading=14,
        spaceAfter=3,
        leftIndent=12,
        bulletIndent=0,
        alignment=TA_LEFT,
    )
    styles['label'] = ParagraphStyle(
        'label',
        fontName='Helvetica-Bold',
        fontSize=8.5,
        textColor=COL_MUTED,
        leading=12,
        spaceAfter=1,
    )
    styles['parked_item'] = ParagraphStyle(
        'parked_item',
        fontName='Helvetica',
        fontSize=9,
        textColor=HexColor('#555555'),
        leading=13,
        spaceAfter=2,
        leftIndent=8,
    )
    styles['table_header'] = ParagraphStyle(
        'table_header',
        fontName='Helvetica-Bold',
        fontSize=9,
        textColor=white,
        leading=12,
    )
    styles['table_cell'] = ParagraphStyle(
        'table_cell',
        fontName='Helvetica',
        fontSize=9,
        textColor=HexColor('#222222'),
        leading=13,
    )
    styles['table_cell_bold'] = ParagraphStyle(
        'table_cell_bold',
        fontName='Helvetica-Bold',
        fontSize=9,
        textColor=HexColor('#222222'),
        leading=13,
    )
    styles['footer'] = ParagraphStyle(
        'footer',
        fontName='Helvetica',
        fontSize=7.5,
        textColor=COL_MUTED,
        leading=10,
        alignment=TA_CENTER,
    )
    styles['callout_label'] = ParagraphStyle(
        'callout_label',
        fontName='Helvetica-Bold',
        fontSize=8,
        textColor=COL_ACCENT,
        leading=11,
        spaceAfter=2,
    )
    styles['callout_body'] = ParagraphStyle(
        'callout_body',
        fontName='Helvetica',
        fontSize=9,
        textColor=HexColor('#333333'),
        leading=13,
        alignment=TA_JUSTIFY,
    )

    return styles


def rule(color=COL_RULE, thickness=0.8, space_before=4, space_after=8):
    return HRFlowable(
        width='100%',
        thickness=thickness,
        color=color,
        spaceAfter=space_after,
        spaceBefore=space_before,
    )


def section_header(title, styles):
    return KeepTogether([
        Paragraph(title.upper(), styles['section_heading']),
        rule(),
    ])


def callout_box(label, text, styles, bg=COL_LIGHT_BG):
    inner = [
        Paragraph(label, styles['callout_label']),
        Paragraph(text, styles['callout_body']),
    ]
    t = Table([[inner]], colWidths=[PAGE_W - 2 * MARGIN])
    t.setStyle(TableStyle([
        ('BACKGROUND', (0, 0), (-1, -1), bg),
        ('LEFTPADDING', (0, 0), (-1, -1), 10),
        ('RIGHTPADDING', (0, 0), (-1, -1), 10),
        ('TOPPADDING', (0, 0), (-1, -1), 8),
        ('BOTTOMPADDING', (0, 0), (-1, -1), 8),
        ('LINEAFTER', (0, 0), (0, -1), 3, COL_ACCENT),
        ('ROWBACKGROUNDS', (0, 0), (-1, -1), [bg]),
    ]))
    return t


def two_col_table(rows, styles, col_widths=None):
    if col_widths is None:
        avail = PAGE_W - 2 * MARGIN
        col_widths = [avail * 0.35, avail * 0.65]

    data = []
    for i, (label, value) in enumerate(rows):
        data.append([
            Paragraph(label, styles['table_cell_bold']),
            Paragraph(value, styles['table_cell']),
        ])

    t = Table(data, colWidths=col_widths)
    ts = TableStyle([
        ('VALIGN', (0, 0), (-1, -1), 'TOP'),
        ('LEFTPADDING', (0, 0), (-1, -1), 7),
        ('RIGHTPADDING', (0, 0), (-1, -1), 7),
        ('TOPPADDING', (0, 0), (-1, -1), 5),
        ('BOTTOMPADDING', (0, 0), (-1, -1), 5),
        ('LINEBELOW', (0, 0), (-1, -2), 0.3, HexColor('#dddddd')),
        ('ROWBACKGROUNDS', (0, 0), (-1, -1), [white, COL_TABLE_ROW_ALT]),
    ])
    t.setStyle(ts)
    return t


def header_table(headers, rows, styles, col_widths=None):
    if col_widths is None:
        avail = PAGE_W - 2 * MARGIN
        col_widths = [avail / len(headers)] * len(headers)

    data = [[Paragraph(h, styles['table_header']) for h in headers]]
    for i, row in enumerate(rows):
        data.append([Paragraph(cell, styles['table_cell']) for cell in row])

    t = Table(data, colWidths=col_widths)
    ts = TableStyle([
        ('BACKGROUND', (0, 0), (-1, 0), COL_TABLE_HEAD),
        ('ROWBACKGROUNDS', (0, 1), (-1, -1), [white, COL_TABLE_ROW_ALT]),
        ('VALIGN', (0, 0), (-1, -1), 'TOP'),
        ('LEFTPADDING', (0, 0), (-1, -1), 7),
        ('RIGHTPADDING', (0, 0), (-1, -1), 7),
        ('TOPPADDING', (0, 0), (-1, -1), 5),
        ('BOTTOMPADDING', (0, 0), (-1, -1), 5),
        ('LINEBELOW', (0, 0), (-1, -1), 0.3, HexColor('#cccccc')),
        ('GRID', (0, 0), (-1, -1), 0.3, HexColor('#cccccc')),
    ])
    t.setStyle(ts)
    return t


def bullet_list(items, styles):
    elements = []
    for item in items:
        elements.append(Paragraph(f'&#8226; &nbsp; {item}', styles['bullet']))
    return elements


def draw_cover(canvas, doc):
    canvas.saveState()
    w, h = PAGE_W, PAGE_H

    # Dark background
    canvas.setFillColor(COL_DARK)
    canvas.rect(0, 0, w, h, fill=1, stroke=0)

    centre_x = w / 2
    mid_y = h / 2

    # Gold rules
    canvas.setStrokeColor(COL_ACCENT)
    canvas.setLineWidth(1.2)
    rule_w = 130
    canvas.line(centre_x - rule_w, mid_y + 78, centre_x + rule_w, mid_y + 78)

    # Title
    canvas.setFillColor(COL_ACCENT)
    canvas.setFont('Helvetica-Bold', 40)
    canvas.drawCentredString(centre_x, mid_y + 34, 'MEXVENG')

    # Subtitles
    canvas.setFillColor(white)
    canvas.setFont('Helvetica', 14)
    canvas.drawCentredString(centre_x, mid_y + 8, 'Game Design Session')
    canvas.setFont('Helvetica', 11)
    canvas.drawCentredString(centre_x, mid_y - 12, 'Narrative & World Design - Part 1')

    # Bottom rule
    canvas.setStrokeColor(COL_ACCENT)
    canvas.setLineWidth(0.8)
    canvas.line(centre_x - rule_w, mid_y - 28, centre_x + rule_w, mid_y - 28)

    # Meta
    canvas.setFillColor(HexColor('#aaaaaa'))
    canvas.setFont('Helvetica', 9)
    canvas.drawCentredString(centre_x, mid_y - 50, 'A top-down 2D medieval RPG - Part 1 of a planned 3-part series')
    canvas.drawCentredString(centre_x, mid_y - 66, 'Designed by ojsy-hr  |  June 2026  |  Implemented in Java')

    canvas.restoreState()


def cover_page(story, styles):
    # Just a page break - cover is drawn via onFirstPage callback
    story.append(PageBreak())


def build_pdf(output_path):
    doc = SimpleDocTemplate(
        output_path,
        pagesize=A4,
        leftMargin=MARGIN,
        rightMargin=MARGIN,
        topMargin=MARGIN,
        bottomMargin=MARGIN + 6 * mm,
        title='Mexveng - Game Design Session',
        author='Rhys',
        subject='Narrative & World Design, Part 1',
    )

    styles = build_styles()
    story = []

    # ── COVER ──────────────────────────────────────────────────────────────
    cover_page(story, styles)

    # ── SECTION 1: VISION ──────────────────────────────────────────────────
    story.append(section_header('1. Vision & Concept', styles))

    story.append(Paragraph(
        'Mexveng is a contained, top-down 2D medieval RPG with a central story-driven quest, a living '
        'overworld, and layered environments. The player uncovers a long-buried truth about the kingdom '
        'they have arrived in, piecing it together through exploration, NPC interaction, and investigation.',
        styles['body']
    ))

    story.append(Spacer(1, 4))
    story.append(Paragraph('Tone', styles['sub_heading']))
    story.append(two_col_table([
        ('Surface world', 'Lively, colourful, prosperous. Towns and cities feel inhabited and grounded.'),
        ('Deeper environments', 'Darker, more atmospheric. Caverns, dungeons, and layers beneath the city shift the tone significantly.'),
        ('Reinforcement', 'UI, music, and colour palette should reflect this tonal split throughout.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Series Arc', styles['sub_heading']))
    avail = PAGE_W - 2 * MARGIN
    story.append(header_table(
        ['Part', 'Perspective', 'Narrative Focus'],
        [
            ['Part 1', '2D Top-Down', 'Discovering the truth exists'],
            ['Part 2', '2D Isometric', 'Dismantling the lie'],
            ['Part 3', '3D', 'The reckoning'],
        ],
        styles,
        col_widths=[avail * 0.15, avail * 0.25, avail * 0.60],
    ))

    story.append(Spacer(1, 6))
    story.append(callout_box(
        'LONG-TERM NOTE',
        'A prequel concept exists explaining why the protagonist moved to Caldaris. '
        'Flagged for consideration post-Part 3 - do not implement in Part 1.',
        styles,
    ))
    story.append(Spacer(1, 8))

    # ── SECTION 2: NARRATIVE ───────────────────────────────────────────────
    story.append(section_header('2. Narrative', styles))

    story.append(Paragraph('The Kingdom - Caldaris', styles['sub_heading']))
    story.append(two_col_table([
        ('Setting', 'Medieval. Prosperous and stable on its public face in Part 1.'),
        ('Citizens', 'Proud of their kingdom and its history. Unaware of the truth beneath it.'),
        ('The Church', 'Plays a significant role in maintaining doctrine and public identity.'),
        ('Beneath the surface', 'Cracks exist but are not visible to ordinary citizens in Part 1.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Official Founding Myth', styles['sub_heading']))
    story.append(Paragraph(
        'Caldaris was born from chaos. Warring factions tore each other apart until a great unifier rose, '
        'brought peace, and built the kingdom from that unity. The unifier is framed by the church as divinely '
        'chosen. Statues, holidays, and doctrine are all built around this story.',
        styles['body']
    ))
    story.append(callout_box(
        'THE TRUTH',
        'The warring factions never existed. The chaos was fabricated. The founding myth was invented to justify '
        'the systematic destruction of a prior civilisation - the Vanished People - and to reframe that '
        'destruction as bringing order to wilderness.',
        styles,
        bg=HexColor('#fff3cd'),
    ))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Vanished People', styles['sub_heading']))
    story.append(two_col_table([
        ('Who they were', 'A civilisation that predated Caldaris, occupying the land the kingdom now calls home.'),
        ('Knowledge', 'Highly advanced - their knowledge came from proximity to and study of an ancient shrine beneath what is now Caldaris.'),
        ('Their fate', 'Systematically destroyed when Caldaris was founded. Their history erased and replaced with the fabricated founding myth.'),
        ('Name', 'Currently undecided - placeholder required during implementation.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Shrine', styles['sub_heading']))
    story.append(two_col_table([
        ('Location', 'Directly beneath the city of Caldaris - endgame territory for Part 1.'),
        ('Structure', 'Circular, near-indestructible material. Built with precise craftsmanship.'),
        ('Origin', 'Not built by the Vanished People - built by an unknown being that predates them.'),
        ('Purpose', 'The Vanished People found it, studied it, and built their civilisation around it. Source of their advanced knowledge.'),
        ('Why buried', 'The founders of Caldaris could not destroy it, so they buried it and built on top of it. The entire city conceals this structure.'),
        ('The unknown being', 'Deliberate mystery. Seeded in Part 1, explored in Part 2, answered in Part 3. Do not resolve in Part 1.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Descendants', styles['sub_heading']))
    story.append(Paragraph(
        'The Vanished People were not entirely destroyed. Descendants survive and live among the population '
        'of Caldaris, spread across all walks of life - including within the ruling class itself. They have '
        'no idea what they are or that they share a connection with one another. They are ordinary citizens '
        'living ordinary lives. Some are key NPCs the player must find and speak to across Part 1.',
        styles['body']
    ))
    story.append(callout_box(
        'KEY BEHAVIOUR',
        'Descendants carry fragmented instinctive knowledge they cannot explain - including an instinctive '
        'recognition of and trust in the protagonist, triggered by the protagonist\'s striking blue eyes. '
        'They do not know why they feel this way.',
        styles,
    ))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Establishment', styles['sub_heading']))
    story.append(two_col_table([
        ('Who they are', 'The current ruling class - descendants of the original founders of Caldaris.'),
        ('What they know', 'They know what their ancestors did and actively maintain the cover to protect dynastic legitimacy.'),
        ('Their motivation', 'Not cartoonishly evil. They are protecting something they inherited. The lie was handed to them and they chose to keep it.'),
        ('Active suppression', 'Have been quietly collecting and suppressing Vanished People artefacts for generations.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('The Protagonist', styles['sub_heading']))
    story.append(two_col_table([
        ('Name', 'Player-named. Blank slate at the start.'),
        ('Background', 'Characteristics and backstory uncovered gradually through gameplay.'),
        ('Connection', 'NOT a descendant of the Vanished People.'),
        ('Eye colour', 'Striking blue - causes instinctive recognition and trust in descendants when they see it. They cannot explain the feeling.'),
        ('Role', 'An outsider drawn into the conspiracy by circumstance. No personal stake at the start - curiosity grows into investment.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Vanished People Remnants', styles['sub_heading']))
    story.append(callout_box(
        'STATUS: PARKED - CONFIRMED FOR PART 1, DETAIL TBD',
        'Physical remnants of the Vanished People are scattered across the world beyond the shrine. '
        'Forms include: artefacts the player can carry, ruins built from indestructible material, raw material '
        'fragments, and inscriptions in their language. The establishment has been actively suppressing and '
        'collecting them. A black market may exist trading unusual objects without understanding their significance. '
        'Detail to be designed during the content phase.',
        styles,
        bg=COL_PARKED,
    ))

    story.append(PageBreak())

    # ── SECTION 3: WORLD STRUCTURE ─────────────────────────────────────────
    story.append(section_header('3. World Structure', styles))

    story.append(Paragraph(
        'One contained world for Part 1. The world feels large enough to explore meaningfully but is '
        'designed with intentional scope. Complexity expands in Parts 2 and 3.',
        styles['body']
    ))

    story.append(Spacer(1, 6))
    story.append(Paragraph('Surface Locations', styles['sub_heading']))
    story.append(header_table(
        ['Location', 'Role'],
        [
            ['Main city of Caldaris', 'Starting point, political heart, highest NPC density.'],
            ['Villages', 'Quieter, personal stories, some descendants living here unknowingly.'],
            ['Outpost', 'Frontier feel, rougher characters, hints of something older in the land.'],
            ['Port town', 'Trade hub, information flows, slightly more independent feel.'],
            ['Ruins', 'Remnants of the Vanished People\'s civilisation, mostly unrecognised for what they are.'],
            ['Wilderness', 'Forests, mountains, plains, coastline separating settlements.'],
            ['The Farlands', 'Vast territory to the south. Rumoured dangerous beast. Not accessible in Part 1 - present as atmosphere only.'],
        ],
        styles,
        col_widths=[avail * 0.28, avail * 0.72],
    ))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Beneath the Surface', styles['sub_heading']))
    story.append(two_col_table([
        ('Scattered layers', 'Dungeon and cavern layers distributed across the world.'),
        ('Beneath Caldaris', 'The shrine - significant endgame territory for Part 1.'),
        ('Building floors', 'Accessible via fade transitions, near-instant.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Navigation', styles['sub_heading']))
    story.append(two_col_table([
        ('Overworld', 'Large continuous map - no discrete world map screen for short distances.'),
        ('Minimap', 'Visible during gameplay for navigation.'),
        ('Fast travel', 'At specific in-world locations, initiated by the player, unlocked on discovery.'),
        ('Transitions', 'Fade in/out for building entry and exit - near instant.'),
    ], styles))

    story.append(PageBreak())

    # ── SECTION 4: MAIN CITY ───────────────────────────────────────────────
    story.append(section_header('4. Main City of Caldaris', styles))

    story.append(Paragraph('Arrival', styles['sub_heading']))
    story.append(Paragraph(
        'The player arrives from the East on a dirt/gravel road. Two guarded turrets flank the entrance '
        'with a central road leading into the city, flanked by fields and farmland. The road leads directly '
        'into the city marketplace. The Farlands lie to the south of this entrance.',
        styles['body']
    ))

    story.append(Spacer(1, 6))
    story.append(Paragraph('Districts', styles['sub_heading']))
    story.append(header_table(
        ['District', 'Character'],
        [
            ['Market district', 'Busy, colourful, prosperous, high NPC density. First area the player enters.'],
            ['Residential area', 'Quieter, personal stories, more intimate NPC interactions.'],
            ['Noble/government quarter', 'Grander architecture, more guarded, political atmosphere.'],
            ['Poorer district', 'Rougher, more secrets, less policed.'],
            ['Religious district', 'Church presence, doctrine visible in the environment.'],
        ],
        styles,
        col_widths=[avail * 0.3, avail * 0.7],
    ))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Key Locations', styles['sub_heading']))
    story.append(two_col_table([
        ('The Marketplace', 'First proper environment. Organised and prosperous in feel - vendor stalls, colour, noise, a sense of commerce and order.'),
        ('The Tavern', 'Player home base. Tucked a couple of rows behind the marketplace. Houses story-critical and filler NPCs. Name TBD.'),
    ], styles))

    story.append(Spacer(1, 6))
    story.append(callout_box(
        'UI TONE',
        'Clean and noble in city areas - parchment textures, gold trim, readable fonts. '
        'Shifts to worn and rough in dungeons and darker environments.',
        styles,
    ))

    story.append(PageBreak())

    # ── SECTION 5: STORY STRUCTURE ─────────────────────────────────────────
    story.append(section_header('5. Story Structure & Prelude', styles))

    story.append(Paragraph('The Prelude', styles['sub_heading']))
    story.append(Paragraph(
        'The player is not thrown directly into the main story. The prelude eases them into the world '
        'naturally and guides them organically toward the inciting moment.',
        styles['body']
    ))

    story.append(Spacer(1, 4))
    prelude_steps = [
        ('1', 'Player arrives by cart from the East, dropped at the city entrance turrets.'),
        ('2', 'Walks the road into the marketplace - introductory NPC interactions, some dropping hints, some purely ambient.'),
        ('3', 'Guided organically toward a specific building.'),
        ('4', 'Inside, a chest the player must search to advance - contains a weapon, junk, and a mysterious note/book.'),
        ('5', 'The note/book is the inciting document that starts the main story.'),
    ]
    story.append(header_table(
        ['Step', 'Description'],
        prelude_steps,
        styles,
        col_widths=[avail * 0.08, avail * 0.92],
    ))

    story.append(Spacer(1, 6))
    story.append(callout_box(
        'DESIGN INTENT',
        'The player feels they are exploring freely but is being funnelled toward this moment. '
        'The weapon and junk in the chest mask the importance of the note. By the time they find it, '
        'they have already met NPCs whose significance will be recontextualised later.',
        styles,
    ))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Part 1 Story Arc', styles['sub_heading']))
    story.append(two_col_table([
        ('Opening', 'Protagonist stumbles onto a thread they were not meant to find.'),
        ('Mid game', 'Locating scattered descendants across the world. Earning trust through the instinctive recognition their eyes trigger. Each descendant holds a fragment - none have the full picture alone.'),
        ('Late game', 'Following evidence toward the shrine beneath Caldaris. The establishment notices the protagonist pulling threads - it becomes dangerous.'),
        ('End of Part 1', 'The protagonist knows the truth but cannot yet prove it or stop anything. Sets up Part 2.'),
    ], styles))

    story.append(PageBreak())

    # ── SECTION 6: CORE SYSTEMS ────────────────────────────────────────────
    story.append(section_header('6. Core Systems', styles))

    story.append(Paragraph('Movement & Exploration', styles['sub_heading']))
    story.append(two_col_table([
        ('Perspective', 'Top-down 2D.'),
        ('Interaction', 'Approach NPCs or items - they highlight with the assigned interaction key. Doors and chests require a prompt.'),
        ('Time', 'Static - no day/night cycle. Story-triggered environmental changes activate at specific story stages only.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Combat', styles['sub_heading']))
    story.append(two_col_table([
        ('Priority', 'Secondary to story and exploration in Part 1.'),
        ('Style', 'Real time.'),
        ('Progression', 'Equipment driven - power comes from what the player finds and buys, not from levelling.'),
        ('Reference feel', 'Early Zelda - functional and satisfying without being deep.'),
        ('Detail', 'Scoped to Phase 5. Do not implement earlier.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Inventory', styles['sub_heading']))
    story.append(two_col_table([
        ('Style', 'Slot based - dedicated slots for weapon, armour, accessory, plus a general bag.'),
        ('Limit', 'By slot count.'),
        ('Categories', 'Weapons, Armour, Consumables, Quest items, Artefacts (Vanished People remnants - unique category).'),
        ('Economy', 'Coin system, single currency (name TBD). Items found or bought only - no crafting in Part 1.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Dialogue & NPC Interaction', styles['sub_heading']))
    story.append(two_col_table([
        ('Style', 'Both linear and branching depending on NPC. Key story NPCs have branching dialogue trees.'),
        ('Wrong choices', 'Loop the conversation back - the player must find the correct conversational path. Investigative puzzle structure, not punishment.'),
        ('Consequences', 'Presentational - the outcome is the same if the correct path is followed regardless of order reached.'),
        ('NPC awareness', 'NPCs react differently after key story events. A descendant who was guarded before a story beat should feel genuinely different afterward.'),
        ('Quest delivery', 'Through dialogue and notice boards.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('Quests', styles['sub_heading']))
    story.append(two_col_table([
        ('Types', 'Main story quests and side quests only in Part 1.'),
        ('Journal', 'Player accessible at any time. Logs active quests with info gathered and missing. Shows hints toward unstarted quests. Captures narrative context, not just objectives.'),
        ('Failure states', 'All quests always completable. No failure. Story does not branch based on how quests are completed - only whether they are.'),
        ('Rewards', 'Coin, items, information. May unlock fast travel points, new areas, and new NPCs.'),
    ], styles))

    story.append(Spacer(1, 8))
    story.append(Paragraph('HUD & Menus', styles['sub_heading']))
    story.append(header_table(
        ['Element', 'Type', 'Notes'],
        [
            ['Health indicator', 'HUD', 'Visible during gameplay'],
            ['Equipped slots', 'HUD', 'Weapon and armour visible at a glance'],
            ['Minimap', 'HUD', 'Always visible'],
            ['Coin count', 'HUD', 'Always visible'],
            ['Interaction prompt', 'HUD', 'Appears on highlight'],
            ['Inventory screen', 'Menu', 'Slot based layout'],
            ['Journal / Quest log', 'Menu', 'Active quests, hints, narrative context'],
            ['Map screen', 'Menu', 'Separate from minimap'],
            ['Settings', 'Menu', '-'],
        ],
        styles,
        col_widths=[avail * 0.35, avail * 0.15, avail * 0.50],
    ))

    story.append(PageBreak())

    # ── SECTION 7: TECH STACK ──────────────────────────────────────────────
    story.append(section_header('7. Tech Stack', styles))

    story.append(header_table(
        ['Area', 'Tool / Technology'],
        [
            ['Language', 'Java 21'],
            ['Framework', 'LibGDX'],
            ['Build', 'Maven'],
            ['Map editor', 'Tiled (TMX format)'],
            ['Sprite editor', 'Aseprite'],
            ['Art assets', 'Self made and sourced'],
            ['Audio', 'Self made and sourced'],
            ['Screen management', 'Screen per game state'],
            ['Dialogue format', 'JSON (carries over from terminal prototype)'],
            ['Save system', 'Manual save + autosave on key story events'],
        ],
        styles,
        col_widths=[avail * 0.35, avail * 0.65],
    ))

    story.append(Spacer(1, 6))
    story.append(callout_box(
        'SAVE SYSTEM NOTE',
        'Technical implementation - file format, serialisation approach - to be decided during Phase 6. '
        'Design requirement: manual save available at any time, autosave triggers on key events.',
        styles,
    ))

    story.append(PageBreak())

    # ── SECTION 8: DEVELOPMENT ROADMAP ────────────────────────────────────
    story.append(section_header('8. Development Roadmap', styles))

    phases = [
        ('Phase 1 - Engine Foundations', [
            'LibGDX project setup with Maven',
            'Screen management implementation',
            'Tiled map loading and rendering',
            'Player movement',
            'Camera system',
        ]),
        ('Phase 2 - World & Exploration', [
            'Main city of Caldaris built in Tiled',
            'NPC placement and basic behaviour',
            'Interaction system (highlight on approach, prompt to interact)',
            'Dialogue system (JSON driven, branching capable)',
            'Fade transitions for building entry/exit',
        ]),
        ('Phase 3 - Core Systems', [
            'Inventory system (slot based, categories)',
            'Equipment system',
            'Coin and merchant system',
            'Journal and quest tracking',
            'Minimap',
        ]),
        ('Phase 4 - Story & Content', [
            'Prelude sequence',
            'Main quest chain',
            'Side quests',
            'Key NPC dialogue and story flags',
            'Descendant NPC interactions and eye-recognition',
            'Fast travel system',
        ]),
        ('Phase 5 - Combat', [
            'Real time combat implementation',
            'Enemy AI (basic)',
            'Equipment driven stat system',
            'Dungeon and cavern environments',
        ]),
        ('Phase 6 - Polish', [
            'Audio integration (music and SFX)',
            'UI refinement and art direction pass',
            'Save system implementation',
            'Performance and map optimisation',
            'Playtesting and pacing pass',
        ]),
    ]

    for phase_title, tasks in phases:
        items = [[f'&#8226; &nbsp; {t}'] for t in tasks]
        task_data = [[Paragraph(phase_title, styles['table_header'])]]
        for item in items:
            task_data.append([Paragraph(item[0], styles['table_cell'])])

        t = Table(task_data, colWidths=[avail])
        t.setStyle(TableStyle([
            ('BACKGROUND', (0, 0), (-1, 0), COL_TABLE_HEAD),
            ('ROWBACKGROUNDS', (0, 1), (-1, -1), [white, COL_TABLE_ROW_ALT]),
            ('VALIGN', (0, 0), (-1, -1), 'TOP'),
            ('LEFTPADDING', (0, 0), (-1, -1), 10),
            ('RIGHTPADDING', (0, 0), (-1, -1), 10),
            ('TOPPADDING', (0, 0), (-1, -1), 5),
            ('BOTTOMPADDING', (0, 0), (-1, -1), 5),
            ('LINEBELOW', (0, 0), (-1, -1), 0.3, HexColor('#cccccc')),
        ]))
        story.append(KeepTogether([t, Spacer(1, 8)]))

    story.append(PageBreak())

    # ── SECTION 9: PARKED ITEMS ────────────────────────────────────────────
    story.append(section_header('9. Parked Items', styles))

    story.append(Paragraph(
        'The following are confirmed for Part 1 but not yet designed in detail. '
        'Do not implement until explicitly scoped.',
        styles['body']
    ))
    story.append(Spacer(1, 6))

    story.append(header_table(
        ['Item', 'Notes'],
        [
            ['The Vanished People\'s name', 'Undecided - placeholder needed during implementation'],
            ['The mysterious document', 'Note, book, diary - form undecided'],
            ['Vanished People remnants', 'Artefacts, ruins, materials, writings - detail TBD in content phase'],
            ['The unknown being', 'Deliberate narrative mystery - do not resolve in Part 1'],
            ['Villages, outpost, port town', 'World locations - detail TBD in content phase'],
            ['The Farlands', 'Rumour and atmosphere only in Part 1, not accessible'],
            ['Tavern name', 'TBD'],
            ['Kingdom coin name', 'TBD'],
            ['Save system technical detail', 'Format and serialisation TBD in Phase 6'],
            ['Combat detail', 'Scoped to Phase 5'],
            ['Crafting', 'Not in Part 1'],
            ['Day/night cycle', 'Not in Part 1'],
            ['The prequel', 'Long-term vision, post-Part 3'],
        ],
        styles,
        col_widths=[avail * 0.38, avail * 0.62],
    ))

    story.append(Spacer(1, 12))
    story.append(rule(color=COL_MUTED, thickness=0.4))
    story.append(Paragraph(
        'Mexveng Design Session &nbsp;|&nbsp; June 2026 &nbsp;|&nbsp; Designed by ojsy-hr &nbsp;|&nbsp; Implemented in Java',
        styles['footer']
    ))

    def on_page(canvas, doc):
        if doc.page == 1:
            draw_cover(canvas, doc)
        else:
            canvas.saveState()
            canvas.setFont('Helvetica', 7.5)
            canvas.setFillColor(COL_MUTED)
            canvas.drawString(MARGIN, 10 * mm, 'Mexveng - Game Design Session')
            canvas.drawRightString(PAGE_W - MARGIN, 10 * mm, f'Page {doc.page - 1}')
            canvas.restoreState()

    doc.build(story, onFirstPage=on_page, onLaterPages=on_page)
    print("PDF generated successfully.")


build_pdf('mexveng-design-session.pdf')