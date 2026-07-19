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
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=login-form]").shouldNotBe(visible);
    }

    @Test
    @Disabled("Login by press Enter is not implemented yet")
    void successfulAuthorizationWithPressEnterTest(){
        open("/login.html");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").pressEnter();
        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
    }

    @Test
    void wrongPasswordAuthorizationTest(){
        open("/login.html");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("wrong password");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Wrong login or password"));
    }

    @Test
    void emptyLoginTest(){
        open("/login.html");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Login is required (minimum 3 characters)"));
    }

    @Test
    void emptyPasswordTest(){
        open("/login.html");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Password is required (minimum 6 characters)"));
    }

    @Test
    void emptyLoginAndPasswordTest(){
        open("/login.html");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Login and password are required (minimum 3 and 6 characters)"));
    }

    @Test
    void shortLoginTest(){
        open("/login.html");
        $("[data-testid=login-input]").setValue("u1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Login must be at least 3 characters"));
    }

    @Test
    void shortPasswordTest(){
        open("/login.html");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("p1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(
                text("Password must be at least 6 characters"));
    }

}
