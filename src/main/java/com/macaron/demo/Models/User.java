package com.macaron.demo.Models;


import jakarta.persistence.*;

@Entity
@Table(name="users")

public class User {
    @Id
    // db auto_increment
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "username")
    private String username;
    @Column(name = "email")
    private String email;

    @Column(name="password")
    private String passwaord;
    // todo 實際應用環境切勿使用明碼儲存

    @Column(name="role")
    private String role;

    public User(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return passwaord;
    }

    public void setPassword(String passwaord) {
        this.passwaord = passwaord;
    }

    public User(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public User() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //public String getPwd() {
    //    return pwd;
    //}

    //public void setPwd(String pwd) {
    //    this.pwd = pwd;
    //}

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';

    }
}