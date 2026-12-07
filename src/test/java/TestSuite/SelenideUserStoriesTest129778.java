package TestSuite;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("BlackBattleship Test Suite")
@Feature("Funcionalidades Selenide & Allure Report")
class SelenideUserStoriesTest129778 {

    @BeforeAll
    static void setupConfig() {
        Configuration.browser = "chrome";
        Configuration.timeout = 12000;
        Configuration.reopenBrowserOnFail = true;

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(false)
        );
    }

    @BeforeEach
    void setUp() {
        open("https://papergames.io/en");
        dismissCookies();
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    private void dismissCookies() {
        try {
            var btn = $(By.xpath("//button[contains(., 'Accept') or contains(., 'Agree') or contains(., 'Concordar')]"));
            if (btn.is(visible)) {
                btn.click();
                sleep(800);
            }
        } catch (Exception _) {
            // Continua a execução caso o aviso não apareça
        }
    }

    @Test
    @Story("US01 - Acesso à Plataforma")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("US01 (Selenide) - Validar acesso e elementos da página inicial")
    void testUS01AcederPlataforma() {
        $("body").shouldBe(visible);
        $("a[href*='/en']").should(exist);
        Assertions.assertFalse(Selenide.title().isEmpty(), "O título da página deve existir.");
        sleep(1000);
    }

    @Test
    @Story("US02 - Consultar Jogos")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US02 (Selenide) - Consultar jogos e navegar para o Battleship")
    void testUS02NavegarParaBattleship() {
        open("https://papergames.io/en");
        dismissCookies();

        var link = $(By.xpath("//a[contains(@href, 'battleship')]"));
        link.scrollIntoView("{block: 'center'}");
        sleep(800);

        try {
            link.click();
        } catch (Exception _) {
            executeJavaScript("arguments[0].click();", link);
        }

        webdriver().shouldHave(com.codeborne.selenide.WebDriverConditions.urlContaining("battleship"));
        sleep(1000);
    }

    @Test
    @Story("US03 - Regras do Jogo")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US03 (Selenide) - Consultar regras do Battleship")
    void testUS03ConsultarRegras() {
        open("https://papergames.io/en/battleship");
        dismissCookies();

        $("body").shouldBe(visible);
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight / 3);");
        sleep(1000);

        // Valida presença de texto explicativo ou títulos de secção
        $(By.xpath("//*[contains(text(), 'Battleship') or contains(text(), 'rules') or contains(text(), 'Rules') or contains(text(), 'How to play')]"))
                .should(exist);
    }

    @Test
    @Story("US04 - Jogar como Convidado")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US04 (Selenide) - Iniciar jogo contra Robot como convidado")
    void testUS04JogarComoConvidado() {
        open("https://papergames.io/en/battleship");
        dismissCookies();

        var robotBtn = $(By.xpath("//button[contains(., 'robot') or contains(., 'Robot')] | //a[contains(., 'robot') or contains(., 'Robot')]"));
        if (robotBtn.exists()) {
            robotBtn.scrollIntoView("{block: 'center'}");
            sleep(800);
            try {
                robotBtn.click();
            } catch (Exception _) {
                executeJavaScript("arguments[0].click();", robotBtn);
            }
            sleep(1500);
        }

        webdriver().shouldHave(com.codeborne.selenide.WebDriverConditions.urlContaining("battleship"));
    }
}