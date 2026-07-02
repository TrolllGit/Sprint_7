package org.example;

public class CourierAuth {
    private String login;
    private String password;

    public CourierAuth(String login, String password){
        this.login = login;
        this.password = password;
    }

    public String getLogin(){
        return login;
    }

    public String getPassword(){
        return password;
    }
}
