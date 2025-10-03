package com.github.Evplefth.todo;

import javax.swing.*;
import java.awt.*;


public class GUI {

    private TaskManager manager;
    private JFrame frame;

    private JTextField taskInput;
    private JButton addButton;
    private JButton completeButton;
    private JButton deleteButton;
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;

    // Constructor — all setup goes here
    public GUI() {
        manager = new TaskManager();

        frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);

        // --- Add GUI components ---
        taskInput = new JTextField();
        addButton = new JButton("Add Task");
        completeButton = new JButton("Complete Task");
        deleteButton = new JButton("Delete Task");

        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Panel to hold input + buttons
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.add(taskInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Panel for complete + delete buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout());
        bottomPanel.add(completeButton);
        bottomPanel.add(deleteButton);

        // Add components to frame
        frame.setLayout(new BorderLayout());
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);

        // --- Add button functionality ---
        addButton.addActionListener(e -> {
            String desc = taskInput.getText();
            if (!desc.isEmpty()) {
                manager.addTask(desc);
                taskListModel.addElement(formatTask(manager.getLastTask()));
                taskInput.setText("");
            }
        });

        completeButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                int taskId = manager.getTaskByIndex(index).getId();
                manager.markTaskDone(taskId);
                refreshTaskList();
            }
        });

        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                int taskId = manager.getTaskByIndex(index).getId();
                manager.deleteTask(taskId);
                refreshTaskList();
            }
        });
    }

    // Helper to format task for display
    private String formatTask(Task task) {
        return "ID " + task.getId() + " - " + task.getDescription() + 
               (task.isCompleted() ? " [Completed]" : "");
    }

    // Refresh the JList after changes
    private void refreshTaskList() {
        taskListModel.clear();
        for (Task task : manager.getAllTasks()) {
            taskListModel.addElement(formatTask(task));
        }
    }

   
}
