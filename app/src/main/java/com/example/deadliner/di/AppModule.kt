package com.example.deadliner.di

import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.example.deadliner.data.local.IdeaDatabase
import com.example.deadliner.data.repository.IdeaRepository
import com.example.deadliner.data.repository.SettingsRepository
import com.example.deadliner.ui.IdeasViewModel
import com.example.deadliner.data.auth.FirebaseAuthRepository
import com.example.deadliner.data.repository.TaskRepositoryImpl
import com.example.deadliner.domain.usecase.SaveTaskUseCase
import com.example.deadliner.domain.usecase.DeleteTaskUseCase
import com.example.deadliner.domain.auth.AuthRepository
import com.example.deadliner.domain.repository.TaskRepository
import com.example.deadliner.notifications.StudyNotificationHelper
import com.example.deadliner.ui.AuthViewModel
import com.example.deadliner.ui.TasksViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

private val android.content.Context.settingsStore by preferencesDataStore(name = "settings")

val appModule = module {
    single { androidContext().settingsStore }
    single { SettingsRepository(get()) }
    single { Room.databaseBuilder(androidContext(), IdeaDatabase::class.java, "ideas.db").build() }
    single { get<IdeaDatabase>().ideas() }
    single { IdeaRepository(get(), get()) }
    viewModel { IdeasViewModel(get()) }
    single<AuthRepository> {
        FirebaseAuthRepository(
            firebaseAuth = get(),
            firestore = get()
        )
    }
    single<TaskRepository> {
        TaskRepositoryImpl(
            db = get(),
            auth = get()
        )
    }

    single {
        StudyNotificationHelper(androidContext())
    }

    factory { SaveTaskUseCase(get()) }
    factory { DeleteTaskUseCase(get()) }

    viewModel {
        AuthViewModel(authRepository = get())
    }

    viewModel {
        TasksViewModel(
            repository = get(),
            settings = get(),
            saveTask = get(),
            deleteTask = get(),
            notificationHelper = get(),
            analytics = get()
        )
    }

}