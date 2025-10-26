package com.example.jetpack_compose_mini_projects.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.jetpack_compose_mini_projects.ToDoItem

@Dao
interface ToDoDAO {

    @Query("SELECT * FROM TODOITEM")
    fun getAllToDo() : LiveData<List<ToDoItem>>

    @Query("DELETE from TODOITEM where :id = id")
    fun deleteToDo(id: Int)

    @Insert
    fun addToDo(todo : ToDoItem)

}