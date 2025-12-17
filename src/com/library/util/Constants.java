package com.library.util;

public class Constants {

    // ===== DATABASE CONFIG =====
    public static final String DB_URL =
            "jdbc:mysql://localhost:3306/library_management?useSSL=false&serverTimezone=UTC";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "root";

    // ===== BOOK AVAILABILITY =====
    public static final String BOOK_AVAILABLE = "Available";
    public static final String BOOK_ISSUED = "Issued";
    public static final String AVAILABLE = "Available";
    public static final String ISSUED = "Issued";


    // ===== TRANSACTION ACTIONS =====
    public static final String ACTION_ISSUED = "Issued";
    public static final String ACTION_RETURNED = "Returned";

    // ===== COMMON MESSAGES =====
    public static final String MSG_BOOK_ADDED = "Book added successfully!";
    public static final String MSG_BOOK_UPDATED = "Book updated successfully!";
    public static final String MSG_BOOK_DELETED = "Book deleted successfully!";
    public static final String MSG_BOOK_ISSUED = "Book issued successfully!";
    public static final String MSG_BOOK_RETURNED = "Book returned successfully!";

    public static final String MSG_SELECT_RECORD = "Please select a record!";
    public static final String MSG_INVALID_INPUT = "Invalid input!";
    public static final String MSG_DB_ERROR = "Database error occurred!";
    
   

    
}
