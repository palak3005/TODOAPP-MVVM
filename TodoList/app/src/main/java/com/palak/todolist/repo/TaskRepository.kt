package com.palak.todolist.repo

import com.palak.todolist.data.room_db.Dao
import com.palak.todolist.data.room_db.TaskItem
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: Dao) {
    fun getAllTasks(): Flow<List<TaskItem>>{
       return dao.getAllTasks()
    }
    suspend fun insert(task:TaskItem)=dao.insert(task)
    suspend fun update(task:TaskItem)=dao.update(task)
    suspend fun delete(task: TaskItem) = dao.delete(task)
}