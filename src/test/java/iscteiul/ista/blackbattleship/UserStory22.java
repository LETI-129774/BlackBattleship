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
 * Encapsula os localizadores CSS/XPath e as operações sobre a página necessárias
 * ao cenário <b>UserStoryTest22</b> do ficheiro <code>TestSuite_129773.side</code>:
 * iniciar um jogo e verificar que a arma "míssil" está disponível e com o número
 * de unidades esperado. As asserções (JUnit) ficam em {@link UserStory22Test}.
 * </p>
 *
 * @see UserStory22Test
 */
public class UserStory22 {

    /** URL da página do jogo Battleship. */
    private static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera (em segundos) por elementos da página. */
    private static final int TIMEOUT_SECONDS = 10;

    /** Largura da janela do browser utilizada no teste. */
    private static final int WINDOW_WIDTH = 1160;

    /** Altura da janela do browser utilizada no teste. */
    private static final int WINDOW_HEIGHT = 628;

    /** Localizador CSS da face frontal do botão de jogar. */
    private static final By PLAY_FRONT = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Localizador CSS do texto do botão que inicia o jogo. */
    private static final By PLAY_LABEL = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador CSS da imagem da terceira arma da barra de armas. */
    private static final By THIRD_WEAPON_IMAGE = By.cssSelector(".weapon-button:nth-child(3) > img");

    /** Localizador CSS da imagem da arma "míssil". */
    private static final By MISSILE_IMAGE = By.cssSelector(".weapon-button img[alt='missile']");

    /** Localizador XPath do contador (badge) de unidades da arma "míssil". */
    private static final By MISSILE_BADGE = By.xpath(
            "//button[contains(@class,'weapon-button')][.//img[@alt='missile']]"
                    + "//span[contains(@class,'badge')]");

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

    /** Objeto Actions utilizado para simular ações do rato. */
    private final Actions actions;

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} já inicializada
     */
    public UserStory22(WebDriver driver) {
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
     * Passa o rato sobre a face frontal do botão de jogar
     * (<code>mouseOver</code>).
     */
    public void hoverPlayButton() {
        WebElement front = wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_FRONT));
        actions.moveToElement(front).perform();
    }

    /**
     * Clica no botão de jogar: carrega e liberta o botão do rato sobre o botão
     * (<code>mouseDown</code> + <code>mouseUp</code>), clica na face frontal
     * (<code>click</code>) e retira o rato (<code>mouseOut</code>).
     */
    public void clickPlayButton() {
        WebElement front = wait.until(ExpectedConditions.elementToBeClickable(PLAY_FRONT));
        actions.clickAndHold(front).perform();
        WebElement label = driver.findElement(PLAY_LABEL);
        actions.moveToElement(label).release().perform();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(PLAY_FRONT)));
        mouseOut(PLAY_FRONT);
    }

    /**
     * Desloca a página para o topo (<code>window.scrollTo(0,0)</code>).
     */
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0)");
    }

    /**
     * Passa o rato sobre a terceira arma da barra de armas e retira-o em
     * seguida (<code>mouseOver</code> + <code>mouseOut</code>).
     */
    public void hoverThirdWeapon() {
        WebElement weapon = wait.until(ExpectedConditions.visibilityOfElementLocated(THIRD_WEAPON_IMAGE));
        actions.moveToElement(weapon).perform();
        mouseOut(THIRD_WEAPON_IMAGE);
    }

    /**
     * Aguarda (até 10 segundos) que a arma "míssil" fique visível.
     *
     * @return {@code true} se ficou visível dentro do tempo limite
     */
    public boolean waitForMissileVisible() {
        return waitForAnyDisplayed(MISSILE_IMAGE);
    }

    /**
     * Verifica se a arma "míssil" está presente na página.
     *
     * @return {@code true} se existir a imagem da arma "míssil"
     */
    public boolean isMissilePresent() {
        return !driver.findElements(MISSILE_IMAGE).isEmpty();
    }

    /**
     * Obtém o texto do contador (badge) da arma "míssil", ou seja, o número de
     * unidades disponíveis.
     *
     * @return texto do contador, sem espaços nas extremidades
     */
    public String getMissileBadgeText() {
        return driver.findElement(MISSILE_BADGE).getText().trim();
    }

    /**
     * Simula a saída do rato do elemento localizado, disparando o evento
     * <code>mouseout</code>.
     *
     * @param locator localizador do elemento
     */
    private void mouseOut(By locator) {
        // O elemento pode já ter desaparecido após o clique; nesse caso não há nada a fazer.
        for (WebElement element : driver.findElements(locator)) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].dispatchEvent(new MouseEvent('mouseout', {bubbles: true}));", element);
        }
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
