/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coachmeai;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class NhiemVuUI extends JPanel {
    private JPanel taskListPanel;
    private JLabel studentLabel;
    private RoundButton addTaskButton;
    private List<String[]> tasks;

    public NhiemVuUI() {
        setLayout(new BorderLayout());

        studentLabel = new JLabel("Mã học viên: HV0123");
        studentLabel.setFont(new Font("Arial", Font.BOLD, 16));
        studentLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(studentLabel, BorderLayout.NORTH);

        tasks = getSampleTasks();
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));
        updateTaskList();

        JScrollPane scrollPane = new JScrollPane(taskListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);

        addTaskButton = new RoundButton("C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\he.png", 45);
        addTaskButton.setFont(new Font("Arial", Font.BOLD, 20));
        addTaskButton.setPreferredSize(new Dimension(50, 50));
        addTaskButton.setFocusPainted(false);
        addTaskButton.setBackground(Color.BLACK);
        addTaskButton.setForeground(Color.WHITE);
        addTaskButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
        addTaskButton.addActionListener(e -> addNewTask());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addTaskButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void updateTaskList() {
        taskListPanel.removeAll();
        for (String[] task : tasks) {
            taskListPanel.add(createTaskCard(task));
            taskListPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Khoảng cách giữa các thẻ
        }
        taskListPanel.revalidate();
        taskListPanel.repaint();
    }

    private JPanel createTaskCard(String[] taskData) {
        JPanel card = new JPanel();
        card.setLayout(new GridLayout(6, 1));
        card.setBackground(new Color(220, 235, 245));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1, true)));
        card.setPreferredSize(new Dimension(300, 240));
        card.setMaximumSize(new Dimension(300, 240));

        JLabel titleLabel = new JLabel("Nhiệm vụ: " + taskData[0]);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel subjectLabel = new JLabel("Môn học: " + taskData[1]);
        JLabel timeLabel = new JLabel("Thời gian: " + taskData[2]);
        JLabel descriptionLabel = new JLabel("Nhiệm vụ: " + taskData[3]);
        JLabel noteLabel = new JLabel("Ghi chú: " + taskData[4]);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton viewButton = new JButton("Xem chi tiết");
        JButton deleteButton = new JButton("Xóa");

        deleteButton.addActionListener(e -> {
            tasks.remove(taskData);
            updateTaskList();
        });

        viewButton.setPreferredSize(new Dimension(100, 30));
        deleteButton.setPreferredSize(new Dimension(100, 30));
        
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);

        card.add(titleLabel);
        card.add(subjectLabel);
        card.add(timeLabel);
        card.add(descriptionLabel);
        card.add(noteLabel);
        card.add(buttonPanel);

        return card;
    }

    private void addNewTask() {
        String[] newTask = {"Nhiệm vụ mới", "Toán", "14:00 - 16:00", "Làm bài tập", "Không có ghi chú"};
        tasks.add(newTask);
        updateTaskList();
    }

    private List<String[]> getSampleTasks() {
        List<String[]> sampleTasks = new ArrayList<>();
        sampleTasks.add(new String[]{"Nhiệm vụ 1", "Toán", "08:00 - 10:00", "Làm bài tập", "Không có ghi chú"});
        sampleTasks.add(new String[]{"Nhiệm vụ 2", "Lý", "10:30 - 12:00", "Ôn tập chương 3", "Mang theo vở ghi"});
        sampleTasks.add(new String[]{"Nhiệm vụ 3", "Hóa", "13:00 - 15:00", "Làm thí nghiệm", "Mang theo kính bảo hộ"});
        return sampleTasks;
    }

    public JPanel getPanel() {
        return this;
    }

    
}

