package com.example.jetpack_compose_mini_projects

import java.time.Instant
import java.util.Date

object ToDoManager {

    private var _toDoList = mutableListOf<ToDoItem>()

    fun getAllToDo(): List<ToDoItem> {
        return _toDoList.toList()
    }

    fun deleteToDo(id: Int): Unit {
        _toDoList.removeIf { it.id == id }
    }

    fun addToDo(title: String) {
        _toDoList.add(ToDoItem(System.currentTimeMillis().toInt(),
            title, Date.from(Instant.now())))
    }

}