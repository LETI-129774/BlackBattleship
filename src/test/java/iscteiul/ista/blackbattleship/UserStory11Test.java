package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit 5 do cenário <b>UserStoryTest11</b>.
 * <p>
 * Usa apenas os métodos da Page Object {@link UserStory11}; não contém
 * localizadores CSS/XPath.
 */
public class UserStory11Test {

    /** Número total de células ocupadas por navios (5+4+3+3+2). */
    private static final int EXPECTED_SHIP_CELLS = 17;

    /** Driver do browser. */
    private WebDriver driver;

    /** Page Object sob teste. */
    private UserStory11 page;

    /**
     * Inicializa o browser e abre a página do Battleship antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory11(driver);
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
     * Inicia um jogo contra o robot e verifica que o tabuleiro tem
     * exatamente 17 células ocupadas por navios.
     */
    @Test
    public void testShipCellsCount() {
        page.clickPlayVsRobot();
        page.configureGameAndContinue();
        page.waitForCell(4, 1);

        Assertions.assertEquals(EXPECTED_SHIP_CELLS, page.countShipCells(),
                "Número de células de navios incorreto");
    }
}
