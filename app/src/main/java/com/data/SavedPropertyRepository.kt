package com.data


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class SavedPropertyRepository {

    private val auth =
        FirebaseAuth.getInstance()

    private val savedPropertiesRef =
        FirebaseDatabase
            .getInstance()
            .getReference("savedProperties")

    // =====================================================
    // SAVE
    // =====================================================

    suspend fun saveProperty(
        propertyId: String
    ): Result<Unit> {

        return try {

            val user =
                auth.currentUser
                    ?: return Result.failure(
                        Exception(
                            "No signed-in Firebase user."
                        )
                    )

            if (propertyId.isBlank()) {
                return Result.failure(
                    Exception(
                        "Property ID is empty."
                    )
                )
            }

            savedPropertiesRef
                .child(user.uid)
                .child(propertyId)
                .setValue(true)
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    // =====================================================
    // REMOVE
    // =====================================================

    suspend fun removeProperty(
        propertyId: String
    ): Result<Unit> {

        return try {

            val user =
                auth.currentUser
                    ?: return Result.failure(
                        Exception(
                            "No signed-in Firebase user."
                        )
                    )

            savedPropertiesRef
                .child(user.uid)
                .child(propertyId)
                .removeValue()
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    // =====================================================
    // CHECK ONE PROPERTY
    // =====================================================

    suspend fun isPropertySaved(
        propertyId: String
    ): Result<Boolean> {

        return try {

            val user =
                auth.currentUser
                    ?: return Result.success(false)

            val snapshot =
                savedPropertiesRef
                    .child(user.uid)
                    .child(propertyId)
                    .get()
                    .await()

            Result.success(
                snapshot.exists()
            )

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    // =====================================================
    // GET ALL SAVED PROPERTY IDS
    // =====================================================

    suspend fun getSavedPropertyIds():
            Result<List<String>> {

        return try {

            val user =
                auth.currentUser
                    ?: return Result.failure(
                        Exception(
                            "No signed-in Firebase user."
                        )
                    )

            val snapshot =
                savedPropertiesRef
                    .child(user.uid)
                    .get()
                    .await()

            val ids =
                snapshot.children
                    .mapNotNull { child ->
                        child.key
                    }

            Result.success(ids)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}
