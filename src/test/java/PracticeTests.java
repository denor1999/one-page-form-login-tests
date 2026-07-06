import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.$;

public class PracticeTests {

    @Test
    void loginTest(){
        Selenide.open("https://qa-guru.github.io/one-page-form/login.html");
        $("");
    }
}
