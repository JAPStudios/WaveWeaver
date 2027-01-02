package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.credentials.CredentialManager
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.ui.auth.AuthGateScreen
import com.example.ui.auth.attemptAutoSignIn
import com.example.ui.navigation.EditorRoute
import com.example.ui.navigation.HomeRoute
import com.example.ui.navigation.LibraryRoute
import com.example.ui.navigation.ReadRoute
import com.example.ui.navigation.StoryInfoRoute
import com.example.ui.screens.editor.EditorScreen
import com.example.ui.screens.editor.EditorViewModel
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.home.HomeViewModel
import com.example.ui.screens.library.LibraryScreen
import com.example.ui.screens.library.LibraryViewModel
import com.example.ui.screens.read.ReadScreen
import com.example.ui.screens.read.ReadViewModel
import com.example.ui.screens.story.StoryInfoScreen
import com.example.ui.screens.story.StoryInfoViewModel
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.HomeBackground
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.WaveWeaverTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

private data class TopTab(
    val route: Any,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topTabs = listOf(
    TopTab(HomeRoute, R.string.nav_home, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "tab_home"),
    TopTab(LibraryRoute, R.string.nav_library, Icons.Rounded.LibraryBooks, Icons.Outlined.LibraryBooks, "tab_library"),
    TopTab(StoryInfoRoute(), R.string.nav_write, Icons.Rounded.Edit, Icons.Outlined.Edit, "tab_write")
)

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        val container = (application as WaveWeaverApplication).container

        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            val useRail = windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact

            WaveWeaverTheme {
                WaveWeaverApp(
                    container = container,
                    useRail = useRail
                )
            }
        }
    }
}

@Composable
private fun WaveWeaverApp(
    container: AppContainer,
    useRail: Boolean
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = { currentUser = Firebase.auth.currentUser },
            onUnauthenticated = { /* Public Home & Read shelves remain accessible */ },
            scope = scope
        )
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination

    val isTopLevel = currentDest?.hasRoute(HomeRoute::class) == true ||
        currentDest?.hasRoute(LibraryRoute::class) == true

    val navigateToTopTab: (TopTab) -> Unit = { tab ->
        if (tab.route is StoryInfoRoute) {
            navController.navigate(StoryInfoRoute(docId = null))
        } else {
            navController.navigate(tab.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Scaffold(
        containerColor = HomeBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (isTopLevel && !useRail) {
                NavigationBar(
                    containerColor = SurfaceElevated,
                    contentColor = TextPrimary
                ) {
                    topTabs.forEach { tab ->
                        val selected = when (tab.route) {
                            is HomeRoute -> currentDest?.hasRoute(HomeRoute::class) == true
                            is LibraryRoute -> currentDest?.hasRoute(LibraryRoute::class) == true
                            else -> false
                        }
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateToTopTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes)
                                )
                            },
                            label = { Text(stringResource(tab.labelRes)) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = DocsOnPrimary,
                                selectedTextColor = DocsBlue,
                                indicatorColor = DocsBlue,
                                unselectedIconColor = TextMuted,
                                unselectedTextColor = TextMuted
                            ),
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isTopLevel && useRail) {
                NavigationRail(
                    containerColor = SurfaceElevated,
                    contentColor = TextPrimary
                ) {
                    topTabs.forEach { tab ->
                        val selected = when (tab.route) {
                            is HomeRoute -> currentDest?.hasRoute(HomeRoute::class) == true
                            is LibraryRoute -> currentDest?.hasRoute(LibraryRoute::class) == true
                            else -> false
                        }
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateToTopTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes)
                                )
                            },
                            label = { Text(stringResource(tab.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = DocsOnPrimary,
                                selectedTextColor = DocsBlue,
                                indicatorColor = DocsBlue,
                                unselectedIconColor = TextMuted,
                                unselectedTextColor = TextMuted
                            ),
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }

            NavHost(
                navController = navController,
                startDestination = HomeRoute,
                modifier = Modifier.weight(1f)
            ) {
                composable<HomeRoute> {
                    val vm: HomeViewModel = viewModel(
                        factory = HomeViewModel.Factory(container.documentRepository)
                    )
                    HomeScreen(
                        viewModel = vm,
                        currentUser = currentUser,
                        onOpenWork = { workId -> navController.navigate(ReadRoute(workId)) },
                        onStartStory = { navController.navigate(StoryInfoRoute(docId = null)) }
                    )
                }

                composable<LibraryRoute> {
                    val user = currentUser
                    if (user == null) {
                        AuthGateScreen(
                            title = "Sign in to your library",
                            description = "Your drafts sync privately to your Google account and published stories appear online for every WaveWeaver reader.",
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                        )
                    } else {
                        key(user.uid) {
                            val vm: LibraryViewModel = viewModel(
                                key = "library_${user.uid}",
                                factory = LibraryViewModel.Factory(user.uid, container.documentRepository)
                            )
                            LibraryScreen(
                                viewModel = vm,
                                onOpenEditor = { docId -> navController.navigate(EditorRoute(docId)) },
                                onOpenStoryInfo = { docId -> navController.navigate(StoryInfoRoute(docId)) }
                            )
                        }
                    }
                }

                composable<ReadRoute> { entry ->
                    val route = entry.toRoute<ReadRoute>()
                    val vm: ReadViewModel = viewModel(
                        key = "read_${route.workId}",
                        factory = ReadViewModel.Factory(route.workId, container.documentRepository)
                    )
                    ReadScreen(
                        viewModel = vm,
                        currentUserId = currentUser?.uid,
                        onBack = { navController.popBackStack() },
                        onWriteStory = { navController.navigate(StoryInfoRoute(docId = null)) },
                        onEditStory = { docId -> navController.navigate(EditorRoute(docId)) }
                    )
                }

                composable<StoryInfoRoute> { entry ->
                    val route = entry.toRoute<StoryInfoRoute>()
                    val user = currentUser
                    if (user == null) {
                        AuthGateScreen(
                            title = "Sign in to publish",
                            description = "Sign in with Google to save story details, manage chapters, and publish your story live on WaveWeaver.",
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                        )
                    } else {
                        key(user.uid) {
                            val vm: StoryInfoViewModel = viewModel(
                                key = "story_${user.uid}_${route.docId ?: "new"}",
                                factory = StoryInfoViewModel.Factory(
                                    route.docId,
                                    container.documentRepository
                                )
                            )
                            StoryInfoScreen(
                                viewModel = vm,
                                onBack = { navController.popBackStack() },
                                onOpenEditor = { docId -> navController.navigate(EditorRoute(docId)) },
                                onDeleted = {
                                    navController.navigate(LibraryRoute) {
                                        popUpTo(LibraryRoute) { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }

                composable<EditorRoute> { entry ->
                    val route = entry.toRoute<EditorRoute>()
                    val user = currentUser
                    if (user == null) {
                        AuthGateScreen(
                            title = "Sign in to edit",
                            description = "Sign in with Google to open and edit your cloud-synced WaveWeaver documents.",
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                        )
                    } else {
                        key(user.uid) {
                            val vm: EditorViewModel = viewModel(
                                key = "editor_${user.uid}_${route.docId}",
                                factory = EditorViewModel.Factory(route.docId, container.documentRepository)
                            )
                            EditorScreen(
                                viewModel = vm,
                                onBack = { navController.popBackStack() },
                                onOpenEditor = { newId ->
                                    navController.navigate(EditorRoute(newId)) {
                                        popUpTo(EditorRoute(route.docId)) { inclusive = true }
                                    }
                                },
                                onOpenStoryInfo = { docId -> navController.navigate(StoryInfoRoute(docId)) },
                                onDeleted = {
                                    navController.navigate(LibraryRoute) {
                                        popUpTo(LibraryRoute) { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
