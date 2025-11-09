/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coachmeai;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

public class TaskPanel extends JPanel {
    private JPanel taskListPanel;
    private JLabel studentLabel;
    private JButton addButton;
    private List<String> sampleTasks;

    public TaskPanel() {
        setLayout(new BorderLayout());
        studentLabel = new JLabel("Mã học viên: HV0123");
        studentLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(studentLabel, BorderLayout.NORTH);

        // Panel chứa danh sách nhiệm vụ
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(taskListPanel);
        add(scrollPane, BorderLayout.CENTER);

        // Dữ liệu mẫu
        sampleTasks = new ArrayList<>();
        sampleTasks.add("Môn học: Toán\nThời gian: 10:00 AM\nNhiệm vụ: Giải bài tập\nGhi chú: Bài số 5-10");
        sampleTasks.add("Môn học: Văn\nThời gian: 2:00 PM\nNhiệm vụ: Viết văn\nGhi chú: Chủ đề tự do");
        sampleTasks.add("Môn học: Lý\nThời gian: 4:00 PM\nNhiệm vụ: Làm thí nghiệm\nGhi chú: Định luật Ohm");
        sampleTasks.add("Môn học: Toán\nThời gian: 10:00 AM\nNhiệm vụ: Giải bài tập\nGhi chú: Bài số 5-10");
        sampleTasks.add("Môn học: Văn\nThời gian: 2:00 PM\nNhiệm vụ: Viết văn\nGhi chú: Chủ đề tự do");
        sampleTasks.add("Môn học: Lý\nThời gian: 4:00 PM\nNhiệm vụ: Làm thí nghiệm\nGhi chú: Định luật Ohm");

        loadTasks();

        // Nút thêm nhiệm vụ
        addButton = new JButton("+");
        addButton.setFont(new Font("Arial", Font.BOLD, 20));
        addButton.setPreferredSize(new Dimension(50, 50));
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Thêm nhiệm vụ mới");
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadTasks() {
        taskListPanel.removeAll();
        for (String task : sampleTasks) {
            taskListPanel.add(createTaskPanel(task));
        }
        taskListPanel.revalidate();
        taskListPanel.repaint();
    }

    private JPanel createTaskPanel(String taskInfo) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(400, 150));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        panel.setBackground(new Color(200, 220, 240));

        JLabel titleLabel = new JLabel("Nhiệm vụ", SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titleLabel, BorderLayout.NORTH);

        JTextArea textArea = new JTextArea(taskInfo);
        textArea.setEditable(false);
        textArea.setBackground(new Color(200, 220, 240));
        panel.add(textArea, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton viewButton = new JButton("Xem chi tiết");
        JButton deleteButton = new JButton("Xóa");
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Quản lý Nhiệm Vụ");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.add(new TaskPanel());
        frame.setVisible(true);
    }
}

