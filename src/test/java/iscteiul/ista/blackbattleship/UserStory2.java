package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class associada ao cenário US02 (Consultar os jogos disponíveis).
 * Contém os localizadores e operações para inspecionar os jogos na página inicial
 * e navegar para o jogo Battleship.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String HOME_URL = "https://papergames.io/en";

    private final By cookieButton = By.xpath("//button[contains(., 'Accept') or contains(., 'Concordar') or contains(., 'Agree')]");
    private final By battleshipLink = By.cssSelector("a[href*='/battleship'], a[href*='battleship']");
    private final By gameCards = By.cssSelector("a[href*='/en/']");

    /**
     * Construtor da classe iscteiul.ista.blackbattleship.UserStory2.
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal da plataforma.
     */
    public void openHomePage() {
        driver.get(HOME_URL);
        humanPause(1200);
    }

    /**
     * Trata o banner de consentimento de cookies se estiver presente.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement btn = shortWait.until(ExpectedConditions.elementToBeClickable(cookieButton));
            btn.click();
            humanPause(800);
        } catch (Exception _) {
            // Continua a execução caso o aviso não surja
        }
    }

    /**
     * Valida se existem cartões de jogos na página.
     * @return true se encontrar jogos disponíveis; false caso contrário.
     */
    public boolean areGameCardsVisible() {
        try {
            return !driver.findElements(gameCards).isEmpty();
        } catch (Exception _) {
            return false;
        }
    }

    /**
     * Desloca o ecrã até ao cartão do Battleship e clica nele.
     * Recorre a JavaScript click caso a barra de navegação superior intercete a ação.
     */
    public void selectBattleshipGame() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(battleshipLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        humanPause(1000);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception _) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        humanPause(1500);
    }

    /**
     * Obtém o URL atual no navegador.
     * @return String com o endereço atual.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Pausa auxiliar para tornar as ações observáveis a olho humano.
     * @param millis Tempo de espera em milissegundos.
     */
    private void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }
}