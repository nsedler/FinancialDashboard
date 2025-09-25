package com.nsedler.finance.dashboard.dto;

import java.time.LocalDateTime;

public class RegisterUserDto {

    private String userName;
    private String userEmail;
    private String userPassword; // plain text not yet hashed

    public String getUserName() { return this.userName; }
    public void setUserName(String username) { this.userName = username; }
    public String getUserEmail() { return this.userEmail; }
    public void setUserEmail(String email) { this.userEmail = email; }
    public String getUserPassword() { return this.userPassword; }
    public void setUserPassword(String password) { this.userPassword = password; }
}
