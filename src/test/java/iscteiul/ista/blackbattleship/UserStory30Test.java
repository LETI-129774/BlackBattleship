package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit 5 do cenário <b>UserStoryTest30</b>.
 * <p>
 * Usa apenas os métodos da Page Object {@link UserStory30}; não contém
 * localizadores CSS/XPath.
 */
public class UserStory30Test {

    /** Nome do jogador esperado no ecrã. */
    private static final String PLAYER_NAME = "Paper Man";

    /** Driver do browser. */
    private WebDriver driver;

    /** Page Object sob teste. */
    private UserStory30 page;

    /**
     * Inicializa o browser e abre a página do Battleship antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory30(driver);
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
     * Inicia um jogo contra o robot, verifica o nome do jogador e o botão
     * "Abort game", joga na célula (3,3) e confirma que o nome do jogador
     * continua visível depois da jogada.
     */
    @Test
    public void testPlayMoveAgainstRobot() {
        page.clickPlayVsRobot();
        page.configureGameAndContinue();
        page.waitForGameStart();

        Assertions.assertTrue(page.isPlayerNamePresent(PLAYER_NAME), "Nome do jogador não encontrado");
        Assertions.assertTrue(page.isAbortButtonPresent(), "Botão 'Abort game' não encontrado");

        page.clickCell(3, 3);
        page.waitMillis(3000);

        Assertions.assertTrue(page.isPlayerNamePresent(PLAYER_NAME),
                "Nome do jogador desapareceu após a jogada");
    }
}
