package com.example.todolist.data.model

import com.example.todolist.domain.model.TodoItem
import com.google.gson.annotations.SerializedName

data class TodoItemDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("isCompleted") val isCompleted: Boolean
)

fun TodoItemDto.toDomain(): TodoItem = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)
