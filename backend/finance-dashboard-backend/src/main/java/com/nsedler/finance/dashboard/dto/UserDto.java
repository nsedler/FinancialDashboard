package com.nsedler.finance.dashboard.dto;

import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class UserDto {
    private Long userID;
    private String userName;
    private String userEmail;
    private String userRole;
    private LocalDateTime createdDate;

    public UserDto(Long userID, String userName, String userEmail, String userRole, LocalDateTime createdDate) {
        this.userID = userID;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userRole = userRole;
        this.createdDate = createdDate;
    }

    public Long getUserID() { return this.userID; }
    public String getUserName() { return this.userName; }
    public void setUserName(String username) { this.userName = username; }
    public String getUserEmail() { return this.userEmail; }
    public void setUserEmail(String email) { this.userEmail = email; }
    public String getUserRole() { return this.userRole; }
    public void setUserRole(String role) { this.userRole = role; }
    public LocalDateTime getCreatedDate() { return this.createdDate; }
}
