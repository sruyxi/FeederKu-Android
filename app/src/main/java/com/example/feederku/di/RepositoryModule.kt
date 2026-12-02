package com.example.feederku.di

import com.example.feederku.views.community.data.ChatRepository
import com.example.feederku.views.community.data.FirebaseChatRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindChatRepository(
        impl: FirebaseChatRepository
    ): ChatRepository
}
