package com.library.model;

public class Member {

    private int id;
    private String memberId;
    private String name;
    private String contact;

    // ✅ REQUIRED no-arg constructor
    public Member() {
    }

    // Used when fetching from DB
    public Member(int id, String memberId, String name, String contact) {
        this.id = id;
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
    }

    // Optional constructor
    public Member(String memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
    }

    // ---------- Getters & Setters ----------
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
