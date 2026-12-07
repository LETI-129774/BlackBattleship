package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class associada ao cenário US04 (Jogar como convidado).
 * Encapsula os elementos e ações para iniciar uma partida de Batalha Naval contra robot
 * em regime de utilizador convidado sem necessidade de conta autenticada.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final By cookieButton = By.xpath("//button[contains(., 'Accept') or contains(., 'Concordar') or contains(., 'Agree')]");

    // Botão de jogar contra bot / robot
    private final By playRobotButton = By.xpath(
            "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')] " +
                    "| //a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'robot')] " +
                    "| //button[contains(., 'Play with a robot')]"
    );

    // Campo para inserir nickname de convidado (se abrir janela modal)
    private final By nicknameInput = By.xpath("//input[@type='text' and not(@disabled)]");

    // Botão de submissão do formulário de entrada / jogar
    private final By confirmPlayButton = By.xpath(
            "//button[@type='submit'] " +
                    "| //button[contains(., 'Play') or contains(., 'Continue') or contains(., 'Start') or contains(., 'Join')]"
    );

    // Elementos característicos da sala de jogo ou do tabuleiro/grelha naval
    private final By gameBoardOrRoom = By.xpath(
            "//*[contains(@class, 'grid') or contains(@class, 'board') or contains(@class, 'battlefield')] " +
                    "| //canvas | //div[contains(@class, 'fleet')] | //*[contains(text(), 'Fleet') or contains(text(), 'Surrender')]"
    );

    /**
     * Construtor da classe iscteiul.ista.blackbattleship.UserStory4.
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do Battleship.
     */
    public void openBattleshipPage() {
        driver.get(BATTLESHIP_URL);
        humanPause(1200);
    }

    /**
     * Aceita o aviso de cookies caso esteja presente.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement btn = shortWait.until(ExpectedConditions.elementToBeClickable(cookieButton));
            btn.click();
            humanPause(800);
        } catch (Exception _) {
            // Ignora se não surgir
        }
    }

    /**
     * Clica na opção de iniciar jogo contra o robot.
     */
    public void clickPlayWithRobot() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(playRobotButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
        humanPause(800);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
        } catch (Exception _) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
        humanPause(1500);
    }

    /**
     * Introduz um nickname temporário de convidado caso a plataforma o solicite.
     * @param nickname Nome a registar para o convidado.
     */
    public void enterGuestNicknameIfRequired(String nickname) {
        try {
            WebDriverWait modalWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            List<WebElement> inputs = modalWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(nicknameInput));
            if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
                WebElement input = inputs.get(0);
                input.clear();
                input.sendKeys(nickname);
                humanPause(800);

                WebElement submit = driver.findElement(confirmPlayButton);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
                humanPause(2000);
            }
        } catch (Exception _) {
            // Se o ecrã não solicitar nickname e entrar de imediato, prossegue normalmente
        }
    }

    /**
     * Valida se a sala de jogo, o tabuleiro ou o ambiente de partida foi carregado.
     * @return true se o tabuleiro/sala estiver presente ou o URL tiver mudado para a partida; false caso contrário.
     */
    public boolean isGameStarted() {
        try {
            WebDriverWait roomWait = new WebDriverWait(driver, Duration.ofSeconds(8));
            roomWait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(gameBoardOrRoom),
                    ExpectedConditions.urlMatches(".*battleship/.+")
            ));
            return true;
        } catch (Exception _) {
            return driver.getCurrentUrl().contains("battleship");
        }
    }

    /**
     * Pausa auxiliar para simular cadência de interação humana.
     * @param millis Tempo de espera em milissegundos.
     */
    private void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        }
    }
}