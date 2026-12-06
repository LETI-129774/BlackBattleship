package TestSuite129774.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Condition.visible;

/** Ecrã de colocação de navios / jogo. */
public class GamePage {

    @FindBy(css = ".ship-cell")
    private ElementsCollection shipCells;

    @FindBy(xpath = "//*[normalize-space(text())='Paper Man']")
    private SelenideElement playerName;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Abort game')]")
    private SelenideElement abortButton;

    public GamePage waitUntilLoaded() {
        shipCells.first().shouldBe(visible);
        return this;
    }

    public int shipCellCount() { return shipCells.size(); }
    public boolean isPlayerNameShown() { return playerName.exists(); }
    public boolean isAbortAvailable() { return abortButton.exists(); }
}