package com.github.Evplefth.todo;

public class Task {
    private int id;
    private String description;
    private boolean isCompleted;

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.isCompleted = false;
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return isCompleted; }

    public void markAsCompleted() { this.isCompleted = true; }

    @Override
    public String toString() {
        return String.format("Task{id=%d, description='%s', isCompleted=%b}",
                              id, description, isCompleted);
    }

    // // Quick test
    // public static void main(String[] args) {
    //     Task t = new Task(1, "Finish Day 1 setup");
    //     System.out.println(t);
    // }
}
