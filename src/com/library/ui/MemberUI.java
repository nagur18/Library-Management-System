package com.library.ui;

import java.awt.Font;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.library.dao.MemberDAO;
import com.library.model.Member;

public class MemberUI extends JFrame {

    // ===== State =====
    private int selectedMemberId = -1;

    // ===== UI Components =====
    private JTextField txtMemberId;
    private JTextField txtName;
    private JTextField txtContact;

    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private MemberDAO memberDAO;

    // ===== Constructor =====
    public MemberUI() {

        memberDAO = new MemberDAO();

        setTitle("Library Management System - Members");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // ===== Title =====
        JLabel title = new JLabel("MEMBER MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(300, 10, 300, 30);
        add(title);

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(null);
        formPanel.setBorder(BorderFactory.createTitledBorder("Member Details"));
        formPanel.setBounds(20, 60, 300, 280);
        add(formPanel);

        // Member ID
        formPanel.add(label("Member ID:", 20, 40));
        txtMemberId = field(formPanel, 120, 40);

        // Name
        formPanel.add(label("Name:", 20, 90));
        txtName = field(formPanel, 120, 90);

        // Contact
        formPanel.add(label("Contact:", 20, 140));
        txtContact = field(formPanel, 120, 140);

        // ===== Buttons =====
        btnAdd = button("Add", 20, 200);
        btnUpdate = button("Update", 110, 200);
        btnDelete = button("Delete", 200, 200);
        btnClear = button("Clear", 110, 240);

        formPanel.add(btnAdd);
        formPanel.add(btnUpdate);
        formPanel.add(btnDelete);
        formPanel.add(btnClear);

        // ===== Table =====
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Member ID", "Name", "Contact"}, 0
        );

        table = new JTable(tableModel);
        table.setRowHeight(22);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Members List"));
        scrollPane.setBounds(340, 60, 480, 340);
        add(scrollPane);

        // ===== Actions =====
        btnAdd.addActionListener(e -> addMember());
        btnUpdate.addActionListener(e -> updateMember());
        btnDelete.addActionListener(e -> deleteMember());
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedMember();
            }
        });

        loadMembers();
        setVisible(true);
    }

    // ===== ADD =====
    private void addMember() {

        if (!validateInputs()) return;

        Member m = new Member(
                txtMemberId.getText().trim(),
                txtName.getText().trim(),
                txtContact.getText().trim()
        );

        if (memberDAO.insertMember(m)) {
            show("Member added successfully");
            loadMembers();
            clearForm();
        } else {
            showError("Member ID already exists or DB error");
        }
    }

    // ===== UPDATE =====
    private void updateMember() {

        if (selectedMemberId == -1) {
            showWarning("Please select a member to update");
            return;
        }

        if (!validateInputs()) return;

        Member m = new Member(
                selectedMemberId,
                txtMemberId.getText().trim(),
                txtName.getText().trim(),
                txtContact.getText().trim()
        );

        if (memberDAO.updateMember(m)) {
            show("Member updated successfully");
            loadMembers();
            clearForm();
        } else {
            showError("Update failed");
        }
    }

    // ===== DELETE =====
    private void deleteMember() {

        if (selectedMemberId == -1) {
            showWarning("Please select a member to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (memberDAO.deleteMember(selectedMemberId)) {
                show("Member deleted successfully");
                loadMembers();
                clearForm();
            } else {
                showError("Delete failed");
            }
        }
    }

    // ===== LOAD SELECTED =====
    private void loadSelectedMember() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        int modelRow = table.convertRowIndexToModel(row);

        selectedMemberId = (int) tableModel.getValueAt(modelRow, 0);
        txtMemberId.setText(tableModel.getValueAt(modelRow, 1).toString());
        txtName.setText(tableModel.getValueAt(modelRow, 2).toString());
        txtContact.setText(tableModel.getValueAt(modelRow, 3).toString());
    }

    // ===== LOAD TABLE =====
    private void loadMembers() {

        tableModel.setRowCount(0);
        List<Member> members = memberDAO.getAllMembers();

        for (Member m : members) {
            tableModel.addRow(new Object[]{
                    m.getId(),
                    m.getMemberId(),
                    m.getName(),
                    m.getContact()
            });
        }
    }

    // ===== VALIDATION =====
    private boolean validateInputs() {

        if (txtMemberId.getText().trim().isEmpty() ||
            txtName.getText().trim().isEmpty()) {

            showWarning("Member ID and Name are required");
            return false;
        }
        return true;
    }

    // ===== CLEAR =====
    private void clearForm() {
        txtMemberId.setText("");
        txtName.setText("");
        txtContact.setText("");
        table.clearSelection();
        selectedMemberId = -1;
    }

    // ===== UI HELPERS =====
    private JLabel label(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 100, 25);
        return l;
    }

    private JTextField field(JPanel p, int x, int y) {
        JTextField t = new JTextField();
        t.setBounds(x, y, 150, 25);
        p.add(t);
        return t;
    }

    private JButton button(String text, int x, int y) {
        JButton b = new JButton(text);
        b.setBounds(x, y, 80, 30);
        return b;
    }

    private void show(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showWarning(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Warning", JOptionPane.WARNING_MESSAGE);
    }
}
