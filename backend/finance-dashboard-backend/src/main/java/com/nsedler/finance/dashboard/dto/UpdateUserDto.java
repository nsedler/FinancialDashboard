package com.nsedler.finance.dashboard.dto;

public class UpdateUserDto {

    private String userName;
    private String userEmail;

    public String getUserName() { return this.userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserEmail() { return this.userEmail; }
    public void setUserEmail(String email) { this.userEmail = email; }
}
