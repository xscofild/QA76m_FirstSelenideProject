package de.sconto.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * HomePage — Page Object главной страницы Sconto.de.
 *
 * Принципы:
 *  - Локаторы стабильные и минималистичные
 *  - shouldBe() только там, где реально нужно
 *  - Два варианта: основной + лекционный
 *  - Комментарии объясняют "почему", а не "что"
 */
public class HomePage {

    /* ---------------------- ЛОКАТОРЫ ---------------------- */

    // CSS по href — стабильный вариант для навигационных элементов
    private final SelenideElement loginIcon =
            $("a[href='/login']");

    // XPath по тексту — надёжнее CSS для cookie-кнопок с динамическими классами
    private final SelenideElement acceptCookiesButton =
            $x("//button[contains(text(),'Alle auswählen')]");

    /* ---------------------- ДЕЙСТВИЯ ---------------------- */

    /**
     * Открывает главную страницу.
     * return this — позволяет цепочки: openPage().acceptCookies()
     */
    public HomePage openPage() {
        open("https://www.sconto.de/");
        return this;
    }

    /**
     * Основной вариант закрытия cookie-баннера.
     *
     * exists() — баннер может не появиться (кэш, A/B тест, окружение)
     * shouldBe(visible) — если есть, ждём появления перед кликом
     */
    public HomePage acceptCookies() {
        if (acceptCookiesButton.exists()) {
            acceptCookiesButton.shouldBe(visible).click();
        }
        return this;
    }

    /**
     * Вариант с лекции.
     * Другой селектор — data-атрибут вместо XPath по тексту.
     */
    public HomePage acceptCookiesLecture() {
        SelenideElement btn = $("[data-accept-action='all']");
        if (btn.exists()) {
            btn.click();
        }
        return this;
    }

    /**
     * Основной переход на LoginPage.
     *
     * shouldBe(visible) — элемент отображён
     * shouldBe(enabled) — элемент готов принимать клики
     */
    public LoginPage clickLoginIcon() {
        loginIcon.shouldBe(visible).shouldBe(enabled).click();
        return new LoginPage();
    }

    /**
     * Вариант с лекции.
     * page(LoginPage.class) — Selenide сам создаёт объект текущей страницы.
     */
    public LoginPage clickOnUserStatusLecture() {
        $(".headerElement__status--login")
                .shouldBe(visible)
                .click();
        return page(LoginPage.class);
    }
}