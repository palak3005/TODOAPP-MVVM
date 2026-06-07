package com.palak.todolist.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

@Suppress("UNCHECKED_CAST")
class TaskViewModelFactory(private val application: Application) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
       if(modelClass.isAssignableFrom(TaskViewModel::class.java)){
           return TaskViewModel(application) as T
       }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}