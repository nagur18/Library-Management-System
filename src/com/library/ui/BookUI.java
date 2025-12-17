package com.library.ui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.library.dao.BookDAO;
import com.library.model.Book;
import com.library.util.Constants;

public class BookUI extends JFrame {

    private JTextField txtTitle, txtAuthor, txtISBN, txtCategory;
    private JTable table;
    private DefaultTableModel model;
    private BookDAO bookDAO;

    private int selectedBookId = -1;

    public BookUI() {
        bookDAO = new BookDAO();
        

        setTitle("Book Management");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        add(createHeader(), BorderLayout.NORTH);
        add(createFormPanel(), BorderLayout.WEST);
        add(createTablePanel(), BorderLayout.CENTER);

        loadBooks();
        setVisible(true);
    }

    // ================= HEADER =================
    private JPanel createHeader() {
        JPanel header = new JPanel();
        JLabel title = new JLabel("BOOK MANAGEMENT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);
        return header;
    }

    // ================= FORM PANEL =================
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("Book Details"));
        panel.setPreferredSize(new java.awt.Dimension(320, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtTitle = new JTextField(15);
        txtAuthor = new JTextField(15);
        txtISBN = new JTextField(15);
        txtCategory = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTitle, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Author:"), gbc);
        gbc.gridx = 1;
        panel.add(txtAuthor, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("ISBN:"), gbc);
        gbc.gridx = 1;
        panel.add(txtISBN, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        panel.add(txtCategory, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        panel.add(createButtonPanel(), gbc);

        return panel;
    }

    // ================= BUTTON PANEL =================
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnClear);

        btnAdd.addActionListener(e -> addBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnClear.addActionListener(e -> clearForm());

        return panel;
    }

    // ================= TABLE PANEL =================
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Books List"));

        model = new DefaultTableModel(
                new Object[]{"ID", "Title", "Author", "ISBN", "Category", "Status"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(22);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getSelectionModel().addListSelectionListener(e -> loadSelectedBook());

        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ================= CRUD OPERATIONS =================
    private void addBook() {
        if (!validateInputs()) return;

        Book book = new Book(
                txtTitle.getText().trim(),
                txtAuthor.getText().trim(),
                txtISBN.getText().trim(),
                txtCategory.getText().trim()
        );

        if (bookDAO.insertBook(book)) {
            JOptionPane.showMessageDialog(this, "Book added successfully");
            loadBooks();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Error adding book", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBook() {
        if (selectedBookId == -1 || !validateInputs()) return;

        Book book = new Book(
                selectedBookId,
                txtTitle.getText().trim(),
                txtAuthor.getText().trim(),
                txtISBN.getText().trim(),
                txtCategory.getText().trim(),
                Constants.AVAILABLE
        );

        if (bookDAO.updateBook(book)) {
            JOptionPane.showMessageDialog(this, "Book updated successfully");
            loadBooks();
            clearForm();
        }
    }

    private void deleteBook() {
        if (selectedBookId == -1) return;

        int confirm = JOptionPane.showConfirmDialog(
                this, "Delete this book?", "Confirm", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION && bookDAO.deleteBook(selectedBookId)) {
            JOptionPane.showMessageDialog(this, "Book deleted");
            loadBooks();
            clearForm();
        }
    }

    // ================= HELPERS =================
    private void loadBooks() {
        model.setRowCount(0);
        List<Book> books = bookDAO.getAllBooks();

        for (Book b : books) {
            model.addRow(new Object[]{
                    b.getId(), b.getTitle(), b.getAuthor(),
                    b.getIsbn(), b.getCategory(), b.getAvailable()
            });
        }
    }

    private void loadSelectedBook() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        selectedBookId = (int) model.getValueAt(row, 0);
        txtTitle.setText(model.getValueAt(row, 1).toString());
        txtAuthor.setText(model.getValueAt(row, 2).toString());
        txtISBN.setText(model.getValueAt(row, 3).toString());
        txtCategory.setText(model.getValueAt(row, 4).toString());
    }

    private boolean validateInputs() {
        if (txtTitle.getText().trim().isEmpty()
                || txtAuthor.getText().trim().isEmpty()
                || txtISBN.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Title, Author and ISBN are required");
            return false;
        }
        return true;
    }

    private void clearForm() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtISBN.setText("");
        txtCategory.setText("");
        selectedBookId = -1;
        table.clearSelection();
    }
}
