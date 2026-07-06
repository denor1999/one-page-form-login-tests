import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTests extends TestBase{

    @Test
    void loginTest(){
        open("/login.html");
        $("#login-input").setValue("user1");
        $("#password-input").setValue("password1");
        $("#submit-button").click();
        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
    }

    @Test
    @Disabled("Login by press Enter is not implemented yet")
    void successfulAuthorizationWithPressEnterTest(){
        open("/login.html");
        $("#login-input").setValue("user1");
        $("#password-input").setValue("password1");
        $("#submit-button").pressEnter();
        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
    }

    @Test
    void wrongPasswordAuthorizationTest(){
        open("/login.html");
        $("#login-input").setValue("user1");
        $("#password-input").setValue("wrong password");
        $("#submit-button").pressEnter();
        $("[data-testid=error-message]").shouldHave(text("Wrong login or password"));
    }

    //Wrong name test
    @Test
    void nullLoginFieldTest(){
        open("/login.html");
        $("#password-input").setValue("password1");
        $("#submit-button").pressEnter();
        $("[data-testid=error-message]").shouldHave(text("Login is required (minimum 3 characters)"));
    }

    @Test
    void emptyPasswordTest(){
        //Придерживаться одного стиля
        open("/login.html");
        $("#login-input").setValue("user1");
        $("#submit-button").pressEnter();
        $("[data-testid=error-message]").shouldHave(text("Password is required (minimum 6 characters)"));
    }

    //Разбить на несколько тестов. В одном тесте проверяем только одно.
    @Test
    void successfulAuthorizationAndLogoutTest(){
        open("/login.html");
        $("#login-input").setValue("user1");
        $("#password-input").setValue("password1").pressEnter();
        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
        $("#logout-button").click();
        $("[data-testid=login-form-title]").shouldHave(text("Login Form"));
    }

    //Don't use in Login form tests. Create new class
    @Test
    void headerClickButtonsTest(){
        open("/login.html");
        $("[data-testid=forms-link]").click();
        $("[class=demo-section-title]").shouldHave(text("Demo pages"));
    }

    @Test
    void footerIsVisibleOnTextBoxFormTest(){
        open("/login.html");
        $("[data-testid=clubs-link]").click();
        $("[class=site-footer").shouldBe(visible);
    }
}
