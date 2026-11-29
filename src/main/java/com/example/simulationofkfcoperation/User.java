package com.example.simulationofkfcoperation;

public class User {
    private int userId;
    private String username;
    private String password;
    private String name;
    private String email;
    private String phone;

    public User() {
    }

    public User(int userId, String username, String password, String name, String email, String phone) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public boolean signIn(String username, String password) {
        return this.username != null && this.username.equals(username)
                && this.password != null && this.password.equals(password);
    }

    public void signOut() {

    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password != null && this.password.equals(oldPassword) && newPassword != null && !newPassword.isEmpty()) {
            this.password = newPassword;
            return true;
        }
        return false;
    }

    public String viewProfile() {
        return "ID: " + userId +
                " | Name: " + name +
                " | Username: " + username;
    }


    public int getUserId() {
        return userId; }

    public String getUsername() {
        return username; }

    public String getPassword() {
        return password; }

    public String getName() {
        return name; }

    public String getEmail() {
        return email; }

    public String getPhone() {
        return phone; }


    public void setUserId(int userId) {
        this.userId = userId; }

    public void setUsername(String username) {
        this.username = username; }

    public void setPassword(String password) {
        this.password = password; }

    public void setName(String name) {
        this.name = name; }

    public void setEmail(String email) {
        this.email = email; }

    public void setPhone(String phone) {
        this.phone = phone; }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
