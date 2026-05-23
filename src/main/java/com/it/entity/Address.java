package com.it.entity;


public class Address {
    //
    private int id;
    private int memberid;
    private String addr;
    private String ismr;
    private Member member;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberid() {
        return memberid;
    }

    public void setMemberid(int memberid) {
        this.memberid = memberid;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getIsmr() {
        return ismr;
    }

    public void setIsmr(String ismr) {
        this.ismr = ismr;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }
}
