package com.goldsanchez.apuestatotal.di

import android.content.Context
import androidx.room.Room
import com.goldsanchez.apuestatotal.data.local.BetDao
import com.goldsanchez.apuestatotal.data.local.BetDatabase
import com.goldsanchez.apuestatotal.data.remote.BetApiService
import com.goldsanchez.apuestatotal.data.repository.BetRepositoryImpl
import com.goldsanchez.apuestatotal.domain.repository.BetRepository
import com.goldsanchez.apuestatotal.domain.usecase.DeleteAllBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetEventsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.PlaceBetUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBetDatabase(@ApplicationContext context: Context): BetDatabase {
        return Room.databaseBuilder(
            context,
            BetDatabase::class.java,
            "bet_database"
        ).build()
    }

    @Provides
    fun provideBetDao(database: BetDatabase): BetDao = database.betDao

    @Provides
    @Singleton
    fun provideBetApiService(): BetApiService {
        return Retrofit.Builder()
            .baseUrl("https://api.npoint.io/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BetApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideBetRepository(betDao: BetDao, apiService: BetApiService): BetRepository {
        return BetRepositoryImpl(betDao, apiService)
    }

    @Provides
    fun provideGetEventsUseCase(repository: BetRepository) = GetEventsUseCase(repository)

    @Provides
    fun provideGetBetsUseCase(repository: BetRepository) = GetBetsUseCase(repository)

    @Provides
    fun providePlaceBetUseCase(repository: BetRepository) = PlaceBetUseCase(repository)

    @Provides
    fun provideDeleteAllBetsUseCase(repository: BetRepository) = DeleteAllBetsUseCase(repository)
}
