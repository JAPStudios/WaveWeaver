export const TEMPLATES = [
    {
        id: "blank",
        label: "Blank document",
        title: "Untitled document",
        html: "",
        lines: [],
    },
    {
        id: "short-story",
        label: "Short story",
        title: "Short story",
        html:
            "<h1>Short story</h1><p><em>A working title</em></p><p><br></p><p>Open on a single, concrete image — a room, a gesture, a sound. Give us the time of day and the weather, then let the character want something they cannot name.</p><p><br></p><p>The turn: something small goes wrong. The scene ends before it is resolved.</p>",
        lines: [58, 94, 90, 86, 92, 64],
    },
    {
        id: "poem",
        label: "Poem",
        title: "Poem",
        html:
            "<h1>Poem</h1><p><br></p><p>The first line arrives whole —<br>the second one answers it.<br>Leave the third line short.</p><p><br></p><p>Break where the breath breaks,<br>not where the sentence does.</p>",
        lines: [46, 62, 38, 58, 44, 30],
    },
    {
        id: "essay",
        label: "Essay",
        title: "Essay",
        html:
            "<h1>Essay</h1><p><br></p><p><strong>Thesis.</strong> State the claim in one sentence you would defend out loud.</p><p><br></p><h2>First movement</h2><p>The evidence, then the objection, then why the objection fails.</p><p><br></p><h2>Second movement</h2><p>Widen the frame. What does the claim change if it is true?</p>",
        lines: [70, 96, 92, 88, 94, 60],
    },
    {
        id: "chapter",
        label: "Chapter outline",
        title: "Chapter outline",
        html:
            "<h1>Chapter outline</h1><p><br></p><p><strong>POV:</strong> </p><p><strong>Setting:</strong> </p><p><strong>Wants:</strong> </p><p><strong>Obstacle:</strong> </p><p><br></p><h2>Beats</h2><ol><li>Opening image</li><li>Inciting incident</li><li>Turn</li><li>Exit line</li></ol>",
        lines: [52, 88, 84, 90, 46],
    },
    {
        id: "letter",
        label: "Letter",
        title: "Letter",
        html:
            "<p>Dear —,</p><p><br></p><p>I have been meaning to write this for longer than I would like to admit.</p><p><br></p><p>With love,<br>—</p>",
        lines: [40, 92, 88, 84, 36],
    },
];

export const getTemplate = (id) => TEMPLATES.find((t) => t.id === id) || TEMPLATES[0];