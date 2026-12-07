package TestSuite129773;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static io.qameta.allure.Allure.step;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeOptions;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;

@Epic("BlackBattleship Test Suite")
@Feature("User Stories 10, 12, 13 e 22 (Selenide & Allure Report)")
class SelenideUserStoryTest129773 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final String NICKNAME = "TesterPOM";

    // Localizadores (os mesmos dos cenários gravados no Selenium IDE)
    private static final String FRONT = ".position-relative > .front";
    private static final String PLAY_TOUCH_TARGET = ".w-100:nth-child(2) > .btn .mat-mdc-button-touch-target";
    private static final String PLAY_LABEL = ".w-100:nth-child(2) > .btn .flex-grow-1";
    private static final String PLAY_FRONT = ".w-100:nth-child(2) > .btn > .front";
    private static final String PLAYER_SHIP_CELLS = ".current-player .ship-cell";
    private static final String OPPONENT_SHIP_CELLS = ".opponent .ship-cell";
    private static final String PLAYER_BOARD = "#battleships .current-player .table-board";
    private static final String OPPONENT_BOARD = "#battleships .opponent .table-board";
    private static final String DISABLED_BOARD = ".current-player.disable, .opponent.disable";
    private static final String THIRD_WEAPON = ".weapon-button:nth-child(3) > img";
    private static final String MISSILE_IMAGE = ".weapon-button img[alt='missile']";
    private static final By MISSILE_BADGE = By.xpath(
            "//button[contains(@class,'weapon-button')][.//img[@alt='missile']]"
                    + "//span[contains(@class,'badge')]");

    private static final By NICKNAME_INPUT = By.cssSelector(
            "mat-dialog-container input, .modal input[type='text'], input[formcontrolname='username'],"
                    + " input[name='username'], input[placeholder*='ick' i], input[placeholder*='ame' i]");
    private static final By NICKNAME_CONFIRM = By.xpath(
            "(//mat-dialog-container | //div[contains(@class,'modal')])"
                    + "//button[normalize-space(.)='Continue' or normalize-space(.)='Play'"
                    + " or normalize-space(.)='Confirm' or normalize-space(.)='OK'"
                    + " or normalize-space(.)='Save' or normalize-space(.)='Start']");

    @BeforeAll
    static void setupConfig() {
        Configuration.browser = "chrome";
        Configuration.timeout = 12000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.reopenBrowserOnFail = true;

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(false)
        );
    }

    @AfterAll
    static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    // ------------------------------------------------------------------
    // Testes
    // ------------------------------------------------------------------

    @Test
    @Story("US10 - Visualizar os meus navios no tabuleiro")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US10 (Selenide) - O tabuleiro apresenta células com navios")
    void testUS10VisualizarNavios() {
        openBattleship(1160, 744);

        step("Passar o rato sobre o elemento 'front'", () -> {
            $(FRONT).hover();
            mouseOut($(FRONT));
        });
        step("Clicar em jogar contra o robot", () -> {
            $(PLAY_LABEL).hover();
            safeClick($(PLAY_LABEL));
        });
        enterNicknameAndConfirm();

        waitForPlayerShips();
        step("Verificar que existem células com navios", () ->
                $$(".ship-cell").shouldHave(sizeGreaterThan(0)));
    }

    @Test
    @Story("US12 - O tabuleiro do adversário não revela os navios")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US12 (Selenide) - O tabuleiro do adversário existe mas não mostra navios")
    void testUS12TabuleiroAdversarioSemNavios() {
        openBattleship(1160, 744);

        hoverPlayTouchTarget();
        step("Clicar em jogar contra o robot", () -> {
            $(PLAY_LABEL).hover();
            safeClick($(PLAY_LABEL));
            mouseOut($(PLAY_LABEL));
        });
        enterNicknameAndConfirm();

        waitForPlayerShips();
        step("Verificar que o tabuleiro do adversário existe", () ->
                $(OPPONENT_BOARD).should(exist));
        step("Verificar que o adversário não mostra navios", () ->
                $$(OPPONENT_SHIP_CELLS).shouldHave(size(0)));
    }

    @Test
    @Story("US13 - Estado inicial dos tabuleiros")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US13 (Selenide) - Dois tabuleiros, navios só do jogador e jogador desativado")
    void testUS13EstadoInicialTabuleiros() {
        openBattleship(1160, 628);

        hoverPlayTouchTarget();
        step("Clicar em jogar contra o robot", () -> safeClick($(PLAY_LABEL)));
        enterNicknameAndConfirm();

        waitForPlayerShips();
        step("Verificar que existem os dois tabuleiros", () -> {
            $(PLAYER_BOARD).should(exist);
            $(OPPONENT_BOARD).should(exist);
        });
        step("Verificar que só o jogador vê os seus navios", () -> {
            $$(PLAYER_SHIP_CELLS).shouldHave(sizeGreaterThan(0));
            $$(OPPONENT_SHIP_CELLS).shouldHave(size(0));
        });
        step("Verificar que o jogador atual está desativado", () ->
                $$(DISABLED_BOARD).shouldHave(sizeGreaterThan(0)));
    }

    @Test
    @Story("US22 - Arma míssil disponível")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US22 (Selenide) - A arma míssil está disponível com 2 unidades")
    void testUS22ArmaMissil() {
        openBattleship(1160, 628);

        step("Passar o rato sobre o botão de jogar", () -> $(PLAY_FRONT).hover());
        step("Carregar, libertar e clicar no botão de jogar", () -> {
            actions().clickAndHold($(PLAY_FRONT).toWebElement()).perform();
            actions().moveToElement($(PLAY_LABEL).toWebElement()).release().perform();
            safeClick($(PLAY_FRONT));
            mouseOut($(PLAY_FRONT));
        });
        enterNicknameAndConfirm();

        step("Deslocar a página para o topo", () -> executeJavaScript("window.scrollTo(0,0)"));
        step("Passar o rato sobre a terceira arma", () -> {
            $(THIRD_WEAPON).hover();
            mouseOut($(THIRD_WEAPON));
        });
        step("Deslocar a página para o topo", () -> executeJavaScript("window.scrollTo(0,0)"));

        step("Verificar que a arma míssil está visível", () ->
                $(MISSILE_IMAGE).shouldBe(visible));
        step("Verificar que a arma míssil tem 2 unidades", () ->
                $(MISSILE_BADGE).shouldHave(exactText("2")));
    }

    // ------------------------------------------------------------------
    // Métodos auxiliares
    // ------------------------------------------------------------------

    /** Abre a página do jogo, define o tamanho da janela e aceita os cookies. */
    private void openBattleship(int width, int height) {
        step("Abrir a página do Battleship (janela " + width + "x" + height + ")", () -> {
            open(URL);
            WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
            acceptCookies();
        });
    }

    /** Aceita o banner de cookies, caso exista (tenta vários botões conhecidos). */
    private void acceptCookies() {
        By[] candidates = {
                By.cssSelector("button.fc-cta-consent"),
                By.id("onetrust-accept-btn-handler"),
                By.cssSelector("#didomi-notice-agree-button"),
                By.xpath("//button[normalize-space(.)='Consent' or normalize-space(.)='Accept'"
                        + " or normalize-space(.)='Accept all' or normalize-space(.)='Agree'"
                        + " or normalize-space(.)='I agree' or normalize-space(.)='Aceitar'"
                        + " or normalize-space(.)='Aceitar tudo']")
        };
        for (By locator : candidates) {
            SelenideElement button = $(locator);
            try {
                button.shouldBe(visible, Duration.ofSeconds(3));
                button.click(ClickOptions.usingJavaScript());
                sleep(800);
                return;
            } catch (AssertionError _) {
                // Este botão não existe; tenta o seguinte
            }
        }
    }

    /** Escreve o nome do jogador no diálogo que surge ao iniciar o jogo e confirma. */
    private void enterNicknameAndConfirm() {
        step("Escrever o nome do jogador e confirmar", () -> {
            SelenideElement input = $(NICKNAME_INPUT);
            try {
                input.shouldBe(visible, Duration.ofSeconds(5));
            } catch (AssertionError _) {
                return; // O diálogo não apareceu (nome já guardado)
            }
            input.setValue(NICKNAME);
            sleep(500);

            SelenideElement confirm = $(NICKNAME_CONFIRM);
            if (confirm.exists()) {
                confirm.click(ClickOptions.usingJavaScript());
            } else {
                input.pressEnter();
            }
        });
    }

    /**
     * Aguarda que haja pelo menos uma célula de navio do jogador visível. Só conta
     * as células visíveis porque o tabuleiro pode estar parcialmente cortado.
     */
    private void waitForPlayerShips() {
        step("Aguardar que os navios do jogador estejam visíveis", () ->
                $$(PLAYER_SHIP_CELLS).filterBy(visible).shouldHave(sizeGreaterThan(0)));
    }

    /** Passa o rato pela área sensível ao toque do botão de jogar (apenas visual). */
    private void hoverPlayTouchTarget() {
        step("Passar o rato sobre a área sensível ao toque do botão de jogar", () -> {
            try {
                $(PLAY_TOUCH_TARGET).hover();
                mouseOut($(PLAY_TOUCH_TARGET));
            } catch (AssertionError | WebDriverException _) {
                // Ação apenas visual: não falha o teste
            }
        });
    }

    /** Clica num elemento; se o clique normal falhar, repete-o via JavaScript. */
    private void safeClick(SelenideElement element) {
        try {
            element.click();
        } catch (AssertionError | WebDriverException _) {
            element.click(ClickOptions.usingJavaScript());
        }
    }

    /** Simula a saída do rato de um elemento (dispara o evento mouseout). */
    private void mouseOut(SelenideElement element) {
        if (element.exists()) {
            executeJavaScript("arguments[0].dispatchEvent(new MouseEvent('mouseout',{bubbles:true}));",
                    element.toWebElement());
        }
    }
}