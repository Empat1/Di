package ru.yandexpraktikum.all_notes.di

import dagger.Binds
import dagger.Module
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteInteractor
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteInteractorImpl
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesInteractor
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesInteractorImpl
import ru.yandexpraktikum.core.data.repository.NotesRepositoryImpl
import ru.yandexpraktikum.core.domain.repository.NotesRepository

@Module
interface AllNoteModule {

    @Binds
    @AllNoteScope
    fun binDeleteNoteInteractorImp(impl: DeleteNoteInteractorImpl) : DeleteNoteInteractor

    @Binds
    @AllNoteScope
    fun bindFetchAllNotesInteractor(impl: FetchAllNotesInteractorImpl) : FetchAllNotesInteractor
}