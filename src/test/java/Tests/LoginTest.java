package Tests;

import Base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test
    public void loginWithValidDetails() {

        loginPage.clickLoginButton();
        loginPage.enterEmailAddress("njongo18@gmail.com");
        loginPage.enterPassword("@12345678");
        loginPage.clickSubmitButton();
        loginPage.verifyLoginSuccess("Welcome back, Ap! \uD83D\uDC4B");
    }

    @Test(dependsOnMethods = "loginWithValidDetails")
    public void clickLearnButtonTest() {
        landingPage.clickLearnButton();
    }

    @Test(dependsOnMethods = "clickLearnButtonTest")
    public void clickLearningMaterialButtonTest() {
        landingPage.clickLearningMaterialButton();
    }
    @Test(dependsOnMethods = "clickLearningMaterialButtonTest")
    public void clickWebAutomationBasicFormTest() {
        landingPage.clickWebAutomationBasicForm();

    }
    @Test(dependsOnMethods = "clickWebAutomationBasicFormTest")
    public void enterNameTest() {
        landingPage.EnterName("Aphiwe");
    }
    @Test(dependsOnMethods = "enterNameTest")
    public void enterEmailTest() {
        landingPage.EnterEmail("njongo18@gmail.com");
    }
}
