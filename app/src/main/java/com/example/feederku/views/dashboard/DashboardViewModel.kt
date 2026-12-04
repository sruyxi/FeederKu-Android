package com.example.feederku.views.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feederku.repository.DashboardRepository
import com.example.feederku.views.dashboard.model.DashboardTab
import com.example.feederku.views.dashboard.model.DashboardUiState
import com.example.feederku.views.profile.data.ProfileRepository
import com.example.feederku.views.community.data.FirebaseChatRepository
import com.example.feederku.views.livestream.data.LiveStreamRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update

class DashboardViewModel(
    private val repository: DashboardRepository = DashboardRepository()
) : ViewModel() {

    private val chatRepository = FirebaseChatRepository(
        FirebaseAuth.getInstance(),
        FirebaseFirestore.getInstance()
    )

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        fetchDashboardData()
        ProfileRepository.currentUser
            .onEach { user ->
                _uiState.update { 
                    it.copy(
                        userName = user.name,
                        impactStats = com.example.feederku.model.ImpactStat(
                            catsFed = user.catsFed,
                            locations = user.locations,
                            activeVolunteers = user.catsAdopted
                        )
                    )
                }
            }
            .launchIn(viewModelScope)

        chatRepository.observePosts("default_group")
            .onEach { posts ->
                if (posts.isNotEmpty()) {
                    _uiState.update { it.copy(feedPosts = posts) }
                }
            }
            .launchIn(viewModelScope)

        LiveStreamRepository.recentStreams
            .onEach { streams ->
                _uiState.update { it.copy(recentStreams = streams) }
            }
            .launchIn(viewModelScope)
    }

    fun fetchDashboardData() {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val currentUser = FirebaseAuth.getInstance().currentUser
            val profileUser = ProfileRepository.currentUser.value
            val displayName = profileUser.name.ifBlank {
                currentUser?.displayName?.ifBlank { null }
                    ?: currentUser?.email?.substringBefore("@")
                    ?: "Feeder"
            }

            _uiState.update { currentState ->
                currentState.copy(
                    userName = displayName,
                    userTitle = "Certified Stray Protector",
                    recentStreams = currentState.recentStreams,
                    impactStats = com.example.feederku.model.ImpactStat(
                        catsFed = profileUser.catsFed,
                        locations = profileUser.locations,
                        activeVolunteers = profileUser.catsAdopted
                    ),
                    feedPosts = if (currentState.feedPosts.isEmpty()) listOf(repository.getRecentFeed()) else currentState.feedPosts,
                    isLoading = false
                )
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(isLoading = false, errorMessage = e.localizedMessage ?: "Terjadi kesalahan")
            }
        }
    }

    fun onSearchQueryChange(value: String) {
        _uiState.update { it.copy(searchQuery = value) }
    }

    fun onTabSelected(tab: DashboardTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }
}
