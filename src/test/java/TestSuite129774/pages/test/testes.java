package TestSuite129774.tests;

import TestSuite129774.config.BaseTest;
import TestSuite129774.pages.*;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Feature("Jogar contra robot")
class PlayVsRobotTest extends BaseTest {

    @Test
    @Description("A página mostra as três modalidades de jogo")
    void homeShowsAllModes() {
        assertTrue(HomePage.openPage().hasAllGameModes());
    }

    @Test
    @Description("Contra o robot, são colocadas 17 células de navios")
    void robotGameHas17ShipCells() {
        GamePage game = HomePage.openPage()
                .chooseRobot()
                .startFirstGame()
                .waitUntilLoaded();
        assertEquals(17, game.shipCellCount());
    }
}