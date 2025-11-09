/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coachmeai;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.text.BadLocationException;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;
import org.json.JSONObject;

/**
 *
 * @author Do Tuong Minh
 */
public class ChatTool extends JFrame {

    String defaultAIAvatar = "https://link-to-default-ai-avatar.png";
    String defaultUserAvatar = "https://link-to-default-user-avatar.png";

    private JTextPane chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatTool() {
        setTitle("Chat Tool");
        setSize(300, 400);
        setLocationRelativeTo(null);
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Khu vực chat
        chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setContentType("text/html"); // Hỗ trợ HTML để hiển thị avatar và định dạng
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // Khu vực nhập liệu
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Gửi");
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        // Xử lý sự kiện gửi tin nhắn
        sendButton.addActionListener(e -> sendMessageToAI());
        inputField.addActionListener(e -> sendMessageToAI());

        // Lời chào đầu tiên của AI
        appendMessage("AI", "Chào bạn! Tôi có thể giúp gì cho bạn hôm nay?", Color.LIGHT_GRAY, "https://link-to-ai-avatar.png");

        setVisible(true);
    }

    private void appendMessage(String sender, String message, Color bgColor, String avatarUrl) {
        String alignment = sender.equals("Bạn") ? "flex-end" : "flex-start";
        System.out.println(alignment);
        String avatar = sender.equals("Bạn") ? "" : String.format(
                "<img src='%s' style='width:40px;height:40px;border-radius:50%%;margin-right:10px;'>",
                avatarUrl
        );

        String formattedMessage = String.format(
                "<div style='display:flex;flex-direction:column;align-items:%s;margin:10px;width:100%%;'> <div style='display:flex;align-items:center;'> %s<b style='font-size:14px;'>%s</b> </div> <div style='background-color:%s;color:#000;padding:10px;border-radius:10px; max-width:60%%;margin-top:5px;'> %s </div> </div>",
                alignment,
                avatar,
                sender,
                String.format("rgb(%d,%d,%d)", bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue()),
                message
        );

        try {
            HTMLEditorKit editorKit = (HTMLEditorKit) chatArea.getEditorKit();
            HTMLDocument doc = (HTMLDocument) chatArea.getDocument();
            editorKit.insertHTML(doc, doc.getLength(), formattedMessage, 0, 0, null);
        } catch (BadLocationException | IOException e) {
            e.printStackTrace();
        }
    }

    private void sendMessageToAI() {
        String userMessage = inputField.getText().trim();
        if (userMessage.isEmpty()) {
            return;
        }

        appendMessage("Bạn", userMessage, Color.GREEN, defaultUserAvatar);
        inputField.setText("");

        // Gửi tin nhắn đến AI
        new Thread(() -> {
            final String aiResponse = getAIResponse(userMessage)
                    .replaceAll("(?i)<think>.*?</think>", "")
                    .trim();
            String aiResponses = aiResponse.replaceAll("(?i)<think>[^<]*</think>", "").trim();
            System.out.println(aiResponse);
            SwingUtilities.invokeLater(() -> appendMessage("AI", aiResponses, Color.LIGHT_GRAY, defaultAIAvatar));
        }).start();

    }

    private String getAIResponse(String prompt) {
        String model = "deepseek-r1:1.5b";
        String fullResponse = "Xin lỗi, tôi không thể trả lời ngay bây giờ.";

        try {
            URL url = new URL("http://localhost:11434/api/generate");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            JSONObject requestJson = new JSONObject();
            requestJson.put("model", model);
            requestJson.put("prompt", prompt);
            requestJson.put("stream", false);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(requestJson.toString().getBytes());
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String responseLine = br.readLine();
                JSONObject responseJson = new JSONObject(responseLine);
                fullResponse = responseJson.getString("response");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return fullResponse;
    }

    public static void main() {
        SwingUtilities.invokeLater(ChatTool::new);
    }
}
