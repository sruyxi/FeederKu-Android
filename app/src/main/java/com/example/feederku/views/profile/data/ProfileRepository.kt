package com.example.feederku.views.profile.data

import android.content.Context
import android.net.Uri
import com.example.feederku.FeederkuApp
import com.example.feederku.R
import com.example.feederku.views.profile.model.DonationHistory
import com.example.feederku.views.profile.model.FeedingHistory
import com.example.feederku.views.profile.model.ProfileUser
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileRepository {
    companion object {
        private const val PREF_NAME = "feederku_user_prefs"
        private const val KEY_NAME = "name"
        private const val KEY_USERNAME = "username"
        private const val KEY_BIO = "bio"
        private const val KEY_PHONE = "phone"
        private const val KEY_PRIMARY_AREA = "primary_area"
        private const val KEY_PROFILE_URI = "profile_uri"
        private const val KEY_CATS_FED = "cats_fed"
        private const val KEY_LOCATIONS = "locations"
        private const val KEY_CATS_ADOPTED = "cats_adopted"

        private val prefs by lazy {
            try {
                FeederkuApp.instance.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            } catch (e: Exception) {
                null
            }
        }

        private fun loadInitialUser(): ProfileUser {
            val firebaseUser = FirebaseAuth.getInstance().currentUser
            val defaultName = firebaseUser?.displayName?.ifBlank { null } ?: "Sarah Anderson"
            val defaultUsername = "@" + (firebaseUser?.email?.substringBefore("@") ?: "sarahfeeder")
            val defaultBio = "Animal lover | Jakarta stray feeder since 2023 🐾"
            val defaultPhone = "+62 812-3456-7890"
            val defaultArea = "Indonesia (All Countries)"

            val name = prefs?.getString(KEY_NAME, defaultName) ?: defaultName
            val username = prefs?.getString(KEY_USERNAME, defaultUsername) ?: defaultUsername
            val bio = prefs?.getString(KEY_BIO, defaultBio) ?: defaultBio
            val phone = prefs?.getString(KEY_PHONE, defaultPhone) ?: defaultPhone
            val primaryArea = prefs?.getString(KEY_PRIMARY_AREA, defaultArea) ?: defaultArea
            val uriString = prefs?.getString(KEY_PROFILE_URI, null)
            val profileUri = uriString?.let { Uri.parse(it) }

            val catsFed = prefs?.getInt(KEY_CATS_FED, 12) ?: 12
            val locations = prefs?.getInt(KEY_LOCATIONS, 5) ?: 5
            val catsAdopted = prefs?.getInt(KEY_CATS_ADOPTED, 2) ?: 2

            return ProfileUser(
                name = name,
                username = username,
                bio = bio,
                phone = phone,
                primaryArea = primaryArea,
                catsFed = catsFed,
                locations = locations,
                catsAdopted = catsAdopted,
                imageRes = R.drawable.profile_circle,
                profileUri = profileUri
            )
        }

        private val _currentUser = MutableStateFlow(loadInitialUser())
        val currentUser: StateFlow<ProfileUser> = _currentUser.asStateFlow()

        fun updateUser(
            name: String,
            username: String,
            bio: String,
            phone: String,
            primaryArea: String,
            profileUri: Uri?
        ) {
            _currentUser.update {
                it.copy(
                    name = name,
                    username = username,
                    bio = bio,
                    phone = phone,
                    primaryArea = primaryArea,
                    profileUri = profileUri ?: it.profileUri
                )
            }

            prefs?.edit()?.apply {
                putString(KEY_NAME, name)
                putString(KEY_USERNAME, username)
                putString(KEY_BIO, bio)
                putString(KEY_PHONE, phone)
                putString(KEY_PRIMARY_AREA, primaryArea)
                profileUri?.let { putString(KEY_PROFILE_URI, it.toString()) }
                apply()
            }
        }

        fun updateStats(catsFed: Int, locations: Int, catsAdopted: Int) {
            _currentUser.update {
                it.copy(
                    catsFed = catsFed,
                    locations = locations,
                    catsAdopted = catsAdopted
                )
            }
            prefs?.edit()?.apply {
                putInt(KEY_CATS_FED, catsFed)
                putInt(KEY_LOCATIONS, locations)
                putInt(KEY_CATS_ADOPTED, catsAdopted)
                apply()
            }
        }
    }

    fun getUser(): ProfileUser = _currentUser.value

    fun getFeedingHistory() = emptyList<FeedingHistory>()

    fun getDonationHistory() = emptyList<DonationHistory>()
}
