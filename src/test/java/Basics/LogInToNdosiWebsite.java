package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class LogInToNdosiWebsite {

    WebDriver driver;
    WebDriverWait wait;

    @Test
    public void  LoginWithValidDetails() throws InterruptedException {

        driver = new EdgeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/#practice");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for and click the login button
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")));
        loginButton.click();

        // Wait for email field and enter email
        WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("login-email")));
        emailField.sendKeys("njongotest@gmail.com");

        // Wait for and enter password
        WebElement passwordField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("login-password")));
        passwordField.sendKeys("@12345678910");

        // Wait for and click submit button
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-submit")));
        submitButton.click();

        // Wait for login to complete (adjust selector based on your needs)
        wait.until(ExpectedConditions.urlContains("practice"));

    }

    @AfterTest
    public void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }

}
