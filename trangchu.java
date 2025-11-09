/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coachmeai;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.time.LocalDate;
import java.time.YearMonth;

class RoundedPanel extends JPanel {

    private int cornerRadius;

    public RoundedPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
    }
}

//class RoundButton extends JButton {
//
//    private int diameter; // Đường kính nút
//    private Image image; // Hình ảnh
//
//    public RoundButton(String imagePath, int size) {
//        this.diameter = size;
//        setPreferredSize(new Dimension(diameter, diameter)); // Kích thước cố định
//        setContentAreaFilled(false);
//        setFocusPainted(false);
//        setBorderPainted(false);
//
//        // Tải ảnh
//        try {
//            image = ImageIO.read(new File(imagePath));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    protected void paintComponent(Graphics g) {
//        Graphics2D g2 = (Graphics2D) g;
//        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//
//        // Vẽ hình tròn nền
//        g2.setColor(Color.DARK_GRAY);
//        g2.fillOval(0, 0, diameter, diameter);
//
//        // Vẽ ảnh vào giữa
//        if (image != null) {
//            int imgSize = (int) (diameter * 1.3); // 60% kích thước nút
//            int x = (diameter - imgSize) / 2;
//            int y = (diameter - imgSize) / 2;
//            g2.drawImage(image, x, y, imgSize, imgSize, this);
//        }
//
//        super.paintComponent(g);
//    }
//
//    @Override
//    protected void paintBorder(Graphics g) {
//        // Không vẽ viền
//    }
//}

public class trangchu extends JFrame {

    private JPanel leftMenuPanel;
    private JPanel mainContentPanel;
    private JButton chatButton;

    // Kích thước frame
    private static final int FRAME_WIDTH = 850;
    private static final int FRAME_HEIGHT = 650;
    // Kích thước panel menu trái
    private static final int LEFT_MENU_WIDTH = 160;

    //ten biến người dùng
    private static final String ten = "hocvien";
    private JLabel monthLabel;
    private JPanel daysPanel;
    private LocalDate selectedDate;
    private YearMonth currentMonth;

    // Tham số tùy chỉnh cho kích thước logo
    // (Bạn có thể chỉnh chiều rộng / cao theo thiết kế)
    private static final int LOGO_WIDTH = 140;
    private static final int LOGO_HEIGHT = 140;

    public trangchu() {
        super("Giao Diện Theo Yêu Cầu");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Tạo panel bên trái (menu)
        leftMenuPanel = new JPanel();
        leftMenuPanel.setBackground(new Color(3, 39, 87));
        leftMenuPanel.setPreferredSize(new Dimension(LEFT_MENU_WIDTH, FRAME_HEIGHT));
        leftMenuPanel.setLayout(new BorderLayout());
        leftMenuPanel.setBackground(new Color(230, 230, 230)); // ví dụ màu xám nhạt
        mainContentPanel = new JPanel();
        mainContentPanel.setLayout(new CardLayout());
        mainContentPanel.setBackground(Color.WHITE);

        // ========== PHẦN LOGO Ở TRÊN CÙNG ==========
        // Tạo panel chứa logo
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(3, 39, 87));
        logoPanel.setLayout(new BorderLayout());

        // Label để chứa hình logo
        JLabel logoLabel = new JLabel();
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoLabel.setVerticalAlignment(SwingConstants.CENTER);

        // Load và scale ảnh
        // Thay đường dẫn "logo.png" bằng file logo thực tế của bạn
        try {
            BufferedImage originalImage = ImageIO.read(new File("C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\COACH ME.png"));
            Image scaledImage = originalImage.getScaledInstance(LOGO_WIDTH, LOGO_HEIGHT, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            logoLabel.setIcon(scaledIcon);
        } catch (IOException e) {
            e.printStackTrace();
            // Nếu lỗi, bạn có thể set text để báo không load được ảnh
            logoLabel.setText("Logo");
        }

        logoPanel.add(logoLabel, BorderLayout.CENTER);
        // Thêm logoPanel vào top của leftMenuPanel
        leftMenuPanel.add(logoPanel, BorderLayout.NORTH);

        // ========== PHẦN MENU CON Ở GIỮA ==========
        // Tạo một panel để chứa các item menu con
        JPanel subMenuPanel = new JPanel();
        subMenuPanel.setBackground(new Color(3, 39, 87));
        // Sử dụng BoxLayout theo trục Y để xếp các menu con từ trên xuống
        subMenuPanel.setLayout(new BoxLayout(subMenuPanel, BoxLayout.Y_AXIS));
        if (ten.equals("phuhuynh")) {
            // Thêm các nút menu con (ví dụ)
            JButton menuItem1 = new JButton("Trang chủ");
            JButton menuItem2 = new JButton("Lịch học");
            JButton menuItem3 = new JButton("Tài khoản cá nhân");
            JButton menuItem4 = new JButton("Thông báo");
            JButton menuItem5 = new JButton("Feedback");

            // Tùy biến style, màu sắc, v.v. (nếu muốn)
            menuItem1.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem2.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem3.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem4.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem5.setAlignmentX(Component.CENTER_ALIGNMENT);
            int buttonHeight = 40; // Đặt chiều cao cố định cho các nút menu

            JButton[] menuItems = {menuItem1, menuItem2, menuItem3, menuItem4, menuItem5};

            for (JButton menuItem : menuItems) {
                menuItem.setAlignmentX(Component.CENTER_ALIGNMENT);
                menuItem.setPreferredSize(new Dimension(200, buttonHeight)); // Đặt kích thước mặc định
                menuItem.setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonHeight)); // Kéo dài hết bề ngang
                menuItem.setFocusPainted(false); // Bỏ viền khi focus
                menuItem.setBorderPainted(false); // Bỏ viền của button
                menuItem.setBackground(new Color(3, 39, 87)); // Màu nền mặc định
                menuItem.setForeground(Color.WHITE); // Màu chữ
                menuItem.setHorizontalAlignment(SwingConstants.LEFT);

                // Thêm hiệu ứng hover
                menuItem.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(Color.WHITE); // Màu xanh biển khi hover
                        menuItem.setForeground(Color.BLACK); // Màu chữ
                        menuItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }

                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(new Color(3, 39, 87)); // Quay về màu gốc khi rời chuột
                        menuItem.setForeground(Color.WHITE); // Màu chữ
                    }
                });
            }

            // Thêm vào subMenuPanel
            subMenuPanel.add(Box.createVerticalStrut(30)); // tạo khoảng trống phía trên
            subMenuPanel.add(menuItem1);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem2);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem3);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem4);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem5);
            subMenuPanel.add(Box.createVerticalGlue()); // đẩy các nút lên trên, để chừa không gian dưới
        } else if (ten.equals("hocvien")) {
            // Thêm các nút menu con (ví dụ)
            JButton menuItem1 = new JButton("Trang chủ");
            JButton menuItem2 = new JButton("Lịch học");
            JButton menuItem3 = new JButton("Đồng hồ");
            JButton menuItem4 = new JButton("Tài khoản cá nhân");
            JButton menuItem5 = new JButton("Thống kê học tập");
            JButton menuItem6 = new JButton("Thông báo");
            JButton menuItem7 = new JButton("Feedback");

            // Tùy biến style, màu sắc, v.v. (nếu muốn)
            menuItem1.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem2.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem3.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem4.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem5.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem6.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem7.setAlignmentX(Component.CENTER_ALIGNMENT);
            int buttonHeight = 40; // Đặt chiều cao cố định cho các nút menu

            JButton[] menuItems = {menuItem1, menuItem2, menuItem3, menuItem4, menuItem5, menuItem6, menuItem7};

            for (JButton menuItem : menuItems) {
                menuItem.setAlignmentX(Component.CENTER_ALIGNMENT);
                menuItem.setPreferredSize(new Dimension(200, buttonHeight)); // Đặt kích thước mặc định
                menuItem.setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonHeight)); // Kéo dài hết bề ngang
                menuItem.setFocusPainted(false); // Bỏ viền khi focus
                menuItem.setBorderPainted(false); // Bỏ viền của button
                menuItem.setBackground(new Color(3, 39, 87)); // Màu nền mặc định
                menuItem.setForeground(Color.WHITE); // Màu chữ
                menuItem.setHorizontalAlignment(SwingConstants.LEFT);

                // Thêm hiệu ứng hover
                menuItem.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(Color.WHITE); // Màu xanh biển khi hover
                        menuItem.setForeground(Color.BLACK); // Màu chữ
                        menuItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }

                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(new Color(3, 39, 87)); // Quay về màu gốc khi rời chuột
                        menuItem.setForeground(Color.WHITE); // Màu chữ
                    }
                });
            }
            
            menuItem2.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CardLayout cardLayout = (CardLayout) mainContentPanel.getLayout();
                    cardLayout.show(mainContentPanel, "Panel2");
                    System.out.println("hello card1");
                }
            });

            // Thêm vào subMenuPanel
            subMenuPanel.add(Box.createVerticalStrut(30)); // tạo khoảng trống phía trên
            subMenuPanel.add(menuItem1);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem2);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem3);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem4);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem5);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem6);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem7);
            subMenuPanel.add(Box.createVerticalGlue()); // đẩy các nút lên trên, để chừa không gian dưới
        } else if (ten.equals("quantrivien")) {
            // Thêm các nút menu con (ví dụ)
            JButton menuItem1 = new JButton("Trang chủ");
            JButton menuItem2 = new JButton("Quản lý tài khoản");
            JButton menuItem3 = new JButton("Quản lý bài viết");
            JButton menuItem4 = new JButton("Feedback");
            JButton menuItem5 = new JButton("Tài khoản cá nhân");

            // Tùy biến style, màu sắc, v.v. (nếu muốn)
            menuItem1.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem2.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem3.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem4.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuItem5.setAlignmentX(Component.CENTER_ALIGNMENT);
            int buttonHeight = 40; // Đặt chiều cao cố định cho các nút menu

            JButton[] menuItems = {menuItem1, menuItem2, menuItem3, menuItem4, menuItem5};

            for (JButton menuItem : menuItems) {
                menuItem.setAlignmentX(Component.CENTER_ALIGNMENT);
                menuItem.setPreferredSize(new Dimension(200, buttonHeight)); // Đặt kích thước mặc định
                menuItem.setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonHeight)); // Kéo dài hết bề ngang
                menuItem.setFocusPainted(false); // Bỏ viền khi focus
                menuItem.setBorderPainted(false); // Bỏ viền của button
                menuItem.setBackground(new Color(3, 39, 87)); // Màu nền mặc định
                menuItem.setForeground(Color.WHITE); // Màu chữ
                menuItem.setHorizontalAlignment(SwingConstants.LEFT);

                // Thêm hiệu ứng hover
                menuItem.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(Color.WHITE); // Màu xanh biển khi hover
                        menuItem.setForeground(Color.BLACK); // Màu chữ
                        menuItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    }

                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        menuItem.setBackground(new Color(3, 39, 87)); // Quay về màu gốc khi rời chuột
                        menuItem.setForeground(Color.WHITE); // Màu chữ
                    }
                });
            }
            subMenuPanel.add(Box.createVerticalStrut(30)); // tạo khoảng trống phía trên
            subMenuPanel.add(menuItem1);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem2);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem3);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem4);
            subMenuPanel.add(Box.createVerticalStrut(15));
            subMenuPanel.add(menuItem5);
            subMenuPanel.add(Box.createVerticalGlue()); // đẩy các nút lên trên, để chừa không gian dưới
        }

        // Thêm subMenuPanel vào chính giữa của leftMenuPanel
        leftMenuPanel.add(subMenuPanel, BorderLayout.CENTER);

        // ========== PHẦN NÚT MỞ CHAT Ở CUỐI ==========
        chatButton = new RoundButton("C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\COACH ME2.png", 60); // Viền ngoài 80px, hình tròn bên trong 60px
        chatButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                chatButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        });
        chatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ChatTool t = new ChatTool();
            }
        });

        // Tạo panel chứa nút chat ở dưới cùng
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 10)); // Căn giữa
        bottomPanel.setBackground(new Color(3, 39, 87));
        bottomPanel.add(chatButton);

        leftMenuPanel.add(bottomPanel, BorderLayout.SOUTH);

        // ========== PANEL CHÍNH BÊN PHẢI ==========
        
        
        JPanel panel1 = new JPanel(new BorderLayout());
        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setSize(400, 650);
        panel1.setBackground(Color.WHITE);

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setVerticalAlignment(SwingConstants.TOP);
        try {
            BufferedImage originalImage = ImageIO.read(new File("C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\PIC_CMAI.png"));
            Image scaledImage = originalImage.getScaledInstance(710, 400, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            imageLabel.setIcon(scaledIcon);
        } catch (IOException e) {
            e.printStackTrace();
            // Nếu lỗi, bạn có thể set text để báo không load được ảnh
            imageLabel.setText("Logo");
        }

        panel1.add(imageLabel, BorderLayout.NORTH);
        mainContentPanel.add(panel1, "Panel1");
        mainContentPanel.add(panel2, "Panel2");
        
        
        add(leftMenuPanel, BorderLayout.WEST);
        add(mainContentPanel, BorderLayout.CENTER);
        
        
        JPanel articleListPanel = new JPanel();
        articleListPanel.setSize(710, 180);
        articleListPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15)); // Cách đều giữa các bài viết
        articleListPanel.setBackground(new Color(240, 240, 240)); // Màu nền tổng thể
        
        
        for (int i = 0; i < 5; i++) { // Giả sử có 5 bài viết
            articleListPanel.add(createArticlePanel("Bài viết " + (i + 1), "Xem thêm -->", "C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\COACH ME.png"));
        }
        JScrollPane scrollPane = new JScrollPane(articleListPanel);
        scrollPane.setPreferredSize(new Dimension(710, 210));
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        panel1.add(scrollPane, BorderLayout.SOUTH);

        // panel2
        LichHoc lh = new LichHoc(350, 500);
        panel2.add(lh, BorderLayout.WEST);
        NhiemVuUI nv = new NhiemVuUI();
        panel2.add(nv, BorderLayout.EAST);
        
    }
    private void changeMonth(int delta) {
        currentMonth = currentMonth.plusMonths(delta);
        updateCalendar();
    }

    private void updateCalendar() {
        monthLabel.setText(currentMonth.getMonth() + " " + currentMonth.getYear());
        daysPanel.removeAll();

        String[] weekDays = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
        for (String day : weekDays) {
            JLabel label = new JLabel(day, SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 14));
            daysPanel.add(label);
        }

        int firstDay = currentMonth.atDay(1).getDayOfWeek().getValue() % 7;
        int totalDays = currentMonth.lengthOfMonth();

        // Thêm khoảng trống trước ngày 1
        for (int i = 0; i < firstDay; i++) {
            daysPanel.add(new JLabel(""));
        }

        for (int day = 1; day <= totalDays; day++) {
            JButton dayButton = new JButton(String.valueOf(day));
            dayButton.setBackground(Color.WHITE);
            dayButton.setFont(new Font("Arial", Font.PLAIN, 14));
            dayButton.setFocusPainted(false);

            LocalDate date = currentMonth.atDay(day);
            if (date.equals(selectedDate)) {
                dayButton.setBackground(Color.CYAN);
            }

            dayButton.addActionListener(e -> {
                selectedDate = date;
                updateCalendar();
            });

            daysPanel.add(dayButton);
        }

        daysPanel.revalidate();
        daysPanel.repaint();
    }
    private JPanel createArticlePanel(String title, String buttonText, String duongDan) {
        RoundedPanel panel = new RoundedPanel(30); // Bo góc 30px
        panel.setPreferredSize(new Dimension(210, 150));
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Hình ảnh
        JLabel imageLabels = new JLabel();
        imageLabels.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabels.setVerticalAlignment(SwingConstants.TOP);
        try {
            BufferedImage originalImage = ImageIO.read(new File("C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\COACH ME.png"));
            Image scaledImage = originalImage.getScaledInstance(190, 80, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);
            imageLabels.setIcon(scaledIcon);
        } catch (IOException e) {
            e.printStackTrace();
            // Nếu lỗi, bạn có thể set text để báo không load được ảnh
            imageLabels.setText("Logo");
        }
        // Tiêu đề bài viết
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Nút "Xem thêm"
        JButton readMoreButton = new JButton(buttonText);
        readMoreButton.setFocusPainted(false);
        readMoreButton.setBackground(new Color(100, 150, 250));
        readMoreButton.setForeground(Color.WHITE);
        readMoreButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        readMoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                BaiViet b = new BaiViet("hello", "qưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuioqưertyuiopoiuytrsasdfghujikhgfredrtyuiuytrertyuio", "C:\\Users\\Do Tuong Minh\\Desktop\\hihi\\SP25\\src\\sp25\\com\\edusys\\icon\\COACH ME.png");
            }
        });

        // Thêm các thành phần vào panel
        panel.add(imageLabels, BorderLayout.NORTH);
        panel.add(titleLabel, BorderLayout.CENTER);
        panel.add(readMoreButton, BorderLayout.SOUTH);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                trangchu frame = new trangchu();
                frame.setVisible(true);
            }
        });
    }
}
