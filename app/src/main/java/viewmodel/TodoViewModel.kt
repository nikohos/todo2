package fi.oamk.todo2.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.oamk.todo2.model.Todo
import fi.oamk.todo2.model.TodosApi
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {
    // A state-aware list of Todo objects
    var todos = mutableStateListOf<Todo>()
        private set

    init {
        getTodosList()
    }

    private fun getTodosList() {
        viewModelScope.launch {
            try {
                val todosApi = TodosApi.getInstance()
                val fetchedTodos = todosApi.getTodos()
                todos.clear()
                todos.addAll(fetchedTodos)
            } catch (e: Exception) {
                Log.d("TODOVIEWMODEL", "Error: ${e.message}")
            }
        }
    }
}