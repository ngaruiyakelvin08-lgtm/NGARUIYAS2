package model


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class UserRepository {

    private val auth = FirebaseAuth.getInstance()

    private val database = FirebaseDatabase.getInstance()

    private val usersReference =
        database.getReference("users")


    // =====================================================
    // GET CURRENT USER ID
    // =====================================================

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }


    // =====================================================
    // CHECK LOGIN STATUS
    // =====================================================

    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }


    // =====================================================
    // SAVE USER PROFILE
    // =====================================================

    suspend fun saveUser(
        user: User
    ): Result<Unit> {

        return try {

            usersReference
                .child(user.uid)
                .setValue(user)
                .await()

            Result.success(Unit)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // GET USER PROFILE
    // =====================================================

    suspend fun getUser(): Result<User> {

        return try {

            val uid =
                auth.currentUser?.uid
                    ?: return Result.failure(
                        Exception(
                            "No authenticated user."
                        )
                    )

            val snapshot =
                usersReference
                    .child(uid)
                    .get()
                    .await()

            val user =
                snapshot.getValue(User::class.java)

            if (user == null) {

                Result.failure(
                    Exception(
                        "User profile not found."
                    )
                )

            } else {

                Result.success(user)
            }

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // UPDATE USER PROFILE
    // =====================================================

    suspend fun updateUser(
        name: String,
        phone: String,
        profileImageUrl: String
    ): Result<Unit> {

        return try {

            val uid =
                auth.currentUser?.uid
                    ?: return Result.failure(
                        Exception(
                            "No authenticated user."
                        )
                    )

            val updates =
                mapOf<String, Any>(
                    "fullName" to name.trim(),
                    "phone" to phone.trim(),
                    "profileImageUrl" to profileImageUrl
                )

            usersReference
                .child(uid)
                .updateChildren(updates)
                .await()

            Result.success(Unit)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // UPDATE PHONE
    // =====================================================

    suspend fun updatePhone(
        phone: String
    ): Result<Unit> {

        return try {

            val uid =
                auth.currentUser?.uid
                    ?: return Result.failure(
                        Exception(
                            "No authenticated user."
                        )
                    )

            usersReference
                .child(uid)
                .child("phone")
                .setValue(phone.trim())
                .await()

            Result.success(Unit)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // UPDATE PROFILE IMAGE
    // =====================================================

    suspend fun updateProfileImage(
        imageUrl: String
    ): Result<Unit> {

        return try {

            val uid =
                auth.currentUser?.uid
                    ?: return Result.failure(
                        Exception(
                            "No authenticated user."
                        )
                    )

            usersReference
                .child(uid)
                .child("profileImageUrl")
                .setValue(imageUrl)
                .await()

            Result.success(Unit)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }


    // =====================================================
    // LOGOUT
    // =====================================================

    fun logout() {
        auth.signOut()
    }
}