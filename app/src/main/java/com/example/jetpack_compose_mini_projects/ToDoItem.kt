package com.example.jetpack_compose_mini_projects

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity
data class ToDoItem(
    @PrimaryKey(autoGenerate = true)
    var id : Int = 0,
    var title : String,
    var createAt : Date
)

