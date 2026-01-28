package ru.yandexpraktikum.all_notes.di

import dagger.Component
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModelFactory
import ru.yandexpraktikum.core.di.CoreComponent

@AllNoteScope
@Component(
    modules = [AllNoteModule::class],
    dependencies = [CoreComponent::class]
)
interface AllNoteComponent {

    fun allNoteViewModelFactory() : AllNotesViewModelFactory

    @Component.Factory
    interface Factory {
        fun create(coreComponent: CoreComponent) : AllNoteComponent
    }
}