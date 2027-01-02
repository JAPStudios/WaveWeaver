package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class StoryPart(
    val title: String = "Untitled Story Part",
    val updatedAt: String = ""
)

@Keep
@IgnoreExtraProperties
data class StoryDocument(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "Untitled document",
    val content: String = "",
    val template: String = "blank",
    val wordCount: Int = 0,
    val starred: Boolean = false,
    val description: String = "",
    val language: String = "English",
    val storyType: String = "",
    val tags: String = "",
    val copyright: String = "All Rights Reserved",
    val mature: Boolean = false,
    val completed: Boolean = false,
    val published: Boolean = false,
    val authorName: String = "",
    val coverUrl: String = "",
    val parts: List<StoryPart> = emptyList(),
    @ServerTimestamp val lastOpened: Timestamp? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
