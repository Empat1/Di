package ru.yandexpraktikum.add_note.di

import dagger.Component
import dagger.Subcomponent
import ru.yandexpraktikum.add_note.presentation.AddNoteViewModelFactory

import ru.yandexpraktikum.core.di.CoreComponent
@AddNoteScope
@Subcomponent(
    modules = [AddNoteModule::class],
)
interface AddNoteSubcomponent {

    fun addNoteViewModelFactory(): AddNoteViewModelFactory

    @Subcomponent.Factory
    interface Factory {
        fun create(): AddNoteSubcomponent
    }
}