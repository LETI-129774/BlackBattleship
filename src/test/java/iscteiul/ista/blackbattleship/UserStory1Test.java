package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para validar a US01 (Acesso à plataforma papergames.io).
 * Executa os testes automatizados com JUnit e Selenium WebDriver.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 homePage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        homePage = new UserStory1(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US01 - Aceder à plataforma papergames.io e validar carregamento")
    public void testAcederPlataforma() {
        // 1. Abrir a página principal
        homePage.openHomePage();

        // 2. Aceitar cookies se existirem
        homePage.acceptCookiesIfPresent();

        // 3. Asserção: validar que a navegação principal está visível
        assertTrue(homePage.isNavBarDisplayed(), "A barra de navegação deve estar visível após o carregamento.");

        // 4. Asserção: validar que o logótipo/título se encontra disponível
        assertTrue(homePage.isLogoDisplayed(), "O logótipo ou link da plataforma deve estar visível.");

        // 5. Asserção: validar que o título da página foi carregado
        assertNotNull(homePage.getPageTitle(), "O título da página não deve ser nulo.");
    }
}