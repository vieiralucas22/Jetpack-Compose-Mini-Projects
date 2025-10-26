package com.example.jetpack_compose_mini_projects

import java.time.Instant
import java.util.Date

data class ToDoItem(
    var id : Int,
    var title : String,
    var createAt : Date
)

