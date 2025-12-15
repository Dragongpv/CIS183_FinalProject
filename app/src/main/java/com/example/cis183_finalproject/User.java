package com.example.cis183_finalproject;

public class User
{
    //this will store info from the Users table into a User
    String username;
    String fname;
    String lname;
    String email;

    public User(String u, String f, String l, String e)
    {
        username = u;
        fname = f;
        lname = l;
        email = e;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
