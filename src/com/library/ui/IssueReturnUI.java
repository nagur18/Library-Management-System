package com.library.ui;

import javax.swing.*;
import java.awt.*;

import com.library.service.IssueReturnService;

public class IssueReturnUI extends JFrame {

    private JTextField txtISBN;
    private JTextField txtMemberId;
    private IssueReturnService service;

    public IssueReturnUI() {
        service = new IssueReturnService();

        setTitle("Issue / Return Books");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblIsbn = new JLabel("Book ISBN:");
        lblIsbn.setBounds(30, 40, 100, 25);
        add(lblIsbn);

        txtISBN = new JTextField();
        txtISBN.setBounds(140, 40, 200, 25);
        add(txtISBN);

        JLabel lblMember = new JLabel("Member ID:");
        lblMember.setBounds(30, 80, 100, 25);
        add(lblMember);

        txtMemberId = new JTextField();
        txtMemberId.setBounds(140, 80, 200, 25);
        add(txtMemberId);

        JButton btnIssue = new JButton("Issue");
        btnIssue.setBounds(70, 140, 100, 30);
        add(btnIssue);

        JButton btnReturn = new JButton("Return");
        btnReturn.setBounds(200, 140, 100, 30);
        add(btnReturn);

        btnIssue.addActionListener(e -> issueBook());
        btnReturn.addActionListener(e -> returnBook());

        setVisible(true);
    }

    private void issueBook() {
        String isbn = txtISBN.getText().trim();
        String memberId = txtMemberId.getText().trim();

        if (isbn.isEmpty() || memberId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields are required",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String result = service.issueBook(isbn, memberId);
        JOptionPane.showMessageDialog(this, result);
        clearFields();
    }

    private void returnBook() {
        String isbn = txtISBN.getText().trim();

        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ISBN is required",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String result = service.returnBook(isbn);
        JOptionPane.showMessageDialog(this, result);
        clearFields();
    }

    private void clearFields() {
        txtISBN.setText("");
        txtMemberId.setText("");
    }
}
