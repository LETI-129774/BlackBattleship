package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object do fluxo "jogar contra o robot" do Battleship em papergames.io.
 * <p>
 * Corresponde ao cenário <b>UserStoryTest9</b> do ficheiro TestSuite_129774.side:
 * iniciar um jogo contra o robot e verificar que o tabuleiro 10x10 fica visível.
 * Todos os localizadores CSS/XPath ficam encapsulados nesta classe.
 */
public class UserStory9 {

    /** Driver usado para interagir com o browser. */
    private final WebDriver driver;

    /** URL da página do Battleship. */
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs robot". */
    private static final By PLAY_VS_ROBOT = By.xpath(
            "//*[self::a or self::button][contains(normalize-space(.),'Play vs robot')]");

    /** Dropdown "Select a game" do diálogo de definições. */
    private static final By GAME_SELECT = By.cssSelector("mat-select");

    /** Primeira opção do dropdown (os ids do Angular são dinâmicos, por isso usa-se a tag). */
    private static final By FIRST_OPTION = By.cssSelector("mat-option");

    /** Botão "Continue" do diálogo. */
    private static final By CONTINUE_BUTTON = By.xpath(
            "//mat-dialog-container//button[contains(normalize-space(.),'Continue')]");

    /** Dropdown de jogo dentro do diálogo (opcional). */
    private static final By DIALOG_SELECT = By.cssSelector("mat-dialog-container mat-select");

    /** Indicador do jogador atual (aparece quando o jogo começa). */
    private static final By CURRENT_PLAYER = By.cssSelector(".current-player");

    /** Tabuleiro de jogo. */
    private static final By BOARD = By.cssSelector(".grid, .board, table");

    /** Primeira célula (interseção) do tabuleiro. */
    private static final By FIRST_CELL = By.cssSelector(
            ".ng-star-inserted:nth-child(1) > .undefined:nth-child(1) > .intersection");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Abre a página do Battleship, define a janela para 1280x800 e aceita os cookies.
     */
    public void open() {
        driver.get(BATTLESHIP_URL);
        driver.manage().window().setSize(new Dimension(1280, 800));
        acceptCookiesIfPresent();
    }

    /**
     * Escolhe a modalidade "Play vs robot".
     */
    public void clickPlayVsRobot() {
        waitUntilClickable(PLAY_VS_ROBOT).click();
    }

    /**
     * Abre o dropdown de seleção de jogo no diálogo de definições.
     */
    public void openGameSelect() {
        waitUntilClickable(GAME_SELECT).click();
    }

    /**
     * Seleciona a primeira opção do dropdown.
     */
    public void selectFirstOption() {
        waitUntilClickable(FIRST_OPTION).click();
    }

    /**
     * Confirma as definições carregando em "Continue".
     */
    public void clickContinue() {
        waitUntilClickable(CONTINUE_BUTTON).click();
    }

    /**
     * Executa o fluxo completo: cookies, nickname, "Continue" e, se existir,
     * escolha do jogo.
     */
    public void configureGameAndContinue() {
        acceptCookiesIfPresent();
        if (fillNicknameIfPresent()) {
            confirmDialog();
        }
        selectGameIfPresent();
    }

    /**
     * Aguarda (até 10 segundos) que o indicador de jogador atual fique visível.
     */
    public void waitForGameStart() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(CURRENT_PLAYER));
    }

    /**
     * Indica se o tabuleiro está presente na página.
     *
     * @return {@code true} se o tabuleiro existir
     */
    public boolean isBoardPresent() {
        return !driver.findElements(BOARD).isEmpty();
    }

    /**
     * Indica se a primeira célula do tabuleiro está presente.
     *
     * @return {@code true} se a célula existir
     */
    public boolean isFirstCellPresent() {
        return !driver.findElements(FIRST_CELL).isEmpty();
    }

    /**
     * Aceita o banner de cookies, se aparecer (espera até 5 segundos).
     * Se o banner não existir, não faz nada.
     */
    private void acceptCookiesIfPresent() {
        By consent = By.xpath("//button[contains(@class,'fc-cta-consent')"
                + " or contains(normalize-space(.),'Consent')"
                + " or contains(normalize-space(.),'Accept all')"
                + " or normalize-space(.)='Accept'"
                + " or normalize-space(.)='Agree']");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(consent)).click();
        } catch (org.openqa.selenium.TimeoutException e) {
            // banner de cookies não apareceu
        }
    }

    /**
     * Preenche o nickname, se o diálogo o pedir (espera até 5 segundos).
     *
     * @return {@code true} se o campo de nickname existia e foi preenchido
     */
    private boolean fillNicknameIfPresent() {
        By input = By.cssSelector("mat-dialog-container input[type='text']");
        try {
            WebElement field = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(input));
            String current = field.getAttribute("value");
            if (current == null || current.isEmpty()) {
                field.sendKeys("Paper Man");
            }
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    /**
     * Se o diálogo tiver o dropdown de jogo (espera até 3 segundos), escolhe a
     * primeira opção e confirma. Se não existir, não faz nada.
     */
    private void selectGameIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(DIALOG_SELECT));
        } catch (org.openqa.selenium.TimeoutException e) {
            return;
        }
        waitUntilClickable(DIALOG_SELECT).click();
        waitUntilClickable(FIRST_OPTION).click();
        confirmDialog();
    }

    /**
     * Carrega em "Continue" no diálogo aberto. Se o clique normal for
     * intercetado por outro elemento, usa um clique via JavaScript.
     */
    private void confirmDialog() {
        WebElement button = waitUntilClickable(CONTINUE_BUTTON);
        try {
            button.click();
        } catch (org.openqa.selenium.WebDriverException e) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", button);
        }
    }

    /**
     * Espera que o elemento seja clicável e devolve-o.
     *
     * @param locator localizador do elemento
     * @return o elemento clicável
     */
    private WebElement waitUntilClickable(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
}
