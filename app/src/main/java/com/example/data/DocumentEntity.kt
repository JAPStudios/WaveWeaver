package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
data class StoryPart(
    val title: String = "Untitled Story Part",
    val updatedAt: String = ""
)

@Entity(tableName = "documents")
data class DocumentEntity(
    @PrimaryKey val id: String,
    val title: String = "Untitled document",
    val content: String = "",
    val template: String = "blank",
    val wordCount: Int = 0,
    val starred: Boolean = false,
    val lastOpened: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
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
    val partsJson: String = "[]"
)
