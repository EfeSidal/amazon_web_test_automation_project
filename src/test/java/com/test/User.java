package com.test;

public class User {

    String username;
    String password;

    void login(){
        System.out.println(username + " giriş yapılıyor");
    }
    public static void main(String[] args){
        User user1 = new User();
        user1.username = "efe";
        user1.password = "12";
        user1.login();
        User user2 = new User();
        user2.username = "sdl";
        user2.password = "13";
        user2.login();
    }
}
