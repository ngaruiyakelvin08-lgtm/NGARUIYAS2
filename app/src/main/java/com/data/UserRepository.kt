package com.data



import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import model.UserProfile

class UserRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun createUserProfile(
        name: String,
        phone: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {

        val currentUser = auth.currentUser

        if (currentUser == null) {
            onError(
                Exception("No authenticated user found.")
            )
            return
        }

        val userProfile = UserProfile(
            uid = currentUser.uid,
            name = name.trim(),
            email = currentUser.email ?: "",
            phone = phone.trim(),
            role = "buyer"
        )

        firestore
            .collection("users")
            .document(currentUser.uid)
            .set(userProfile)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }

    fun getCurrentUserProfile(
        onSuccess: (UserProfile) -> Unit,
        onError: (Exception) -> Unit
    ) {

        val currentUser = auth.currentUser

        if (currentUser == null) {
            onError(
                Exception("No authenticated user found.")
            )
            return
        }

        firestore
            .collection("users")
            .document(currentUser.uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    val profile =
                        document.toObject(UserProfile::class.java)

                    if (profile != null) {
                        onSuccess(profile)
                    } else {
                        onError(
                            Exception("Unable to read user profile.")
                        )
                    }

                } else {

                    onError(
                        Exception("User profile does not exist.")
                    )
                }
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }

    fun updateUserProfile(
        name: String,
        phone: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {

        val currentUser = auth.currentUser

        if (currentUser == null) {
            onError(
                Exception("No authenticated user found.")
            )
            return
        }

        val updates = mapOf(
            "name" to name.trim(),
            "phone" to phone.trim()
        )

        firestore
            .collection("users")
            .document(currentUser.uid)
            .update(updates)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }
}