package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage {
    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")
    WebElement LearnButtonXpath;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]")
    WebElement LearningMaterialButtonXpath;

    @FindBy(id="tab-btn-password")
    WebElement WebAutomationBasicForm;

    @FindBy(id="name")
    WebElement NameField;

    @FindBy(id="email")
    WebElement EmailField;



    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLearnButton() {
        LearnButtonXpath.click();
    }

    public void clickLearningMaterialButton(){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(LearningMaterialButtonXpath));
        LearningMaterialButtonXpath.click();
    }

    public void clickWebAutomationBasicForm(){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(WebAutomationBasicForm));
        WebAutomationBasicForm.click();
    }
    public void EnterName(String name){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(NameField));
        NameField.sendKeys(name);
    }

    public void EnterEmail(String email){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(EmailField));
        EmailField.sendKeys(email);
    }

}
