package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para validar a US03 (Consultar as regras dos jogos).
 */
class UserStory3Test {

    private WebDriver driver;
    private UserStory3 rulesPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        rulesPage = new UserStory3(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US03 - Consultar regras e instruções do jogo Battleship")
    void testConsultarRegrasBattleship() {
        // 1. Aceder à página do jogo Battleship
        rulesPage.openBattleshipPage();
        rulesPage.acceptCookiesIfPresent();

        // 2. Deslocar a visualização até à secção das regras
        rulesPage.scrollToRulesSection();

        // 3. Validar que a área informativa das regras está visível
        assertTrue(rulesPage.isRulesHeadingDisplayed(), "A secção de regras do jogo deve estar visível.");

        // 4. Validar que o cabeçalho contém texto informativo
        String headingText = rulesPage.getRulesHeadingText();
        assertFalse(headingText.isEmpty(), "O título da secção de regras deve conter texto descritivo.");
    }
}