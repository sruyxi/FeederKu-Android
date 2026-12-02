package com.example.feederku.views.profile.data

import android.net.Uri
import com.example.feederku.R
import com.example.feederku.views.profile.model.DonationHistory
import com.example.feederku.views.profile.model.FeedingHistory
import com.example.feederku.views.profile.model.ProfileUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileRepository {
    companion object {
        private val _currentUser = MutableStateFlow(
            ProfileUser(
                name = "Sarah Anderson",
                username = "@sarahfeeder",
                bio = "Animal lover | Jakarta stray feeder since 2023 🐾",
                phone = "+62 812-3456-7890",
                primaryArea = "Indonesia (All Countries)",
                catsFed = 0,
                locations = 0,
                catsAdopted = 0,
                imageRes = R.drawable.profile_circle,
                profileUri = null
            )
        )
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
        }
    }

    fun getUser(): ProfileUser = _currentUser.value

    fun getFeedingHistory() = emptyList<FeedingHistory>()

    fun getDonationHistory() = emptyList<DonationHistory>()
}
