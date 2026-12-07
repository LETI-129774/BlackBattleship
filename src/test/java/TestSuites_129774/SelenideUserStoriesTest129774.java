package TestSuite129774;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("BlackBattleship Test Suite")
@Feature("Battleship contra robot (TestSuite_129774)")
class SelenideUserStoriesTest129774 {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";
    private static final String PLAYER_NAME = "Paper Man";

    private static final String PLAY_FRIEND =
            "//*[self::a or self::button][contains(normalize-space(.),'Play with a friend')]";
    private static final String PLAY_ROBOT =
            "//*[self::a or self::button][contains(normalize-space(.),'Play vs robot')]";
    private static final String PLAY_RANDOM =
            "//*[self::a or self::button][contains(normalize-space(.),'Play online with a random player')]";
    private static final String CONTINUE_BTN =
            "//mat-dialog-container//button[contains(normalize-space(.),'Continue')]";
    private static final String ABORT_BTN =
            "//button[contains(normalize-space(.),'Abort game')]";

    @BeforeAll
    static void setupConfig() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 12000;
        Configuration.reopenBrowserOnFail = true;
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60000;

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-backgrounding-occluded-windows");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    void setUp() {
        open(BATTLESHIP_URL);
        acceptCookiesIfPresent();
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    // ------------------------------------------------------------------
    // Métodos auxiliares (mesma lógica das Page Objects em Selenium)
    // ------------------------------------------------------------------

    /** Aceita o banner de cookies, se aparecer (espera até 5 segundos). */
    private void acceptCookiesIfPresent() {
        SelenideElement consent = $x("//button[contains(@class,'fc-cta-consent')"
                + " or contains(normalize-space(.),'Consent')"
                + " or contains(normalize-space(.),'Accept all')"
                + " or normalize-space(.)='Accept'"
                + " or normalize-space(.)='Agree']");
        try {
            consent.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError | Exception e) {
            // banner não apareceu
        }
    }

    /** Preenche o nickname se o diálogo o pedir. Devolve true se existia. */
    private boolean fillNicknameIfPresent() {
        SelenideElement field = $("mat-dialog-container input[type='text']");
        try {
            field.shouldBe(visible, Duration.ofSeconds(5));
            String current = field.getValue();
            if (current == null || current.isEmpty()) {
                field.setValue(PLAYER_NAME);
            }
            return true;
        } catch (AssertionError | Exception e) {
            return false;
        }
    }

    /** Carrega em "Continue"; se o clique for intercetado, usa JavaScript. */
    private void confirmDialog() {
        SelenideElement button = $x(CONTINUE_BTN).shouldBe(visible, enabled);
        try {
            button.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].click();", button);
        }
    }

    /** Se o diálogo tiver o dropdown de jogo, escolhe a 1.ª opção e confirma. */
    private void selectGameIfPresent() {
        SelenideElement dialogSelect = $("mat-dialog-container mat-select");
        try {
            dialogSelect.shouldBe(visible, Duration.ofSeconds(3));
        } catch (AssertionError | Exception e) {
            return;
        }
        dialogSelect.click();
        $$("mat-option").first().shouldBe(visible).click();
        confirmDialog();
    }

    /** Fluxo completo: Play vs robot, cookies, nickname, Continue e escolha de jogo. */
    @Step("Iniciar jogo contra o robot")
    private void startRobotGame() {
        SelenideElement robot = $x(PLAY_ROBOT).shouldBe(visible);
        try {
            robot.click();
        } catch (Exception e) {
            executeJavaScript("arguments[0].click();", robot);
        }

        acceptCookiesIfPresent();
        if (fillNicknameIfPresent()) {
            confirmDialog();
        }
        selectGameIfPresent();
    }

    // ------------------------------------------------------------------
    // Testes
    // ------------------------------------------------------------------

    @Test
    @Story("UserStoryTest5 - Modalidades de jogo")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US05 (Selenide) - Verificar as três modalidades de jogo disponíveis")
    void testUS05ModalidadesDeJogo() {
        $x(PLAY_FRIEND).shouldBe(visible);
        $x(PLAY_ROBOT).shouldBe(visible);
        $x(PLAY_RANDOM).shouldBe(visible);
        sleep(1000);
    }

    @Test
    @Story("UserStoryTest9 - Tabuleiro 10x10")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US09 (Selenide) - Tabuleiro visível no jogo contra robot")
    void testUS09TabuleiroVisivel() {
        startRobotGame();

        $(".ship-cell").shouldBe(visible);
        $(".grid, .board, table").should(exist);
        $(".ng-star-inserted:nth-child(1) > .undefined:nth-child(1) > .intersection").should(exist);
        sleep(1000);
    }

    @Test
    @Story("UserStoryTest11 - Colocação de navios")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US11 (Selenide) - Frota colocada com 17 células de navios")
    void testUS11CelulasDeNavios() {
        startRobotGame();

        $(".cell-4-1").shouldBe(visible);
        $$x("//div[contains(@class,'ship-cell')]").shouldHave(size(17));
        sleep(1000);
    }

    @Test
    @Story("UserStoryTest30 - Jogar uma jogada")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US30 (Selenide) - Fazer uma jogada e manter o jogo ativo")
    void testUS30FazerJogada() {
        startRobotGame();

        $(".ship-cell").shouldBe(visible);
        $x("//*[normalize-space(text())='" + PLAYER_NAME + "']").should(exist);
        $x(ABORT_BTN).should(exist);

        SelenideElement celula = $x("(//td[contains(@class,'cell-3-3')])[2]")
                .shouldBe(visible, enabled);
        celula.click();
        sleep(3000);

        $x("//*[normalize-space(text())='" + PLAYER_NAME + "']").should(exist);
    }
}
