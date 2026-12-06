package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para validar a US02 (Consultar jogos e navegar para o Battleship).
 */
class UserStory2Test {

    private WebDriver driver;
    private UserStory2 gamesPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        gamesPage = new UserStory2(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US02 - Consultar jogos disponíveis e navegar para o Battleship")
    void testConsultarJogosENavegarParaBattleship() {
        gamesPage.openHomePage();
        gamesPage.acceptCookiesIfPresent();

        assertTrue(gamesPage.areGameCardsVisible(), "A listagem de jogos deve conter opções disponíveis.");

        gamesPage.selectBattleshipGame();

        assertTrue(gamesPage.getCurrentUrl().contains("battleship"),
                "O navegador deve ser redirecionado para a página do jogo Battleship.");
    }
}