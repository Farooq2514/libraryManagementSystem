package dev.umar.model;

public class Member {

    private int memberId;
    private String memberName;
    private String email;
    private String phone;

    public Member() {
    }

    public Member(int memberId, String memberName, String email, String phone) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.email = email;
        this.phone = phone;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}