package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.pages.DashboardPage;
import ru.netology.pages.LoginPage;
import ru.netology.pages.VerificationPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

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

        String code = DbHelper.getAuthCode();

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

        String status = DbHelper.getUserStatus(user.getLogin());
        assertEquals("blocked", status);
    }
}