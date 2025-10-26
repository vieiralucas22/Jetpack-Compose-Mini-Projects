package com.example.jetpack_compose_mini_projects.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.jetpack_compose_mini_projects.ToDoItem

@Database(entities = [ToDoItem::class], version = 1)
@TypeConverters(DateConverter::class)
abstract class ToDoDatabase : RoomDatabase(){
    companion object {
        const val NAME = "ToDo_DB"
    }

    abstract fun getToDoDao() : ToDoDAO
}