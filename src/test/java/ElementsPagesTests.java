import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class ElementsPagesTests extends TestBase{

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
