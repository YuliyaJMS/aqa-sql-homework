package ru.netology;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.pages.DashboardPage;
import ru.netology.pages.LoginPage;
import ru.netology.pages.VerificationPage;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginTest {

    static {
        Configuration.headless = true;
        Configuration.timeout = 10000;
    }

    @BeforeEach
    public void setUp() {
        DbHelper.resetDatabase();
        open("http://localhost:9999");
    }

    @Test
    public void shouldLoginWithValidData() {
        DataHelper.AuthInfo user = DataHelper.getValidUser();

        VerificationPage verificationPage = new LoginPage().validLogin(user);
        verificationPage.visible();

        String code = null;
        for (int i = 0; i < 10 && code == null; i++) {
            code = DbHelper.getAuthCode();
            if (code == null) sleep(500);
        }
        assertNotNull(code, "Код не найден в БД");

        DashboardPage dashboardPage = verificationPage.validVerify(code);
        dashboardPage.shouldHaveHeading("Личный кабинет");
    }

    @Test
    public void shouldNotLoginWithInvalidPassword() {
        DataHelper.AuthInfo user = DataHelper.getInvalidUser();
        LoginPage loginPage = new LoginPage();
        loginPage.invalidLogin(user);
        loginPage.checkErrorMessage();
    }

    @Test
    public void shouldBlockUserAfterThreeFailedAttempts() {
        DataHelper.AuthInfo user = DataHelper.getBlockedUser();
        LoginPage loginPage = new LoginPage();
        loginPage.invalidLogin(user);
        loginPage.invalidLogin(user);
        loginPage.invalidLogin(user);

        // Читаем статус именно того пользователя, под которым ложились
        String status = DbHelper.getUserStatus(user.getLogin());
        assertEquals("blocked", status);
    }
}