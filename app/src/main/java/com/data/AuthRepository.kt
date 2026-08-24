package com.data



import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await
import model.User

class AuthRepository {

    private val auth =
        FirebaseAuth.getInstance()

    private val database =
        FirebaseDatabase.getInstance()

    private val usersReference =
        database.getReference("users")


    // =====================================================
    // REGISTER USER
    // =====================================================

    suspend fun registerUser(
        name: String,
        email: String,
        password: String,
        phone: String = ""
    ): Result<User> {

        return try {

            // -------------------------------------------------
            // CREATE FIREBASE AUTH ACCOUNT
            // -------------------------------------------------

            val authResult =
                auth.createUserWithEmailAndPassword(
                    email.trim(),
                    password
                ).await()

            val firebaseUser =
                authResult.user
                    ?: return Result.failure(
                        Exception(
                            "Firebase could not create the account."
                        )
                    )

            // -------------------------------------------------
            // CREATE USER PROFILE
            // -------------------------------------------------

            val user = User(
                uid = firebaseUser.uid,
                fullName = name.trim(),
                email = email.trim(),
                phone = phone.trim(),
                profileImageUrl = "",
                accountType = "buyer",
                createdAt = System.currentTimeMillis()
            )

            // -------------------------------------------------
            // SAVE PROFILE TO REALTIME DATABASE
            // -------------------------------------------------

            usersReference
                .child(firebaseUser.uid)
                .setValue(user)
                .await()

            // -------------------------------------------------
            // RETURN USER
            // -------------------------------------------------

            Result.success(user)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // LOGIN
    // =====================================================

    suspend fun loginUser(
        email: String,
        password: String
    ): Result<String> {

        return try {

            val authResult =
                auth.signInWithEmailAndPassword(
                    email.trim(),
                    password
                ).await()

            val firebaseUser =
                authResult.user
                    ?: return Result.failure(
                        Exception(
                            "Firebase could not sign in the user."
                        )
                    )

            Result.success(
                firebaseUser.uid
            )

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // CURRENT USER
    // =====================================================

    fun getCurrentUser() =
        auth.currentUser


    // =====================================================
    // CURRENT USER ID
    // =====================================================

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }


    // =====================================================
    // CHECK LOGIN STATUS
    // =====================================================

    fun isLoggedIn(): Boolean {
        return auth.currentUser != null
    }


    // =====================================================
    // LOGOUT
    // =====================================================

    fun logout() {
        auth.signOut()
    }
}