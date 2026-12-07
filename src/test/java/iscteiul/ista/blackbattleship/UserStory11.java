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
 * Corresponde ao cenário <b>UserStoryTest11</b> do ficheiro TestSuite_129774.side:
 * iniciar um jogo contra o robot e contar as células ocupadas por navios.
 * Todos os localizadores CSS/XPath ficam encapsulados nesta classe.
 */
public class UserStory11 {

    /** Driver usado para interagir com o browser. */
    private final WebDriver driver;

    /** URL da página do Battleship. */
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs robot". */
    private static final By PLAY_VS_ROBOT = By.xpath(
            "//*[self::a or self::button][contains(normalize-space(.),'Play vs robot')]");

    /** Seta do dropdown do diálogo de definições. */
    private static final By SELECT_ARROW = By.cssSelector("mat-select");

    /** Primeira opção do dropdown (os ids do Angular são dinâmicos, por isso usa-se a tag). */
    private static final By FIRST_OPTION = By.cssSelector("mat-option");

    /** Botão "Continue" do diálogo. */
    private static final By CONTINUE_BUTTON = By.xpath(
            "//mat-dialog-container//button[contains(normalize-space(.),'Continue')]");

    /** Dropdown de jogo dentro do diálogo (opcional). */
    private static final By DIALOG_SELECT = By.cssSelector("mat-dialog-container mat-select");

    /** Células ocupadas por navios. */
    private static final By SHIP_CELLS = By.xpath("//div[contains(@class,'ship-cell')]");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory11(WebDriver driver) {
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
     * Aceita cookies, preenche o nickname e confirma com "Continue" e, se o
     * diálogo tiver o dropdown de jogo, escolhe a primeira opção e confirma.
     */
    public void configureGameAndContinue() {
        acceptCookiesIfPresent();
        if (fillNicknameIfPresent()) {
            confirmDialog();
        }
        selectGameIfPresent();
    }

    /**
     * Aguarda (até 10 segundos) que a célula na linha e coluna indicadas
     * fique visível, o que indica que o tabuleiro foi carregado.
     *
     * @param row    índice da linha (a contar de 0)
     * @param column índice da coluna (a contar de 0)
     */
    public void waitForCell(int row, int column) {
        By cell = By.cssSelector(".cell-" + row + "-" + column);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(cell));
    }

    /**
     * Conta as células do tabuleiro ocupadas por navios.
     *
     * @return número de células de navios encontradas
     */
    public int countShipCells() {
        return driver.findElements(SHIP_CELLS).size();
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
