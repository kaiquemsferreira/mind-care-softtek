package com.softtek.mindcareapp.di

import android.content.Context
import androidx.room.Room
import com.softtek.mindcareapp.data.local.AppDatabase
import com.softtek.mindcareapp.data.local.MoodDao
import com.softtek.mindcareapp.data.local.ProgressDao
import com.softtek.mindcareapp.data.local.PsychosocialDao
import com.softtek.mindcareapp.data.prefs.AnonIdStore
import com.softtek.mindcareapp.data.repository.MoodRepository
import com.softtek.mindcareapp.data.repository.ProgressRepository
import com.softtek.mindcareapp.data.repository.PsychosocialRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // --- Database ---
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "mindcare.db")
            .fallbackToDestructiveMigration()
            .build()

    // --- DAOs ---
    @Provides fun provideMoodDao(db: AppDatabase): MoodDao = db.moodDao()
    @Provides fun provideProgressDao(db: AppDatabase): ProgressDao = db.progressDao()
    @Provides fun providePsychosocialDao(db: AppDatabase): PsychosocialDao = db.psychosocialDao()

    // --- Repositories ---
    @Provides
    @Singleton
    fun provideMoodRepository(
        dao: MoodDao,
        anonIdStore: AnonIdStore
    ): MoodRepository = MoodRepository(dao, anonIdStore)

    @Provides
    @Singleton
    fun provideProgressRepository(
        dao: ProgressDao,
        anonIdStore: AnonIdStore
    ): ProgressRepository = ProgressRepository(dao, anonIdStore)

    @Provides
    @Singleton
    fun providePsychosocialRepository(
        dao: PsychosocialDao
    ): PsychosocialRepository = PsychosocialRepository(dao)
}
