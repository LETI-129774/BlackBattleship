package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit 5 do cenário <b>UserStoryTest9</b>.
 * <p>
 * Usa apenas os métodos da Page Object {@link UserStory9}; não contém
 * localizadores CSS/XPath.
 */
public class UserStory9Test {

    /** Driver do browser. */
    private WebDriver driver;

    /** Page Object sob teste. */
    private UserStory9 page;

    /**
     * Inicializa o browser e abre a página do Battleship antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory9(driver);
        page.open();
    }

    /**
     * Fecha o browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Inicia um jogo contra o robot e verifica que o tabuleiro 10x10
     * (incluindo a primeira célula) está visível.
     */
    @Test
    public void testBoardVisibleAgainstRobot() {
        page.clickPlayVsRobot();
        page.configureGameAndContinue();
        page.waitForGameStart();

        Assertions.assertTrue(page.isBoardPresent(), "O tabuleiro não está visível");
        Assertions.assertTrue(page.isFirstCellPresent(), "A primeira célula do tabuleiro não existe");
    }
}
