import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Teste JUnit da User Story 5.
 *
 * <p>Valida que a página do Battleship apresenta as três modalidades de jogo:
 * jogar com um amigo, jogar contra um robot e jogar online contra um adversário
 * aleatório. As operações e os localizadores da página estão encapsulados na
 * classe {@link UserStory5}.</p>
 *
 * @author
 * @version 1.0
 */
public class UserStory5Test {

    /** Instância do navegador usada durante o teste. */
    private WebDriver driver;

    /** Page Object da página Battleship. */
    private UserStory5 paginaBattleship;

    /**
     * Inicializa o Chrome, define o tamanho da janela e cria o Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        paginaBattleship = new UserStory5(driver);
    }

    /**
     * Fecha o navegador depois da execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa o cenário UserStoryTest5 do ficheiro Selenium IDE:
     * abre a página Battleship e confirma a presença das três opções de jogo.
     */
    @Test
    @DisplayName("UserStory5 - apresentar as três opções de jogo")
    public void deveApresentarAsTresOpcoesDeJogo() {
        // Abrir a página do Battleship.
        paginaBattleship.abrirPaginaBattleship();

        // Verificar a opção para jogar com um amigo.
        assertTrue(
                paginaBattleship.existeOpcaoJogarComAmigo(),
                "A opção 'Play with a friend' deveria estar presente.");

        // Verificar a opção para jogar contra um robot.
        assertTrue(
                paginaBattleship.existeOpcaoJogarContraRobot(),
                "A opção 'Play vs robot' deveria estar presente.");

        // Verificar a opção para jogar contra um adversário aleatório.
        assertTrue(
                paginaBattleship.existeOpcaoJogarContraAdversarioAleatorio(),
                "A opção 'Play online with a random player' deveria estar presente.");
    }
}
