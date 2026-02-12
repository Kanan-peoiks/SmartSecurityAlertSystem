package com.example.mailsendproject.user;

public class User {
    private String username;
    private String password;
    private String email;
    private int fail;
    private boolean locked;

    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.fail = 0;
        this.locked = false;
    }

    public String getUsername() {return username;}

    public String getPassword() {return password;}

    public String getEmail() {return email;}

    public int getFail() {return fail;}

    public boolean isLocked() {return locked;}

    public void setFail(int fail) {
        this.fail = fail;}

    public void setLocked( boolean locked) {
        this.locked= locked;
    }
}
