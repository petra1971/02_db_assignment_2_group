package se.library.member;
import java.lang.String;


public class Member {
    private int id;
    private String name;
    private String address;
    private String email;
    private String mobile;

    // för medlemmar med id
    public Member(int id, String name, String address, String email, String mobile) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.mobile = mobile;
    }

    // för medlemmar utan id
    public Member(String name, String address, String email, String mobile) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.mobile = mobile;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return String.format(
                "Member[id=%d, name='%s', address='%s', email='%s', mobile='%s']",
                id, name, address, email, mobile
        );
    }
}
