import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import iscteiul.ista.blackbattleship.UserStory22;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class do cenário <b>UserStoryTest22</b> do ficheiro
 * <code>TestSuite_129773.side</code>.
 * <p>
 * Contém apenas o código JUnit; as interações com a página são delegadas na
 * Page Object Class {@link UserStory22}.
 * </p>
 * <p>
 * Cenário: ao iniciar um jogo, a arma "míssil" está disponível e o respetivo
 * contador indica 2 unidades.
 * </p>
 *
 * @see UserStory22
 */
public class UserStory22Test {

    /** Driver do Selenium partilhado pelos métodos do teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página. */
    private UserStory22 page;

    /**
     * Inicializa o browser (Chrome) e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory22(driver);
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
     * Verifica que a arma "míssil" está disponível e que o contador mostra 2
     * unidades.
     */
    @Test
    @DisplayName("UserStoryTest22 - Arma míssil disponível com 2 unidades")
    public void userStoryTest22() {
        page.open();
        page.acceptCookies();
        page.hoverPlayButton();
        page.clickPlayButton();
        page.enterNickname("TesterPOM");
        page.confirmNickname();
        page.scrollToTop();
        page.hoverThirdWeapon();
        page.scrollToTop();

        assertTrue(page.waitForMissileVisible(),
                "A arma míssil deveria ficar visível em 10 segundos.");
        assertTrue(page.isMissilePresent(),
                "A arma míssil deveria estar presente.");
        assertEquals("2", page.getMissileBadgeText(),
                "O contador do míssil deveria indicar 2 unidades.");
    }
}
