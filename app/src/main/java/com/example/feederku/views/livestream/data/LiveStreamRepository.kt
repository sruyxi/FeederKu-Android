package com.example.feederku.views.livestream.data

import com.example.feederku.model.LiveStream
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

object LiveStreamRepository {
    private val db: FirebaseFirestore
        get() = FirebaseFirestore.getInstance()

    val recentStreams: Flow<List<LiveStream>> = callbackFlow {
        val listener = db.collection("live_streams")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(
                        listOf(
                            LiveStream("1", "Feeding Block B Cats", "John Doe", 142),
                            LiveStream("2", "Karawaci Feeding", "Joce", 40)
                        )
                    )
                    return@addSnapshotListener
                }
                val streams = snapshot?.documents?.map { doc ->
                    LiveStream(
                        id = doc.id,
                        title = doc.getString("title").orEmpty(),
                        streamerName = doc.getString("streamerName").orEmpty(),
                        viewerCount = doc.getLong("viewerCount")?.toInt() ?: 100,
                        isLive = doc.getBoolean("isLive") ?: true,
                        category = doc.getString("category").orEmpty()
                    )
                }.orEmpty()

                if (streams.isEmpty()) {
                    trySend(
                        listOf(
                            LiveStream("1", "Feeding Block B Cats", "John Doe", 142),
                            LiveStream("2", "Karawaci Feeding", "Joce", 40)
                        )
                    )
                } else {
                    trySend(streams)
                }
            }
        awaitClose { listener.remove() }
    }

    suspend fun addStream(title: String, streamerName: String, category: String = "Feeding") {
        try {
            val data = hashMapOf(
                "title" to title,
                "streamerName" to streamerName,
                "viewerCount" to (50..500).random(),
                "isLive" to true,
                "category" to category,
                "timestamp" to FieldValue.serverTimestamp()
            )
            db.collection("live_streams").add(data).await()
        } catch (_: Exception) {}
    }
}
