package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data object LibraryRoute

@Serializable
data class StoryInfoRoute(val docId: String? = null)

@Serializable
data class ReadRoute(val workId: String)

@Serializable
data class EditorRoute(val docId: String)
