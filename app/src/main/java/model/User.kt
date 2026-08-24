package model

data class User(

    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val profileImageUrl: String = "",
    val accountType: String = "buyer",
    val createdAt: Long = 0L
)