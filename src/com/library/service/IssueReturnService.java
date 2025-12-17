package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.MemberDAO;
import com.library.dao.TransactionDAO;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import com.library.util.Constants;

public class IssueReturnService {

    private BookDAO bookDAO;
    private MemberDAO memberDAO;
    private TransactionDAO transactionDAO;

    public IssueReturnService() {
        this.bookDAO = new BookDAO();
        this.memberDAO = new MemberDAO();
        this.transactionDAO = new TransactionDAO();
    }

    // ================= ISSUE BOOK =================
    public String issueBook(String isbn, String memberId) {

        // 1. Check book exists
        Book book = bookDAO.getBookByISBN(isbn);
        if (book == null) {
            return "Book not found!";
        }

        // 2. Check availability
        if (!Constants.AVAILABLE.equals(book.getAvailable())) {
            return "Book is already issued!";
        }

        // 3. Check member exists
        Member member = memberDAO.getMemberByMemberId(memberId);
        if (member == null) {
            return "Member not found!";
        }

        // 4. Update book availability
        boolean updated = bookDAO.updateAvailability(
                book.getId(),
                Constants.ISSUED
        );

        if (!updated) {
            return "Failed to issue book!";
        }

        // 5. Insert transaction log
        Transaction tx = new Transaction(
                book.getId(),
                member.getId(),
                Constants.ACTION_ISSUED
        );

        transactionDAO.insertTransaction(tx);

        return "Book Issued Successfully";
    }

    // ================= RETURN BOOK =================
    public String returnBook(String isbn) {

        // 1. Check book exists
        Book book = bookDAO.getBookByISBN(isbn);
        if (book == null) {
            return "Book not found!";
        }

        // 2. Check if already available
        if (!Constants.ISSUED.equals(book.getAvailable())) {
            return "Book is not issued!";
        }

        // 3. Update availability
        boolean updated = bookDAO.updateAvailability(
                book.getId(),
                Constants.AVAILABLE
        );

        if (!updated) {
            return "Failed to return book!";
        }

        // 4. Insert transaction log
        Transaction tx = new Transaction(
                book.getId(),
                0, // member not required on return
                Constants.ACTION_RETURNED
        );

        transactionDAO.insertTransaction(tx);

        return "Book Returned Successfully";
    }
}
