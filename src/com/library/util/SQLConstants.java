package com.library.util;

public class SQLConstants {
	
	 // ===== DATABASE CONFIG =====
    public static final String DB_URL =
            "jdbc:mysql://localhost:3306/library_management?useSSL=false&serverTimezone=UTC";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "root";
    
    
    public static final String GET_BOOK_BY_ISBN =
            "SELECT * FROM books WHERE isbn = ?";

    public static final String UPDATE_BOOK_AVAILABILITY =
            "UPDATE books SET available = ? WHERE id = ?";
    
    public static final String INSERT_BOOK =
    	    "INSERT INTO books (title, author, isbn, category, available) VALUES (?, ?, ?, ?, ?)";
    

	public static final String INSERT_MEMBER =
		    "INSERT INTO members (member_id, name, contact) VALUES (?, ?, ?)";

		public static final String CHECK_MEMBER_DUPLICATE =
		    "SELECT id FROM members WHERE member_id = ?";


}
