package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
 * Esta classe encapsula todos os localizadores (CSS) e as operações realizadas
 * sobre a página web necessárias ao cenário <b>UserStoryTest10</b> do ficheiro
 * <code>TestSuite_129773.side</code>: abrir a página, iniciar um jogo contra o
 * computador e verificar que o tabuleiro do jogador apresenta células com
 * navios. As asserções (JUnit) ficam na classe de teste
 * {@link UserStory10Test}.
 * </p>
 *
 * @see UserStory10Test
 */
public class UserStory10 {

    /** URL da página do jogo Battleship. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera (em segundos) por elementos da página. */
    private static final int TIMEOUT_SECONDS = 10;

    /** Largura da janela do browser utilizada no teste. */
    private static final int WINDOW_WIDTH = 1160;

    /** Altura da janela do browser utilizada no teste. */
    private static final int WINDOW_HEIGHT = 744;

    /** Localizador CSS da zona/botão de entrada com a face frontal ("front"). */
    private static final By FRONT_BUTTON = By.cssSelector(".position-relative > .front");

    /** Localizador CSS do botão (texto) que inicia o jogo (2.º bloco "w-100"). */
    private static final By PLAY_BUTTON = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador CSS das células do tabuleiro que contêm navios. */
    private static final By SHIP_CELLS = By.cssSelector(".ship-cell");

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

    /** Objeto de espera explícita (WebDriverWait) reutilizado pelos métodos. */
    private final WebDriverWait wait;

    /** Objeto Actions utilizado para simular movimentos do rato (hover). */
    private final Actions actions;

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} já inicializada; não deve ser
     *               {@code null}
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
        this.actions = new Actions(driver);
    }

    /**
     * Abre a página do jogo Battleship e define a dimensão da janela do browser
     * (1160x744), tal como no cenário original.
     */
    public void open() {
        driver.get(URL);
        driver.manage().window().setSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
    }

    /**
     * Passa o rato por cima e depois retira-o do elemento "front" da página
     * (equivalente a <code>mouseOver</code> + <code>mouseOut</code> no Selenium
     * IDE).
     */
    public void hoverFrontButton() {
        WebElement front = wait.until(ExpectedConditions.visibilityOfElementLocated(FRONT_BUTTON));
        actions.moveToElement(front).perform();
        // mouseOut: dispara o evento "mouseout" no elemento, de forma determinística.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new MouseEvent('mouseout', {bubbles: true}));", front);
    }

    /**
     * Clica no botão que inicia um novo jogo e mantém o rato sobre o mesmo
     * (equivalente a <code>click</code> + <code>mouseOver</code> no Selenium IDE).
     */
    public void clickPlayButton() {
        WebElement play = wait.until(ExpectedConditions.elementToBeClickable(PLAY_BUTTON));
        safeClick(play);
        actions.moveToElement(play).perform();
    }

    /**
     * Aguarda (até 10 segundos) que as células com navios fiquem visíveis no
     * tabuleiro (equivalente a <code>waitForElementVisible</code>).
     *
     * @return {@code true} se as células ficaram visíveis dentro do tempo limite;
     *         {@code false} caso contrário
     */
    public boolean waitForShipCellsVisible() {
        return waitForAnyDisplayed(SHIP_CELLS);
    }

    /**
     * Verifica se existe pelo menos uma célula com navio na página (equivalente a
     * <code>assertElementPresent</code>).
     *
     * @return {@code true} se existir pelo menos um elemento <code>.ship-cell</code>;
     *         {@code false} caso contrário
     */
    public boolean isShipCellPresent() {
        return !driver.findElements(SHIP_CELLS).isEmpty();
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
     */
    public void confirmNickname() {
        List<WebElement> buttons = driver.findElements(NICKNAME_CONFIRM_BUTTON);
        if (!buttons.isEmpty()) {
            safeClick(buttons.get(0));
        } else {
            List<WebElement> inputs = driver.findElements(NICKNAME_INPUT);
            if (!inputs.isEmpty()) {
                inputs.get(0).sendKeys(Keys.ENTER);
            }
        }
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
     * Obtém o número de células com navios atualmente presentes no tabuleiro.
     *
     * @return número de elementos <code>.ship-cell</code> encontrados
     */
    public int getShipCellsCount() {
        return driver.findElements(SHIP_CELLS).size();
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
