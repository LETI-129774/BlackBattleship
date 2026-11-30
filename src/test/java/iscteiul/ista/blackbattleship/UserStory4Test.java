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
 * Page Test Class para validar a US04 (Jogar como convidado contra um robot).
 */
class UserStory4Test {

    private WebDriver driver;
    private UserStory4 guestPlayPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        guestPlayPage = new UserStory4(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US04 - Iniciar partida como convidado contra o robot no Battleship")
    void testJogarComoConvidadoContraRobot() {
        // 1. Aceder à página do Battleship
        guestPlayPage.openBattleshipPage();
        guestPlayPage.acceptCookiesIfPresent();

        // 2. Clicar na opção de jogo contra o robot
        guestPlayPage.clickPlayWithRobot();

        // 3. Preencher nickname caso seja solicitado à entrada
        guestPlayPage.enterGuestNicknameIfRequired("PlayerGuest123");

        // 4. Validar que a partida foi iniciada com acesso ao tabuleiro/sala
        assertTrue(guestPlayPage.isGameStarted(),
                "A partida como convidado deve iniciar com acesso ao tabuleiro de jogo.");
    }
}
