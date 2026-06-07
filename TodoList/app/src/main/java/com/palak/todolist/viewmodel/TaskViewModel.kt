package com.palak.todolist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.palak.todolist.data.room_db.TaskDatabase
import com.palak.todolist.data.room_db.TaskItem
import com.palak.todolist.repo.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application){
    private val daoInstance = TaskDatabase.getDatabase(application).taskDao()

    private val repository = TaskRepository(daoInstance)

    val allTasks : StateFlow<List<TaskItem>> = repository.getAllTasks().stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000),emptyList())

    fun addTask(task:TaskItem){
        viewModelScope.launch {
            repository.insert(task)
        }
    }

    fun update(task:TaskItem){
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun delete(task: TaskItem){
        viewModelScope.launch {
            repository.delete(task)
        }
    }
}