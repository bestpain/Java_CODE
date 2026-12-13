package com.hackerearth.fullstack.backend.dto.request;

public class SignupRequest {

    private String emailId;
    private String username;
    private String confirmPassword;
    private String password;

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "SignupRequest{" +
                "emailId='" + emailId + '\'' +
                ", username='" + username + '\'' +
                ", confirmPassword='" + confirmPassword + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
