package iscteiul.ista.blackbattleship;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da página do jogo Battleship em
 * <a href="https://papergames.io/en/battleship">papergames.io</a>.
 * <p>
 * Encapsula os localizadores CSS e as operações sobre a página necessárias ao
 * cenário <b>UserStoryTest13</b> do ficheiro <code>TestSuite_129773.side</code>:
 * iniciar um jogo e verificar a presença dos dois tabuleiros, dos navios do
 * jogador e do estado desativado do jogador atual. As asserções (JUnit) ficam
 * em {@link UserStory13Test}.
 * </p>
 *
 * @see UserStory13Test
 */
public class UserStory13 {

    /** URL da página do jogo Battleship. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera (em segundos) por elementos da página. */
    private static final int TIMEOUT_SECONDS = 10;

    /** Largura da janela do browser utilizada no teste. */
    private static final int WINDOW_WIDTH = 1160;

    /** Altura da janela do browser utilizada no teste. */
    private static final int WINDOW_HEIGHT = 628;

    /** Localizador CSS da área sensível ao toque do botão de jogar. */
    private static final By PLAY_TOUCH_TARGET =
            By.cssSelector(".w-100:nth-child(2) > .btn .mat-mdc-button-touch-target");

    /** Localizador CSS do texto do botão que inicia o jogo. */
    private static final By PLAY_BUTTON = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador CSS do tabuleiro do jogador atual. */
    private static final By PLAYER_BOARD = By.cssSelector("#battleships .current-player .table-board");

    /** Localizador CSS do tabuleiro do adversário. */
    private static final By OPPONENT_BOARD = By.cssSelector("#battleships .opponent .table-board");

    /** Localizador CSS das células com navios do jogador atual. */
    private static final By PLAYER_SHIP_CELLS = By.cssSelector(".current-player .ship-cell");

    /** Localizador CSS das células com navios do adversário. */
    private static final By OPPONENT_SHIP_CELLS = By.cssSelector(".opponent .ship-cell");

    /** Localizador CSS do jogador atual quando está desativado (sem a vez). */
    private static final By PLAYER_DISABLED = By.cssSelector(".current-player.disable, .opponent.disable");

    /** Tempo máximo de espera (em segundos) por elementos opcionais (cookies, nome). */
    private static final int OPTIONAL_TIMEOUT_SECONDS = 5;

    /**
     * Localizadores possíveis do botão de aceitar cookies. Os diferentes
     * fornecedores de consentimento usam seletores distintos, por isso são
     * tentados por ordem.
     */
    private static final List<By> COOKIE_ACCEPT_BUTTONS = List.of(
            By.cssSelector("button.fc-cta-consent"),
            By.id("onetrust-accept-btn-handler"),
            By.cssSelector("#didomi-notice-agree-button"),
            By.xpath("//button[normalize-space(.)='Consent' or normalize-space(.)='Accept'"
                    + " or normalize-space(.)='Accept all' or normalize-space(.)='Agree'"
                    + " or normalize-space(.)='I agree' or normalize-space(.)='Aceitar'"
                    + " or normalize-space(.)='Aceitar tudo']"));

    /** Localizador CSS do campo onde se escreve o nome (nickname) do jogador. */
    private static final By NICKNAME_INPUT = By.cssSelector(
            "mat-dialog-container input, .modal input[type='text'], input[formcontrolname='username'],"
                    + " input[name='username'], input[placeholder*='ick' i], input[placeholder*='ame' i]");

    /** Localizador XPath do botão que confirma o nome dentro do diálogo. */
    private static final By NICKNAME_CONFIRM_BUTTON = By.xpath(
            "(//mat-dialog-container | //div[contains(@class,'modal')])"
                    + "//button[normalize-space(.)='Continue' or normalize-space(.)='Play'"
                    + " or normalize-space(.)='Confirm' or normalize-space(.)='OK'"
                    + " or normalize-space(.)='Save' or normalize-space(.)='Start']");

    /** Driver do Selenium utilizado para controlar o browser. */
    private final WebDriver driver;

    /** Objeto de espera explícita reutilizado pelos métodos. */
    private final WebDriverWait wait;

    /** Objeto Actions utilizado para simular movimentos do rato. */
    private final Actions actions;

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} já inicializada
     */
    public UserStory13(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
        this.actions = new Actions(driver);
    }

    /**
     * Abre a página do jogo e define a dimensão da janela (1160x628).
     */
    public void open() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
    }

    /**
     * Passa o rato por cima e depois retira-o da área sensível ao toque do botão
     * de jogar (<code>mouseOver</code> + <code>mouseOut</code>).
     */
    public void hoverPlayTouchTarget() {
        WebElement target = wait.until(ExpectedConditions.presenceOfElementLocated(PLAY_TOUCH_TARGET));
        actions.moveToElement(target).perform();
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new MouseEvent('mouseout', {bubbles: true}));", target);
    }

    /**
     * Clica no botão que inicia o jogo.
     */
    public void clickPlayButton() {
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(PLAY_BUTTON)));
    }

    /**
     * Aguarda (até 10 segundos) que as células com navios do jogador atual
     * fiquem visíveis.
     *
     * @return {@code true} se ficaram visíveis dentro do tempo limite
     */
    public boolean waitForPlayerShipCellsVisible() {
        return waitForAnyDisplayed(PLAYER_SHIP_CELLS);
    }

    /**
     * Verifica se o tabuleiro do jogador atual está presente.
     *
     * @return {@code true} se existir o tabuleiro do jogador
     */
    public boolean isPlayerBoardPresent() {
        return !driver.findElements(PLAYER_BOARD).isEmpty();
    }

    /**
     * Verifica se o tabuleiro do adversário está presente.
     *
     * @return {@code true} se existir o tabuleiro do adversário
     */
    public boolean isOpponentBoardPresent() {
        return !driver.findElements(OPPONENT_BOARD).isEmpty();
    }

    /**
     * Verifica se há células com navios no tabuleiro do jogador atual.
     *
     * @return {@code true} se existir pelo menos um <code>.current-player .ship-cell</code>
     */
    public boolean isPlayerShipCellPresent() {
        return !driver.findElements(PLAYER_SHIP_CELLS).isEmpty();
    }

    /**
     * Verifica se há células com navios visíveis no tabuleiro do adversário.
     *
     * @return {@code true} se existir pelo menos um <code>.opponent .ship-cell</code>
     */
    public boolean isOpponentShipCellPresent() {
        return !driver.findElements(OPPONENT_SHIP_CELLS).isEmpty();
    }

    /**
     * Verifica se o jogador atual se encontra no estado desativado.
     *
     * @return {@code true} se existir o elemento <code>.current-player.disable</code>
     */
    public boolean isPlayerDisabled() {
        return !driver.findElements(PLAYER_DISABLED).isEmpty();
    }

    /**
     * Aceita o banner de cookies, caso exista. Se nenhum botão conhecido aparecer
     * em {@value #OPTIONAL_TIMEOUT_SECONDS} segundos, assume que o banner não foi
     * apresentado e continua.
     *
     * @return {@code true} se foi clicado um botão de aceitar cookies
     */
    public boolean acceptCookies() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(OPTIONAL_TIMEOUT_SECONDS));
        for (By locator : COOKIE_ACCEPT_BUTTONS) {
            try {
                WebElement button = shortWait.until(ExpectedConditions.elementToBeClickable(locator));
                safeClick(button);
                return true;
            } catch (TimeoutException e) {
                // tenta o localizador seguinte
            }
        }
        return false;
    }

    /**
     * Escreve o nome do jogador no diálogo que surge ao iniciar o jogo. Se o
     * campo não aparecer em {@value #OPTIONAL_TIMEOUT_SECONDS} segundos (por
     * exemplo, porque o nome já está guardado), não faz nada.
     *
     * @param nickname nome a escrever no campo
     * @return {@code true} se o campo foi encontrado e preenchido
     */
    public boolean enterNickname(String nickname) {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(OPTIONAL_TIMEOUT_SECONDS));
        try {
            WebElement input = shortWait.until(ExpectedConditions.elementToBeClickable(NICKNAME_INPUT));
            input.clear();
            input.sendKeys(nickname);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Confirma o nome introduzido para continuar para o jogo. Clica no botão de
     * confirmação do diálogo; se não existir, prime ENTER no campo do nome.
     *
     * @return {@code true} se foi clicado um botão ou premido ENTER;
     *         {@code false} se não foi encontrado nem botão nem campo
     */
    public boolean confirmNickname() {
        List<WebElement> buttons = driver.findElements(NICKNAME_CONFIRM_BUTTON);
        if (!buttons.isEmpty()) {
            safeClick(buttons.get(0));
            return true;
        }
        List<WebElement> inputs = driver.findElements(NICKNAME_INPUT);
        if (!inputs.isEmpty()) {
            inputs.get(0).sendKeys(Keys.ENTER);
            return true;
        }
        return false;
    }

    /**
     * Recolhe informação de diagnóstico para ajudar a corrigir localizadores:
     * guarda uma captura de ecrã e o HTML da página em <code>target/debug/</code>
     * e devolve a lista de campos e botões visíveis (tag, classe, id, name,
     * placeholder e texto).
     *
     * @param label prefixo usado nos nomes dos ficheiros gerados
     * @return descrição textual dos elementos interativos visíveis
     */
    public String dumpDebugInfo(String label) {
        String script = "var out=[];"
                + "document.querySelectorAll('input,button,mat-dialog-container,[role=dialog]').forEach(function(e){"
                + "var r=e.getBoundingClientRect(); if(r.width===0||r.height===0){return;}"
                + "out.push(e.tagName.toLowerCase()+' | class='+e.className+' | id='+e.id"
                + "+' | name='+(e.getAttribute('name')||'')+' | placeholder='+(e.getAttribute('placeholder')||'')"
                + "+' | text='+(e.innerText||'').trim().substring(0,60).replace(/\\n/g,' '));});"
                + "return out.join('\\n');";
        String elements = String.valueOf(((JavascriptExecutor) driver).executeScript(script));
        try {
            Path dir = Path.of("target", "debug");
            Files.createDirectories(dir);
            Path png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(png, dir.resolve(label + ".png"), StandardCopyOption.REPLACE_EXISTING);
            Files.writeString(dir.resolve(label + ".html"), driver.getPageSource(), StandardCharsets.UTF_8);
            Files.writeString(dir.resolve(label + ".txt"), elements, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Não foi possível guardar o diagnóstico: " + e.getMessage());
        }
        return "URL: " + driver.getCurrentUrl() + "\n" + elements;
    }

    /**
     * Clica num elemento; se o clique normal falhar (por exemplo, por estar
     * tapado por outro elemento), repete o clique através de JavaScript.
     *
     * @param element elemento a clicar
     */
    private void safeClick(WebElement element) {
        try {
            element.click();
        } catch (org.openqa.selenium.WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Aguarda (até {@value #TIMEOUT_SECONDS} segundos) que pelo menos um dos elementos
     * que correspondem ao localizador esteja visível. Ao contrário de
     * {@link ExpectedConditions#visibilityOfElementLocated(By)}, que só verifica o
     * primeiro elemento encontrado, esta espera ignora elementos que estejam
     * escondidos (por exemplo, cortados pela área visível do tabuleiro).
     *
     * @param locator localizador dos elementos
     * @return {@code true} se algum elemento ficou visível dentro do tempo limite
     */
    private boolean waitForAnyDisplayed(By locator) {
        try {
            wait.until(d -> {
                for (WebElement element : d.findElements(locator)) {
                    try {
                        if (element.isDisplayed()) {
                            return true;
                        }
                    } catch (org.openqa.selenium.StaleElementReferenceException e) {
                        // o elemento foi substituído pelo Angular; continua com os restantes
                    }
                }
                return false;
            });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
