package ru.yandexpraktikum.notekeeper.di

import android.content.Context
import dagger.Module
import dagger.Provides
import ru.yandexpraktikum.core.di.CoreComponent
import ru.yandexpraktikum.core.di.DaggerCoreComponent
import javax.inject.Singleton

@Module
class AppModule {

    @Provides
    fun provideCoreComponent(context: Context) : CoreComponent =
        DaggerCoreComponent.factory().create(context)

    @Provides
    fun provideComponentProvider(coreComponent : CoreComponent) : ComponentProvider =
        ComponentProvider(coreComponent)

}