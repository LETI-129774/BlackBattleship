package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class associada ao cenário de teste US01 (Acesso à plataforma).
 * Encapsula os localizadores e operações de interação com a página inicial do papergames.io.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // URL base da plataforma
    private static final String URL = "https://papergames.io/en";

    // Localizadores (CSS e XPath)
    private final By cookieButton = By.xpath("//button[contains(., 'Accept') or contains(., 'Concordar') or contains(., 'Agree')]");
    private final By navBar = By.cssSelector("nav.navbar, header, .navbar-brand");
    private final By pageTitleOrLogo = By.cssSelector("header a, nav a, header img, header svg, a[href='/'], a[href='/en']");
    /**
     * Construtor da Page Object Class.
     * @param driver Instância do WebDriver utilizada na execução dos testes.
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navega para a página inicial do papergames.io e aguarda carregamento inicial.
     */
    public void openHomePage() {
        driver.get(URL);
        humanPause(1500);
    }

    /**
     * Trata o banner de consentimento de cookies, caso esteja visível na página.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement btn = shortWait.until(ExpectedConditions.elementToBeClickable(cookieButton));
            btn.click();
            humanPause(1000);
        } catch (Exception _) {
            // Se o banner não surgir, prossegue normalmente
        }
    }

    /**
     * Valida se a barra de navegação principal da plataforma se encontra visível.
     * @return true se a barra de navegação estiver visível; false caso contrário.
     */
    public boolean isNavBarDisplayed() {
        try {
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(navBar));
            return header.isDisplayed();
        } catch (Exception _) {
            return false;
        }
    }

    /**
     * Valida se o logótipo/título da plataforma está acessível na página inicial.
     * @return true se o elemento estiver presente; false caso contrário.
     */
    public boolean isLogoDisplayed() {
        try {
            WebElement logo = wait.until(ExpectedConditions.presenceOfElementLocated(pageTitleOrLogo));
            return logo.isDisplayed();
        } catch (Exception _) {
            return false;
        }
    }

    /**
     * Obtém o título da janela do navegador.
     * @return String com o título da página.
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Pausa auxiliar para tornar o ritmo de execução visualmente percetível.
     * @param millis Tempo de pausa em milissegundos.
     */
    private void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }
}