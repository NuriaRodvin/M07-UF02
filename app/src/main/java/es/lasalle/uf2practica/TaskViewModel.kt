package es.lasalle.uf2practica

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {
    var tasks by mutableStateOf(listOf<Task>())
        private set
    
    var showAddDialog by mutableStateOf(false)
        private set
    
    private var nextId = 1
    
    fun addTask(title: String) {
        if (title.isNotBlank()) {
            tasks = tasks + Task(id = nextId++, title = title.trim())
        }
        showAddDialog = false
    }
    
    fun toggleTask(taskId: Int) {
        tasks = tasks.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }
    
    fun deleteTask(taskId: Int) {
        tasks = tasks.filter { it.id != taskId }
    }
    
    fun showAddTaskDialog() {
        showAddDialog = true
    }
    
    fun hideAddTaskDialog() {
        showAddDialog = false
    }
    
    fun getPendingTasksCount(): Int {
        return tasks.count { !it.isCompleted }
    }
}