package ru.netology;

import lombok.Value;

public class DataHelper {

    @Value
    public static class AuthInfo {
        String login;
        String password;
    }

    public static AuthInfo getValidUser() {
        return new AuthInfo("vasya", "qwerty123");
    }

    public static AuthInfo getInvalidUser() {
        return new AuthInfo("vasya", "wrong_password");
    }

    public static AuthInfo getBlockedUser() {
        return new AuthInfo("petya", "wrong_password");
    }
}