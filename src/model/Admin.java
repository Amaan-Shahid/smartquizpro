package model;

import java.io.Serializable;

public class Admin implements Serializable {

    private String username;
    private String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String user, String pass) {
        return username.equals(user) &&
                password.equals(pass);
    }

    public String getUsername() {
        return username;
    }
}