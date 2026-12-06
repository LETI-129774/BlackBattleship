package TestSuite129774.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/** Página inicial do Battleship em papergames.io. */
public class HomePage {

    @FindBy(xpath = "//*[self::a or self::button][contains(normalize-space(.),'Play with a friend')]")
    private SelenideElement playWithFriend;

    @FindBy(xpath = "//*[self::a or self::button][contains(normalize-space(.),'Play vs robot')]")
    private SelenideElement playVsRobot;

    @FindBy(xpath = "//*[self::a or self::button][contains(normalize-space(.),'Play online with a random player')]")
    private SelenideElement playOnline;

    public static HomePage openPage() {
        return open("/en/battleship", HomePage.class);
    }

    public boolean hasAllGameModes() {
        return playWithFriend.exists() && playVsRobot.exists() && playOnline.exists();
    }

    public GameSettingsPage chooseRobot() {
        playVsRobot.click();
        return page(GameSettingsPage.class);
    }
}