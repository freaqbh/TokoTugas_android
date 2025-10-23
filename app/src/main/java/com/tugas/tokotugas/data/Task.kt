package com.tugas.tokotugas.data

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val budget: Int,
    val deadline: String,
    val location: String,
    val clientName: String,
    val clientAvatar: String,
    val imageUrl: String? = null,
    val isPopular: Boolean = false,
    val totalBidders: Int = 0
)

data class Category(
    val id: String,
    val name: String,
    val icon: String
)

data class User(
    val id: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val location: String,
    val bio: String? = null,
    val skills: List<String> = emptyList(),
    val experience: List<Experience> = emptyList(),
    val avatarUrl: String? = null,
    val rating: Float = 0f,
    val completedTasks: Int = 0
)

data class Experience(
    val title: String,
    val description: String,
    val duration: String
)

data class ChatMessage(
    val id: String,
    val senderId: String,
    val receiverId: String,
    val message: String,
    val timestamp: Long,
    val isFile: Boolean = false,
    val fileUrl: String? = null
)

data class Conversation(
    val id: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val lastMessage: String,
    val lastMessageTime: Long,
    val unreadCount: Int = 0
)

