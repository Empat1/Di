package ru.yandexpraktikum.all_notes.di

import dagger.Subcomponent
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModelFactory

@AllNoteScope
@Subcomponent(
    modules = [AllNoteModule::class]
)
interface AllNoteSubcomponent {

    fun allNoteViewModelFactory() : AllNotesViewModelFactory

    @Subcomponent.Factory
    interface Factory {
        fun create() : AllNoteSubcomponent
    }
}