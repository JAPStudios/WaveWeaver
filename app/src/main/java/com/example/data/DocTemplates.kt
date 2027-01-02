package com.example.data

data class DocTemplate(
    val id: String,
    val label: String,
    val title: String,
    val html: String,
    val previewLineWidths: List<Float>
)

object DocTemplates {
    val all: List<DocTemplate> = listOf(
        DocTemplate(
            id = "blank",
            label = "Blank document",
            title = "Untitled document",
            html = "",
            previewLineWidths = emptyList()
        ),
        DocTemplate(
            id = "short-story",
            label = "Short story",
            title = "Short story",
            html = "<h1>Short story</h1><p><em>A working title</em></p><p><br></p><p>Open on a single, concrete image — a room, a gesture, a sound. Give us the time of day and the weather, then let the character want something they cannot name.</p><p><br></p><p>The turn: something small goes wrong. The scene ends before it is resolved.</p>",
            previewLineWidths = listOf(0.58f, 0.94f, 0.90f, 0.86f, 0.92f, 0.64f)
        ),
        DocTemplate(
            id = "poem",
            label = "Poem",
            title = "Poem",
            html = "<h1>Poem</h1><p><br></p><p>The first line arrives whole —<br>the second one answers it.<br>Leave the third line short.</p><p><br></p><p>Break where the breath breaks,<br>not where the sentence does.</p>",
            previewLineWidths = listOf(0.46f, 0.62f, 0.38f, 0.58f, 0.44f, 0.30f)
        ),
        DocTemplate(
            id = "essay",
            label = "Essay",
            title = "Essay",
            html = "<h1>Essay</h1><p><br></p><p><strong>Thesis.</strong> State the claim in one sentence you would defend out loud.</p><p><br></p><h2>First movement</h2><p>The evidence, then the objection, then why the objection fails.</p><p><br></p><h2>Second movement</h2><p>Widen the frame. What does the claim change if it is true?</p>",
            previewLineWidths = listOf(0.70f, 0.96f, 0.92f, 0.88f, 0.94f, 0.60f)
        ),
        DocTemplate(
            id = "chapter",
            label = "Chapter outline",
            title = "Chapter outline",
            html = "<h1>Chapter outline</h1><p><br></p><p><strong>POV:</strong> </p><p><strong>Setting:</strong> </p><p><strong>Wants:</strong> </p><p><strong>Obstacle:</strong> </p><p><br></p><h2>Beats</h2><ol><li>Opening image</li><li>Inciting incident</li><li>Turn</li><li>Exit line</li></ol>",
            previewLineWidths = listOf(0.52f, 0.88f, 0.84f, 0.90f, 0.46f)
        ),
        DocTemplate(
            id = "letter",
            label = "Letter",
            title = "Letter",
            html = "<p>Dear —,</p><p><br></p><p>I have been meaning to write this for longer than I would like to admit.</p><p><br></p><p>With love,<br>—</p>",
            previewLineWidths = listOf(0.40f, 0.92f, 0.88f, 0.84f, 0.36f)
        )
    )

    val languages = listOf(
        "English", "Spanish", "French", "German", "Italian",
        "Portuguese", "Japanese", "Korean", "Chinese", "Arabic", "Hindi"
    )

    val storyTypes = listOf(
        "Novel", "Novella", "Short Story", "Fanfiction", "Poetry", "Non-fiction"
    )
}
