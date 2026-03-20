package de.sconto.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.page;

/**
 * LoginPage — Page Object страницы входа.
 *
 * Принципы:
 *  - Локаторы по id — уникальны на странице, максимально стабильны
 *  - shouldBe() только там, где реально нужно
 *  - Два варианта: основной + лекционный
 */
public class LoginPage {

    /* ---------------------- ЛОКАТОРЫ ---------------------- */

    // # в CSS — поиск по id. Id уникален на странице — надёжный локатор
    private final SelenideElement emailField    = $("#loginEmail");
    private final SelenideElement passwordField = $("#loginPassword");
    private final SelenideElement loginButton   = $("#login-submit");

    /* ---------------------- ДЕЙСТВИЯ ---------------------- */

    /**
     * Ввод email.
     * shouldBe(visible) — поле точно отображено и доступно для ввода.
     * setValue() — очищает поле и вводит текст, надёжнее чем sendKeys в Selenium.
     */
    public LoginPage enterEmail(String email) {
        emailField.shouldBe(visible).setValue(email);
        return this;
    }

    /**
     * Ввод пароля.
     */
    public LoginPage enterPassword(String password) {
        passwordField.shouldBe(visible).setValue(password);
        return this;
    }

    /**
     * Вариант с лекции — оба поля в одном методе.
     * val() == setValue(), везде используем единый стиль.
     */
    public LoginPage enterData(String email, String password) {
        emailField.shouldBe(visible).setValue(email);
        passwordField.shouldBe(visible).setValue(password);
        return this;
    }

    /**
     * Основной переход на ProfilePage.
     * shouldBe(enabled) — кнопка готова принимать клики.
     */
    public ProfilePage clickLoginButton() {
        loginButton.shouldBe(visible).shouldBe(enabled).click();
        return new ProfilePage();
    }

    /**
     * Вариант с лекции.
     * page(ProfilePage.class) — Selenide сам создаёт объект текущей страницы.
     */
    public ProfilePage clickOnLoginButtonLecture() {
        loginButton.shouldBe(visible).click();
        return page(ProfilePage.class);
    }
}