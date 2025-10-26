package com.example.jetpack_compose_mini_projects

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.Instant
import java.util.Date

class ToDoViewModel : ViewModel() {

    val todoDao = MainApplication.toDoDatabase.getToDoDao()
    val todoList: LiveData<List<ToDoItem>> = todoDao.getAllToDo()

    fun deleteToDo(id: Int) {
        viewModelScope.launch (Dispatchers.IO) {
            todoDao.deleteToDo(id)
        }
    }

    fun addToDo(title: String) {
        if (title.isBlank()) return

        viewModelScope.launch (Dispatchers.IO) {
            todoDao.addToDo(ToDoItem(title = title, createAt = Date.from(Instant.now())))
        }
    }
}