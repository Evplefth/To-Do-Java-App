package com.github.Evplefth.todo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    public void addTask(String description) {
        int id = tasks.size() + 1;
        Task newTask = new Task(id, description);
        tasks.add(newTask);
        System.out.println("Added: " + newTask);
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void markTaskDone(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markAsCompleted();
                System.out.println("Marked as done: " + task);
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public void deleteTask(int id) {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task task = it.next();
            if (task.getId() == id) {
                it.remove();
                System.out.println("Deleted: " + task);
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    // --- Methods for GUI ---

    // Return the last added task
    public Task getLastTask() {
        if (tasks.isEmpty()) return null;
        return tasks.get(tasks.size() - 1);
    }

    // Get a task by its index (for JList selection)
    public Task getTaskByIndex(int index) {
        if (index < 0 || index >= tasks.size()) return null;
        return tasks.get(index);
    }

    // Return all tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // --- Quick test in console ---
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.addTask("Finish Day 2 setup");
        manager.addTask("Test task listing");
        manager.listTasks();
        manager.markTaskDone(1);
        manager.listTasks();
        manager.deleteTask(2);
        manager.listTasks();
    }
}
