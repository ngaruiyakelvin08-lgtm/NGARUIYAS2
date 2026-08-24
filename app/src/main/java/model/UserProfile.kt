package model

data class UserProfile(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = "buyer",
    val profileImage: String = "",
    val createdAt: Long = 0L
)



