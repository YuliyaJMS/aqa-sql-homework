package ru.netology.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeInput = $("[data-test-id=code] input");
    private final SelenideElement verifyButton = $("[data-test-id=action-verify]");

    public void visible() {
        codeInput.shouldBe(visible);
    }

    public DashboardPage validVerify(String code) {
        codeInput.type(code);   // было setValue(code) — type() эмулирует посимвольный ввод для React
        verifyButton.click();
        $("[data-test-id=dashboard]").shouldBe(visible);
        return new DashboardPage();
    }
}