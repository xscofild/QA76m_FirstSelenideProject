package de.sconto.stepDefinitions;

import com.codeborne.selenide.Selenide;
import de.sconto.credentials.TestCredentials;
import de.sconto.pages.HomePage;
import de.sconto.pages.LoginPage;
import de.sconto.pages.ProfilePage;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * LoginSteps — реализация шагов из login.feature.
 *
 * Принципы:
 *  - Никакой логики в шагах — только вызовы Page Object методов
 *  - Page Objects создаются по мере перехода между страницами
 *  - Два варианта: основной + лекционный
 */
public class LoginSteps {

    /* ---------------------- СТРАНИЦЫ ---------------------- */

    // homePage создаём сразу — нужен с первого шага
    // loginPage и profilePage создаются после соответствующих переходов
    HomePage    homePage    = new HomePage();
    LoginPage   loginPage;
    ProfilePage profilePage;

    /* ---------------------- GIVEN ---------------------- */

    /**
     * Открывает главную страницу и закрывает cookie-баннер.
     * Обязательный первый шаг — без него баннер блокирует все клики.
     */
    @Given("User is on HomePage")
    public void user_is_on_home_page() {
        homePage.openPage();
        homePage.acceptCookies();
    }

    /*  Вариант с лекции:
    @Given("User is on HomePage")
    public void userIsOnHomePage() {
        homePage = open("https://www.sconto.de/", HomePage.class);
        getWebDriver().manage().window().maximize();
        homePage.acceptCookies();
    }
    */

    /* ---------------------- WHEN ---------------------- */

    /**
     * Клик по иконке входа — переходим на LoginPage.
     * Результат сохраняем — без этого следующий шаг получит null и упадёт.
     */
    @When("User clicks on Login icon")
    public void user_clicks_on_login_icon() {
        loginPage = homePage.clickLoginIcon();
    }

    /*  Вариант с лекции:
    @When("User clicks on Login icon")
    public void click_On_Login_Icon() {
        homePage.clickOnLoginIcon();
    }
    */

    /* ---------------------- AND ---------------------- */

    /**
     * Вводим email и пароль в форму логина.
     * Значения берутся из SCONTO_EMAIL и SCONTO_PASSWORD (env или -D), не из исходников.
     */
    @And("User enters correct data")
    public void user_enters_correct_data() {
        loginPage.enterEmail(TestCredentials.email());
        loginPage.enterPassword(TestCredentials.password());
    }

    /*  Вариант с лекции:
    @And("User enters correct data")
    public void user_Enters_Correct_Data() {
        loginPage = Selenide.page(LoginPage.class);
        loginPage.enterData(TestCredentials.email(), TestCredentials.password());
    }
    */

    /**
     * Клик по кнопке входа — переходим на ProfilePage.
     * Результат сохраняем — без этого следующий шаг получит null и упадёт.
     */
    @And("User clicks on Anmelden button")
    public void user_clicks_on_anmelden_button() {
        profilePage = loginPage.clickLoginButton();
    }

    /*  Вариант с лекции:
    @And("User clicks on Anmelden button")
    public void click_On_Anmelden_Button() {
        loginPage.clickOnLoginButtonLecture();
    }
    */

    /**
     * Клик по имени пользователя в шапке.
     * shouldBe(visible) в ProfilePage — ждём пока элемент появится после входа.
     */
    @And("User clicks on User status")
    public void user_clicks_on_user_status() {
        profilePage.clickUserStatus();
    }

    /*  Вариант с лекции:
    @And("User clicks on User status")
    public void click_On_User_Status() {
        homePage = Selenide.page(HomePage.class);
        homePage.clickOnUserStatusLecture();
    }
    */

    /* ---------------------- THEN ---------------------- */

    /**
     * Проверяем что имя пользователя отображается в шапке.
     * Имя берётся из SCONTO_DISPLAY_NAME, не из исходников.
     * shouldHave(text()) — не требует точного совпадения, достаточно что текст входит в содержимое.
     * Финальный assert — подтверждает успешный вход.
     */
    @Then("User verifies his name is displayed")
    public void user_verifies_his_name_is_displayed() {
        profilePage.verifyUserName(TestCredentials.displayName());
    }

    /*  Вариант с лекции:
    @Then("User verifies his name is displayed")
    public void verify_his_user_name() {
        profilePage = Selenide.page(ProfilePage.class);
        profilePage.verifyUserName(TestCredentials.displayName());
    }
    */

    /* ---------------------- AFTER ---------------------- */

    /**
     * Закрывает браузер после каждого сценария.
     * Запускается автоматически — даже если тест упал.
     */
    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}