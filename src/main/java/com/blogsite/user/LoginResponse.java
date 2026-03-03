package com.blogsite.user;

public class LoginResponse {

    private String username;
    private String role;
    private String message;

    public LoginResponse(String username, String role) {
        this.username = username;
        this.role     = role;
        this.message  = "Login successful. Pass your username in requests that need identity.";
    }

    public String getUsername() { return username; }
    public String getRole()     { return role; }
    public String getMessage()  { return message; }
}
