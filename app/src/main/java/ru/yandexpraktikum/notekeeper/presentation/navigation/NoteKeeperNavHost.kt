package ru.yandexpraktikum.notekeeper.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.yandexpraktikum.add_note.presentation.AddNoteScreen
import ru.yandexpraktikum.add_note.presentation.AddNoteViewModel
import ru.yandexpraktikum.all_notes.presentation.AllNotesScreen
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModel
import ru.yandexpraktikum.notekeeper.di.AppComponent

@Composable
fun NoteKeeperNavHost(
    appContainer: AppComponent,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.AllNotes.route
    ) {
        composable(route = Screen.AllNotes.route) {
            var allNotesContainer by remember { mutableStateOf<Any?>(null) }
            DisposableEffect(Unit) {
                allNotesContainer = appContainer.getAllNoteSubcomponent().create()
                onDispose {
                    allNotesContainer = null
                }
            }
            val vm: AllNotesViewModel = viewModel(
                factory = appContainer.getAllNoteSubcomponent().create().allNoteViewModelFactory()
            )
            AllNotesScreen(
                viewModel = vm,
                onAddNoteClick = {
                    navController.navigate(Screen.AddNote.route)
                }
            )
        }
        composable(route = Screen.AddNote.route) {
            var addNoteComponent by remember { mutableStateOf<Any?>(null) }
            DisposableEffect(Unit) {
                addNoteComponent = appContainer.getAddNoteSubcomponent().create()
                onDispose {
                    addNoteComponent = null
                }
            }
            val vm: AddNoteViewModel = viewModel(
                factory = appContainer.getAddNoteSubcomponent().create().addNoteViewModelFactory()
            )
            AddNoteScreen(
                viewModel = vm,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}