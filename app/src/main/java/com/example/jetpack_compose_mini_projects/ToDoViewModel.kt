package com.example.jetpack_compose_mini_projects

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ToDoViewModel : ViewModel() {

    private var _toDoList = MutableLiveData<List<ToDoItem>>()
    val todoList: LiveData<List<ToDoItem>> = _toDoList

    fun getAllToDo() {
        _toDoList.value = ToDoManager.getAllToDo().reversed()
    }

    fun deleteToDo(id: Int) {
        ToDoManager.deleteToDo(id)
        getAllToDo()
    }

    fun addToDo(title: String) {
        if (title.isBlank()) return

        ToDoManager.addToDo(title)
        getAllToDo()
    }
}