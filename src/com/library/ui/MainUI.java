package com.library.ui;

import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainUI extends JFrame {

    public MainUI() {

        setTitle("Library Management System");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 12, 12));

        // ===== Title =====
        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title);

        // ===== Buttons =====
        JButton btnBooks = new JButton("📚 Manage Books");
        JButton btnMembers = new JButton("👤 Manage Members");
        JButton btnIssueReturn = new JButton("🔄 Issue / Return Books");
        JButton btnExit = new JButton("❌ Exit");

        btnBooks.setFont(new Font("Arial", Font.PLAIN, 16));
        btnMembers.setFont(new Font("Arial", Font.PLAIN, 16));
        btnIssueReturn.setFont(new Font("Arial", Font.PLAIN, 16));
        btnExit.setFont(new Font("Arial", Font.PLAIN, 16));

        add(btnBooks);
        add(btnMembers);
        add(btnIssueReturn);
        add(btnExit);

        // ===== Actions =====
        btnBooks.addActionListener(e -> new BookUI());
        btnMembers.addActionListener(e -> new MemberUI());
        btnIssueReturn.addActionListener(e -> new IssueReturnUI());

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainUI();
    }
}
