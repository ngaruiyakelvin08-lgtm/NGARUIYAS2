package model

data class UserModel(

    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val profileImage: String = "",
    val role: String = "buyer",
    val createdAt: Long = 0L
)

