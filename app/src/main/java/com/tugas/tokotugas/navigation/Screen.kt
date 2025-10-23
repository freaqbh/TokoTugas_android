package com.tugas.tokotugas.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object Home : Screen("home")
    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: String) = "task_detail/$taskId"
    }
    object Chat : Screen("chat")
    object ChatDetail : Screen("chat_detail/{userId}") {
        fun createRoute(userId: String) = "chat_detail/$userId"
    }
    object Profile : Screen("profile")
    object UserProfile : Screen("user_profile/{userId}") {
        fun createRoute(userId: String) = "user_profile/$userId"
    }
    object PostTask : Screen("post_task")
}

