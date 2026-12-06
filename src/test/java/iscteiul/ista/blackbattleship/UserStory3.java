package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class associada ao cenário US03 (Consultar as regras dos jogos).
 * Encapsula localizadores e métodos para inspecionar a área explicativa e regras da Batalha Naval.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final By cookieButton = By.xpath("//button[contains(., 'Accept') or contains(., 'Concordar') or contains(., 'Agree')]");
    // Localizador flexível para o título da secção de regras/instruções
    private final By rulesHeading = By.xpath(
            "//h2[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'rules') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'how to play') " +
                    "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'regras')] " +
                    "| //*[contains(@class, 'rules-title')] | //*[contains(@class, 'how-to-play')]"
    );
    // Localizador para o bloco de texto explicativo com parágrafos das regras
    private final By rulesContent = By.xpath(
            "//section[contains(., 'Battleship') or contains(., 'rules') or contains(., 'fleet')]//p " +
                    "| //div[contains(@class, 'rules') or contains(@class, 'description')]//p"
    );

    /**
     * Construtor da classe iscteiul.ista.blackbattleship.UserStory3.
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navega diretamente para a página do jogo Battleship.
     */
    public void openBattleshipPage() {
        driver.get(BATTLESHIP_URL);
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
            // Prossegue se o aviso não surgir
        }
    }

    /**
     * Faz scroll até à secção das regras do jogo de modo a torná-la visível na janela.
     */
    public void scrollToRulesSection() {
        try {
            WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(rulesHeading));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", heading);
            humanPause(1000);
        } catch (Exception _) {
            // Em caso de variação de estrutura, rola a página para a secção inferior de conteúdo informativo
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight / 2);");
            humanPause(1000);
        }
    }

    /**
     * Valida se o cabeçalho ou secção das regras está visível no ecrã.
     * @return true se o elemento estiver visível; false caso contrário.
     */
    public boolean isRulesHeadingDisplayed() {
        try {
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(rulesHeading));
            return heading.isDisplayed();
        } catch (Exception _) {
            // Alternativa: valida se existem parágrafos explicativos visíveis
            return !driver.findElements(rulesContent).isEmpty();
        }
    }

    /**
     * Obtém o texto do título da secção de regras ou instruções.
     * @return String com o texto apresentado no cabeçalho.
     */
    public String getRulesHeadingText() {
        try {
            return driver.findElement(rulesHeading).getText();
        } catch (Exception _) {
            return "";
        }
    }

    /**
     * Pausa auxiliar para simular o ritmo de navegação humana.
     * @param millis Tempo de paragem em milissegundos.
     */
    private void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }
}