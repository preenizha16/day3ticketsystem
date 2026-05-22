package com.day3ticketsystem.models;

public class User {
    private String username;
    private int age;
    public User(String username, int age) {
        this.username = username;
        this.age = age;
    }
    public String getUsername() {
        return username;
    }
    public int getAge() {
        return age;
    }
    @Override
    public String toString() {
        return "user: " + username + ", age: " + age;
    }
}
