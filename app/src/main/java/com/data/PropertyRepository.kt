package com.data

import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await
import model.Property

class PropertyRepository {

    private val propertiesRef =
        FirebaseDatabase
            .getInstance()
            .getReference("properties")

    suspend fun getProperties(): Result<List<Property>> {

        return try {

            val snapshot =
                propertiesRef.get().await()

            val result =
                snapshot.children.mapNotNull { child ->

                    val property =
                        child.getValue(Property::class.java)

                    property?.copy(
                        id = child.key ?: ""
                    )
                }

            Result.success(result)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun getProperty(
        propertyId: String
    ): Result<Property?> {

        return try {

            if (propertyId.isBlank()) {
                return Result.failure(
                    Exception("Property ID is empty.")
                )
            }

            val snapshot =
                propertiesRef
                    .child(propertyId)
                    .get()
                    .await()

            if (!snapshot.exists()) {
                return Result.success(null)
            }

            val property =
                snapshot.getValue(Property::class.java)

            Result.success(
                property?.copy(
                    id = snapshot.key ?: propertyId
                )
            )

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun addProperty(
        property: Property
    ): Result<Unit> {

        return try {

            val key =
                propertiesRef.push().key
                    ?: return Result.failure(
                        Exception("Unable to generate property ID.")
                    )

            val propertyWithId =
                property.copy(id = key)

            propertiesRef
                .child(key)
                .setValue(propertyWithId)
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun deleteProperty(
        propertyId: String
    ): Result<Unit> {

        return try {

            propertiesRef
                .child(propertyId)
                .removeValue()
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}
