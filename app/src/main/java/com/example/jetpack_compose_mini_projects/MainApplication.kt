package com.example.jetpack_compose_mini_projects

import android.app.Application
import androidx.room.Room
import com.example.jetpack_compose_mini_projects.db.ToDoDatabase

class MainApplication : Application (){

    companion object {
        lateinit var toDoDatabase: ToDoDatabase
    }

    override fun onCreate() {
        super.onCreate()

        toDoDatabase = Room.databaseBuilder(applicationContext,
            ToDoDatabase::class.java,
            ToDoDatabase.NAME).build()
    }

}