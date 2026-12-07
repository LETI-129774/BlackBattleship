import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import iscteiul.ista.blackbattleship.UserStory13;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class do cenário <b>UserStoryTest13</b> do ficheiro
 * <code>TestSuite_129773.side</code>.
 * <p>
 * Contém apenas o código JUnit; as interações com a página são delegadas na
 * Page Object Class {@link UserStory13}.
 * </p>
 * <p>
 * Cenário: ao iniciar um jogo, aparecem os tabuleiros do jogador e do
 * adversário, só o jogador vê os seus navios e o jogador atual surge
 * desativado.
 * </p>
 *
 * @see UserStory13
 */
public class UserStory13Test {

    /** Driver do Selenium partilhado pelos métodos do teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página. */
    private UserStory13 page;

    /**
     * Inicializa o browser (Chrome) e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory13(driver);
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
     * Verifica o estado inicial do jogo: dois tabuleiros, navios apenas do
     * jogador e jogador atual desativado.
     */
    @Test
    @DisplayName("UserStoryTest13 - Estado inicial dos tabuleiros")
    public void userStoryTest13() {
        page.open();
        boolean cookies = page.acceptCookies();
        page.hoverPlayTouchTarget();
        page.clickPlayButton();
        boolean nickname = page.enterNickname("TesterPOM");
        boolean confirmed = page.confirmNickname();

        boolean shipsVisible = page.waitForPlayerShipCellsVisible();
        if (!shipsVisible) {
            // Diagnóstico: mostra que passos encontraram elementos e o que está visível na página.
            System.out.println("cookies aceites=" + cookies + ", nome escrito=" + nickname
                    + ", nome confirmado=" + confirmed);
            System.out.println(page.dumpDebugInfo("iscteiul.ista.blackbattleship.UserStory13"));
        }
        assertTrue(shipsVisible,
                "Os navios do jogador deveriam ficar visíveis em 10 segundos "
                        + "(cookies=" + cookies + ", nome=" + nickname + ", confirmado=" + confirmed + ").");
        assertTrue(page.isPlayerBoardPresent(),
                "O tabuleiro do jogador deveria estar presente.");
        assertTrue(page.isOpponentBoardPresent(),
                "O tabuleiro do adversário deveria estar presente.");
        assertTrue(page.isPlayerShipCellPresent(),
                "O jogador deveria ver os seus navios.");
        assertFalse(page.isOpponentShipCellPresent(),
                "O adversário não deveria mostrar navios.");
        assertTrue(page.isPlayerDisabled(),
                "O jogador atual deveria estar desativado.");
    }
}
