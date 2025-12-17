package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Book;
import com.library.util.Constants;
import com.library.util.DBConnection;
import com.library.util.SQLConstants;

public class BookDAO {

    // ==============================
    // ADD BOOK
    // ==============================
    public boolean addBook(Book book) {

        String sql = "INSERT INTO books (title, author, isbn, category, available) VALUES (?, ?, ?, ?, 'Available')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getIsbn());
            ps.setString(4, book.getCategory());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
            return false;
        }
    }
    
    public boolean insertBook(Book book) {
        String sql = SQLConstants.INSERT_BOOK;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getIsbn());
            ps.setString(4, book.getCategory());
            ps.setString(5, Constants.AVAILABLE);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting book: " + e.getMessage());
            return false;
        }
    }


    // ==============================
    // UPDATE BOOK
    // ==============================
    public boolean updateBook(Book book) {

        String sql = "UPDATE books SET title=?, author=?, category=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating book: " + e.getMessage());
            return false;
        }
    }

    // ==============================
    // DELETE BOOK
    // ==============================
    public boolean deleteBook(int bookId) {

        String sql = "DELETE FROM books WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
            return false;
        }
    }

    // ==============================
    // GET ALL BOOKS
    // ==============================
    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("category"),
                        rs.getString("available")
                );
                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching books: " + e.getMessage());
        }

        return books;
    }

    // ==============================
    // SEARCH BOOK (Title / Author / ISBN)
    // ==============================
    public List<Book> searchBooks(String keyword) {

        List<Book> books = new ArrayList<>();
        String sql = """
                SELECT * FROM books
                WHERE title LIKE ? OR author LIKE ? OR isbn LIKE ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";
            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("category"),
                        rs.getString("available")
                );
                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Error searching books: " + e.getMessage());
        }

        return books;
    }
    
    
    // ================= FETCH BOOK BY ISBN =================
    public Book getBookByISBN(String isbn) {
        Book book = null;

        String sql = "SELECT * FROM books WHERE isbn = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getString("category"),
                    rs.getString("available")
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching book by ISBN: " + e.getMessage());
        }

        return book;
    }

    

    // ==============================
    // UPDATE AVAILABILITY (Issue / Return)
    // ==============================
    public boolean updateAvailability(int bookId, String status) {

        String sql = "UPDATE books SET available=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, bookId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating availability: " + e.getMessage());
            return false;
        }
    }
    


    // ==============================
    // CHECK ISBN DUPLICATE
    // ==============================
    public boolean isIsbnExists(String isbn) {

        String sql = "SELECT id FROM books WHERE isbn=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println("Error checking ISBN: " + e.getMessage());
            return false;
        }
    }
}
