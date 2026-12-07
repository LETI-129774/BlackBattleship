import static org.junit.jupiter.api.Assertions.assertTrue;

import iscteiul.ista.blackbattleship.UserStory10;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class do cenário <b>UserStoryTest10</b> do ficheiro
 * <code>TestSuite_129773.side</code>.
 * <p>
 * Esta classe contém apenas o código JUnit (preparação do browser, asserções e
 * libertação de recursos). Todas as interações com a página web são delegadas
 * nos métodos da Page Object Class {@link UserStory10}.
 * </p>
 * <p>
 * Cenário: o utilizador abre a página do Battleship, inicia um jogo e verifica
 * que o tabuleiro apresenta células com navios.
 * </p>
 *
 * @see UserStory10
 */
public class UserStory10Test {

    /** Driver do Selenium partilhado pelos métodos do teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página. */
    private UserStory10 page;

    /**
     * Inicializa o browser (Chrome) e cria o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory10(driver);
    }

    /**
     * Fecha o browser depois de cada teste, libertando os recursos.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que, depois de iniciado um jogo, o tabuleiro apresenta células
     * com navios.
     * <ol>
     * <li>Abre a página, define o tamanho da janela e aceita os cookies;</li>
     * <li>Passa o rato sobre o elemento "front";</li>
     * <li>Clica no botão de jogar;</li>
     * <li>Escreve o nome do jogador e confirma;</li>
     * <li>Aguarda que as células com navios fiquem visíveis;</li>
     * <li>Afirma que existe pelo menos uma célula com navio.</li>
     * </ol>
     */
    @Test
    @DisplayName("UserStoryTest10 - O tabuleiro apresenta células com navios")
    public void userStoryTest10() {
        page.open();
        page.acceptCookies();
        page.hoverFrontButton();
        page.clickPlayButton();
        page.enterNickname("TesterPOM");
        page.confirmNickname();

        assertTrue(page.waitForShipCellsVisible(),
                "As células com navios deveriam ficar visíveis em 10 segundos.");
        assertTrue(page.isShipCellPresent(),
                "Deveria existir pelo menos uma célula com navio (.ship-cell).");
    }
}
