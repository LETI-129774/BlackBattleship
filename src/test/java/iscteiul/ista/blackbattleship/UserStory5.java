package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da página inicial do jogo Battleship do site PaperGames.
 *
 * <p>Esta classe encapsula os localizadores e as operações realizadas na
 * página web, separando os detalhes de Selenium do código dos testes.</p>
 *
 * @author
 * @version 1.0
 */
public class UserStory5 {

    /** Endereço base da aplicação testada. */
    private static final String URL_BATTLESHIP =
            "https://papergames.io/en/battleship";

    /** Tempo máximo de espera por elementos da página, em segundos. */
    private static final Duration TEMPO_ESPERA = Duration.ofSeconds(10);

    /** Navegador utilizado para interagir com a página. */
    private final WebDriver driver;

    /** Espera explícita utilizada nas verificações dos elementos. */
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado à instância do navegador indicada.
     *
     * @param driver instância ativa do WebDriver; não pode ser {@code null}
     */
    public UserStory5(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("O WebDriver não pode ser null.");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TEMPO_ESPERA);
    }

    /**
     * Abre a página do jogo Battleship.
     */
    public void abrirPaginaBattleship() {
        driver.get(URL_BATTLESHIP);
    }

    /**
     * Verifica se existe na página a opção "Play with a friend".
     *
     * @return {@code true} se for encontrado um link ou botão com o texto
     *         indicado; caso contrário, {@code false}
     */
    public boolean existeOpcaoJogarComAmigo() {
        By localizador = By.xpath(
                "//*[self::a or self::button]"
                + "[contains(normalize-space(.),'Play with a friend')]");
        return elementoPresente(localizador);
    }

    /**
     * Verifica se existe na página a opção "Play vs robot".
     *
     * @return {@code true} se for encontrado um link ou botão com o texto
     *         indicado; caso contrário, {@code false}
     */
    public boolean existeOpcaoJogarContraRobot() {
        By localizador = By.xpath(
                "//*[self::a or self::button]"
                + "[contains(normalize-space(.),'Play vs robot')]");
        return elementoPresente(localizador);
    }

    /**
     * Verifica se existe na página a opção "Play online with a random player".
     *
     * @return {@code true} se for encontrado um link ou botão com o texto
     *         indicado; caso contrário, {@code false}
     */
    public boolean existeOpcaoJogarContraAdversarioAleatorio() {
        By localizador = By.xpath(
                "//*[self::a or self::button]"
                + "[contains(normalize-space(.),"
                + "'Play online with a random player')]");
        return elementoPresente(localizador);
    }

    /**
     * Aguarda até que seja encontrado pelo menos um elemento correspondente
     * ao localizador fornecido.
     *
     * @param localizador seletor Selenium usado para localizar o elemento
     * @return {@code true} quando o elemento é encontrado
     */
    private boolean elementoPresente(By localizador) {
        try {
            wait.until(d -> {
                List<WebElement> elementos = d.findElements(localizador);
                return !elementos.isEmpty();
            });
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
