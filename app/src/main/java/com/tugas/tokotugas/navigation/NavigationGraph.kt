@file:OptIn(ExperimentalMaterial3Api::class)

package com.tugas.tokotugas.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tugas.tokotugas.screens.*
import com.tugas.tokotugas.ui.theme.Primary
import com.tugas.tokotugas.ui.theme.TextSecondary

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(
        route = Screen.Home.route,
        title = "Beranda",
        icon = Icons.Default.Home
    )

    object Chat : BottomNavItem(
        route = Screen.Chat.route,
        title = "Pesan",
        icon = Icons.Default.ChatBubble
    )

    object PostTask : BottomNavItem(
        route = Screen.PostTask.route,
        title = "Posting",
        icon = Icons.Default.Add
    )

    object Profile : BottomNavItem(
        route = Screen.Profile.route,
        title = "Profil",
        icon = Icons.Default.Person
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TokoTugasApp() {
    val navController = rememberNavController()
    var isLoggedIn by remember { mutableStateOf(false) }

    if (!isLoggedIn) {
        // Auth Flow
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        isLoggedIn = true
                    },
                    onNavigateToSignUp = {
                        navController.navigate(Screen.SignUp.route)
                    }
                )
            }

            composable(Screen.SignUp.route) {
                SignUpScreen(
                    onSignUpSuccess = {
                        isLoggedIn = true
                    },
                    onNavigateToLogin = {
                        navController.popBackStack()
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    } else {
        // Main App Flow
        MainScreenWithBottomBar(navController)
    }
}

@Composable
fun MainScreenWithBottomBar(navController: NavHostController) {
    val bottomNavItems = listOf(
        BottomNavItem.Home,
        BottomNavItem.Chat,
        BottomNavItem.PostTask,
        BottomNavItem.Profile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // Determine if bottom bar should be shown
    val showBottomBar = currentDestination?.route in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val isSelected = currentDestination?.hierarchy?.any { it.route == item.route } == true

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title
                                )
                            },
                            label = {
                                Text(
                                    text = item.title,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Primary,
                                selectedTextColor = Primary,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor = Primary.copy(alpha = 0.1f)
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Home Screen
            composable(Screen.Home.route) {
                HomeScreen(
                    onTaskClick = { taskId ->
                        navController.navigate(Screen.TaskDetail.createRoute(taskId))
                    },
                    onCategoryClick = { category ->
                        // Handle category filter
                    },
                    onProfileClick = {
                        navController.navigate(Screen.Profile.route)
                    }
                )
            }

            // Task Detail Screen
            composable(
                route = Screen.TaskDetail.route,
                arguments = listOf(
                    navArgument("taskId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
                TaskDetailScreen(
                    taskId = taskId,
                    onBack = { navController.popBackStack() },
                    onContactClient = {
                        navController.navigate(Screen.ChatDetail.createRoute("user1"))
                    },
                    onPlaceBid = {
                        // Handle bid placed
                    },
                    onClientProfileClick = {
                        navController.navigate(Screen.UserProfile.createRoute("user1"))
                    }
                )
            }

            // Chat Screen
            composable(Screen.Chat.route) {
                ChatScreen(
                    onConversationClick = { userId ->
                        navController.navigate(Screen.ChatDetail.createRoute(userId))
                    }
                )
            }

            // Chat Detail Screen (placeholder)
            composable(
                route = Screen.ChatDetail.route,
                arguments = listOf(
                    navArgument("userId") { type = NavType.StringType }
                )
            ) {
                // TODO: Implement ChatDetailScreen
                ChatScreen(onConversationClick = { })
            }

            // Post Task Screen (placeholder)
            composable(Screen.PostTask.route) {
                // TODO: Implement PostTaskScreen
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Posting Tugas Baru") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Primary,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) { paddingValues ->
                    // Placeholder
                    Text(
                        "Posting Tugas Screen - Coming Soon",
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }

            // Profile Screen
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onEditProfile = {
                        // Handle edit profile
                    },
                    onLogout = {
                        // Handle logout
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            // User Profile Screen (placeholder)
            composable(
                route = Screen.UserProfile.route,
                arguments = listOf(
                    navArgument("userId") { type = NavType.StringType }
                )
            ) {
                // TODO: Implement detailed user profile view
                ProfileScreen(
                    onEditProfile = { },
                    onLogout = { navController.popBackStack() }
                )
            }
        }
    }
}

