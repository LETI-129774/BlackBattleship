package TestSuite129774.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Selenide.page;

/** Diálogo de definições do jogo (escolha do tipo de jogo). */
public class GameSettingsPage {

    @FindBy(css = "mat-select")
    private SelenideElement gameSelect;

    @FindBy(css = "mat-option")
    private ElementsCollection gameOptions;

    @FindBy(xpath = "//button[.//span[contains(.,'Continue')]]")
    private SelenideElement continueButton;

    public GamePage startFirstGame() {
        gameSelect.click();
        gameOptions.first().click();
        continueButton.click();
        return page(GamePage.class);
    }
}