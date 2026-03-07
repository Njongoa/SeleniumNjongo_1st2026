package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage {
    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")
    WebElement LearnButtonXpath;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]")
    WebElement LearningMaterialButtonXpath;


    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLearnButton() {
        LearnButtonXpath.click();
    }

    public void clickLearningMaterialButton(){
        LearningMaterialButtonXpath.click();
    }
}
