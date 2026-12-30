package com.learnova.heritage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.learnova.heritage.data.HeritageCategory
import com.learnova.heritage.data.UserProgressStore
import com.learnova.heritage.ui.screens.ExploreScreen
import com.learnova.heritage.ui.screens.HomeScreen
import com.learnova.heritage.ui.screens.QuizScreen
import com.learnova.heritage.ui.screens.RegisterScreen
import com.learnova.heritage.ui.screens.SavedScreen
import com.learnova.heritage.ui.screens.SiteDetailScreen
import com.learnova.heritage.ui.screens.SplashScreen
import com.learnova.heritage.ui.screens.WelcomeScreen
import com.learnova.heritage.ui.theme.LearnovaTheme
import kotlinx.coroutines.launch

private enum class TopTab(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Home", Icons.Default.Home),
    EXPLORE("explore", "Explore", Icons.Default.Explore),
    QUIZ("quiz", "Quiz", Icons.Default.Quiz),
    SAVED("saved", "Saved", Icons.Default.Bookmark)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val progressStore = UserProgressStore(applicationContext)

        setContent {
            LearnovaTheme {
                var showSplash by remember { mutableStateOf(true) }
                val hasSeenWelcome by progressStore.hasSeenWelcome.collectAsState(initial = false)
                val isRegistered by progressStore.isRegistered.collectAsState(initial = false)
                val scope = rememberCoroutineScope()

                when {
                    showSplash -> SplashScreen(onFinished = { showSplash = false })
                    !hasSeenWelcome -> WelcomeScreen(
                        onGetStarted = { scope.launch { progressStore.setWelcomeSeen() } }
                    )
                    !isRegistered -> RegisterScreen(
                        onRegisterSuccess = { name, email ->
                            scope.launch { progressStore.registerUser(name, email) }
                        }
                    )
                    else -> LearnovaMainScaffold(progressStore = progressStore)
                }
            }
        }
    }
}

@Composable
private fun LearnovaMainScaffold(progressStore: UserProgressStore) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()
    val bookmarkedIds by progressStore.bookmarkedIds.collectAsState(initial = emptySet())
    val learnedIds by progressStore.learnedIds.collectAsState(initial = emptySet())
    val bestQuizScore by progressStore.bestQuizScore.collectAsState(initial = 0)
    var exploreCategory by remember { mutableStateOf<HeritageCategory?>(null) }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in TopTab.entries.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    TopTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                if (tab == TopTab.EXPLORE) {
                                    exploreCategory = null
                                }
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TopTab.HOME.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(TopTab.HOME.route) {
                HomeScreen(
                    learnedIds = learnedIds,
                    bookmarkedIds = bookmarkedIds,
                    bestQuizScore = bestQuizScore,
                    onItemClick = { id -> navController.navigate("detail/$id") },
                    onToggleBookmark = { id -> scope.launch { progressStore.toggleBookmark(id) } },
                    onCategoryClick = { category ->
                        exploreCategory = category
                        navController.navigate(TopTab.EXPLORE.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                        }
                    },
                    onStartQuiz = {
                        navController.navigate(TopTab.QUIZ.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(TopTab.EXPLORE.route) {
                ExploreScreen(
                    initialCategory = exploreCategory,
                    learnedIds = learnedIds,
                    bookmarkedIds = bookmarkedIds,
                    onItemClick = { id -> navController.navigate("detail/$id") },
                    onToggleBookmark = { id -> scope.launch { progressStore.toggleBookmark(id) } }
                )
            }
            composable(TopTab.QUIZ.route) {
                QuizScreen(
                    bestScore = bestQuizScore,
                    onQuizCompleted = { score ->
                        scope.launch { progressStore.updateBestQuizScore(score) }
                    }
                )
            }
            composable(TopTab.SAVED.route) {
                SavedScreen(
                    bookmarkedIds = bookmarkedIds,
                    learnedIds = learnedIds,
                    onItemClick = { id -> navController.navigate("detail/$id") },
                    onToggleBookmark = { id -> scope.launch { progressStore.toggleBookmark(id) } }
                )
            }
            composable("detail/{siteId}") { entry ->
                val siteId = entry.arguments?.getString("siteId") ?: return@composable
                SiteDetailScreen(
                    siteId = siteId,
                    isBookmarked = siteId in bookmarkedIds,
                    isLearned = siteId in learnedIds,
                    onBack = { navController.popBackStack() },
                    onToggleBookmark = { scope.launch { progressStore.toggleBookmark(siteId) } },
                    onToggleLearned = { scope.launch { progressStore.toggleLearned(siteId) } }
                )
            }
        }
    }
}
