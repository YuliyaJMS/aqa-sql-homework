package ru.netology;

public class DataHelper {

    public static class AuthInfo {
        private final String login;
        private final String password;

        public AuthInfo(String login, String password) {
            this.login = login;
            this.password = password;
        }

        public String getLogin() { return login; }
        public String getPassword() { return password; }
    }

    public static AuthInfo getValidUser() {
        return new AuthInfo("vasya", "qwerty123");
    }

    public static AuthInfo getInvalidUser() {
        return new AuthInfo("vasya", "wrong_password");
    }

    // Второй демо-пользователь в этой сборке называется petya (не petr)
    public static AuthInfo getBlockedUser() {
        return new AuthInfo("petya", "wrong_password");
    }
}