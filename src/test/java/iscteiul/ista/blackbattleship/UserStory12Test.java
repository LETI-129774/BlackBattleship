import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import iscteiul.ista.blackbattleship.UserStory12;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class do cenário <b>UserStoryTest12</b> do ficheiro
 * <code>TestSuite_129773.side</code>.
 * <p>
 * Contém apenas o código JUnit; as interações com a página são delegadas na
 * Page Object Class {@link UserStory12}.
 * </p>
 * <p>
 * Cenário: ao iniciar um jogo, o tabuleiro do adversário está visível mas não
 * revela os seus navios.
 * </p>
 *
 * @see UserStory12
 */
public class UserStory12Test {

    /** Driver do Selenium partilhado pelos métodos do teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página. */
    private UserStory12 page;

    /**
     * Inicializa o browser (Chrome) e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory12(driver);
    }

    /**
     * Fecha o browser depois de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que o tabuleiro do adversário existe e não mostra navios depois de
     * iniciado o jogo.
     */
    @Test
    @DisplayName("UserStoryTest12 - O tabuleiro do adversário não mostra navios")
    public void userStoryTest12() {
        page.open();
        page.acceptCookies();
        page.hoverPlayTouchTarget();
        page.clickPlayButton();
        page.enterNickname("TesterPOM");
        page.confirmNickname();

        assertTrue(page.waitForPlayerShipCellsVisible(),
                "Os navios do jogador deveriam ficar visíveis em 10 segundos.");
        assertTrue(page.isOpponentBoardPresent(),
                "O tabuleiro do adversário deveria estar presente.");
        assertFalse(page.isOpponentShipCellPresent(),
                "O tabuleiro do adversário não deveria mostrar navios.");
    }
}
