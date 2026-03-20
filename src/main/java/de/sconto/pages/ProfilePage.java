package de.sconto.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * ProfilePage — Page Object страницы профиля пользователя.
 *
 * Принципы:
 *  - Используется только после успешного входа
 *  - Имя передаётся параметром — класс не привязан к конкретному пользователю
 *  - Два варианта: основной + лекционный
 */
public class ProfilePage {

    /* ---------------------- ЛОКАТОРЫ ---------------------- */

    // Элемент в шапке — показывает имя пользователя после входа
    private final SelenideElement userStatus =
            $(".headerElement__status--login");

    /* ---------------------- ДЕЙСТВИЯ ---------------------- */

    /**
     * Клик по имени пользователя в шапке.
     * shouldBe(visible) — ждём пока элемент появится после входа.
     */
    public ProfilePage clickUserStatus() {
        userStatus.shouldBe(visible).click();
        return this;
    }

    /**
     * Основной вариант проверки имени.
     * shouldHave(text()) — проверяет что элемент содержит нужный текст.
     * Не требует точного совпадения — достаточно что текст входит в содержимое.
     */
    public ProfilePage verifyUserName(String name) {
        userStatus.shouldHave(text(name));
        return this;
    }

    /**
     * Вариант с лекции — возвращает сам элемент вместо страницы.
     * Полезно если нужно продолжить цепочку проверок на элементе.
     */
    public SelenideElement verifyUserNameLecture(String name) {
        return $(".titleHeadline").shouldHave(text(name));
    }
}