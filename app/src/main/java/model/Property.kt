package model

data class Property(
    val id: String = "",
    val title: String = "",
    val location: String = "",
    val description: String = "",
    val price: String = "",
    val type: String = "",
    val imageUrl: String = "",
    val verified: Boolean = false,
    val sellerId: String = "",
    val createdAt: Long = 0L
)