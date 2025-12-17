package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Member;

import com.library.util.DBConnection;
import com.library.util.SQLConstants;

public class MemberDAO {

    // ===================== ADD MEMBER =====================
    public boolean addMember(Member member) {

        String sql = "INSERT INTO members (member_id, name, contact) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getMemberId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getContact());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error adding member: " + e.getMessage());
            return false;
        }
    }
    
    
    public boolean insertMember(Member member) {
        String sql = SQLConstants.INSERT_MEMBER;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getMemberId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getContact());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error inserting member: " + e.getMessage());
            return false;
        }
    }


    // ===================== UPDATE MEMBER =====================
    public boolean updateMember(Member member) {

        String sql = "UPDATE members SET name = ?, contact = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getName());
            ps.setString(2, member.getContact());
            ps.setInt(3, member.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating member: " + e.getMessage());
            return false;
        }
    }

    // ===================== DELETE MEMBER =====================
    public boolean deleteMember(int id) {

        String sql = "DELETE FROM members WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting member: " + e.getMessage());
            return false;
        }
    }

    // ===================== GET ALL MEMBERS =====================
    public List<Member> getAllMembers() {

        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Member member = new Member(
                        rs.getInt("id"),
                        rs.getString("member_id"),
                        rs.getString("name"),
                        rs.getString("contact")
                );
                list.add(member);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching members: " + e.getMessage());
        }

        return list;
    }

    // ===================== FIND MEMBER BY ID =====================
    public Member getMemberById(int id) {

        String sql = "SELECT * FROM members WHERE id = ?";
        Member member = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                member = new Member(
                        rs.getInt("id"),
                        rs.getString("member_id"),
                        rs.getString("name"),
                        rs.getString("contact")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error finding member: " + e.getMessage());
        }

        return member;
    }
    
 // ================= FETCH MEMBER BY MEMBER ID =================
    public Member getMemberByMemberId(String memberId) {
        Member member = null;

        String sql = "SELECT * FROM members WHERE member_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                member = new Member(
                    rs.getInt("id"),
                    rs.getString("member_id"),
                    rs.getString("name"),
                    rs.getString("contact")
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching member: " + e.getMessage());
        }

        return member;
    }
    
    public boolean isDuplicateMemberId(String memberId) {
        String sql = SQLConstants.CHECK_MEMBER_DUPLICATE;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberId);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.err.println("Error checking member duplicate: " + e.getMessage());
            return false;
        }
    }



    // ===================== CHECK DUPLICATE MEMBER ID =====================
    public boolean isMemberIdExists(String memberId) {

        String sql = "SELECT id FROM members WHERE member_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberId);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if exists

        } catch (SQLException e) {
            System.err.println("Error checking member ID: " + e.getMessage());
            return false;
        }
    }
}
