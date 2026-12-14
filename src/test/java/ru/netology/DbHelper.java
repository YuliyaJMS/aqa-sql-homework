package ru.netology;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {
    private static final String url = "jdbc:mysql://localhost:3306/app";
    private static final String user = "app";
    private static final String password = "password";
    private static final QueryRunner runner = new QueryRunner();

    public static String getAuthCode() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            return runner.query(conn,
                    "SELECT code FROM auth_codes ORDER BY created DESC LIMIT 1",
                    new ScalarHandler<>());
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения кода из БД", e);
        }
    }

    public static String getUserStatus(String login) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            return runner.query(conn,
                    "SELECT status FROM users WHERE login = ?",
                    new ScalarHandler<>(), login);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения статуса", e);
        }
    }

    public static void resetDatabase() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            runner.update(conn, "DELETE FROM auth_codes");
            runner.update(conn, "UPDATE users SET status = 'active'");
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки БД", e);
        }
    }
}