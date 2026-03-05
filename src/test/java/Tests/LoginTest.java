package Tests;

import Base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test
    public void loginWithValidDetails() throws InterruptedException {

        loginPage.clickLoginButton();
        Thread.sleep(2000);
        loginPage.enterEmailAddress("njongotest@gmail.com");
        loginPage.enterPassword("@12345678910");
        Thread.sleep(2000);
        loginPage.clickSubmitButton();
        Thread.sleep(3000);
        loginPage.verifyLoginSuccess("Welcome back, but got: Welcome back,AphiweMg! \uD83D\uDC4B");
        Thread.sleep(3000);
    }
}
