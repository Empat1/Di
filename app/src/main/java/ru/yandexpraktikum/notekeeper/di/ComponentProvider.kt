package ru.yandexpraktikum.notekeeper.di

import ru.yandexpraktikum.add_note.di.AddNoteComponent
import ru.yandexpraktikum.add_note.di.DaggerAddNoteComponent
import ru.yandexpraktikum.all_notes.di.AllNoteComponent
import ru.yandexpraktikum.all_notes.di.DaggerAllNoteComponent
import ru.yandexpraktikum.core.di.CoreComponent

class ComponentProvider(
    private val coreComponent: CoreComponent
) {

    private var allNotesComponent: AllNoteComponent? = null
    private var addNoteComponent: AddNoteComponent? = null

    fun initAllNotesComponent(): AllNoteComponent {
        if (allNotesComponent == null) {
            allNotesComponent = DaggerAllNoteComponent.factory()
                .create(coreComponent)
        }
        return allNotesComponent ?: throw IllegalStateException("AllNotesComponent failed to initialize")
    }

    fun initAddNoteComponent(): AddNoteComponent {
        if (addNoteComponent == null) {
            addNoteComponent = DaggerAddNoteComponent.factory()
                .create(coreComponent)
        }
        return addNoteComponent ?: throw IllegalStateException("AddNoteComponent failed to initialize")
    }

    fun clearAllNotesComponent() {
        allNotesComponent = null
    }

    fun clearAddNoteComponent() {
        addNoteComponent = null
    }
}