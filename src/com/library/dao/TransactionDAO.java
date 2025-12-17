package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Transaction;
import com.library.util.DBConnection;

public class TransactionDAO {

    // ==============================
    // INSERT TRANSACTION (ISSUE / RETURN)
    // ==============================
    public boolean insertTransaction(Transaction tx) {

        String sql = "INSERT INTO transactions (book_id, member_id, action) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tx.getBookId());
            ps.setInt(2, tx.getMemberId());
            ps.setString(3, tx.getAction());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error inserting transaction");
            e.printStackTrace();
            return false;
        }
    }

    // ==============================
    // FETCH ALL TRANSACTIONS
    // ==============================
    public List<Transaction> getAllTransactions() {

        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY timestamp DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Transaction tx = new Transaction(
                        rs.getInt("id"),
                        rs.getInt("book_id"),
                        rs.getInt("member_id"),
                        rs.getString("action"),
                        rs.getTimestamp("timestamp")
                );
                list.add(tx);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching transactions");
            e.printStackTrace();
        }

        return list;
    }

    // ==============================
    // CHECK IF BOOK IS CURRENTLY ISSUED
    // ==============================
    public boolean isBookIssued(int bookId) {

        String sql = """
            SELECT action FROM transactions 
            WHERE book_id = ? 
            ORDER BY timestamp DESC 
            LIMIT 1
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "Issued".equalsIgnoreCase(rs.getString("action"));
            }

        } catch (SQLException e) {
            System.out.println("Error checking book issue status");
            e.printStackTrace();
        }

        return false;
    }
}
