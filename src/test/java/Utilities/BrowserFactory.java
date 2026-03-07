package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserFactory {

     static WebDriver driver;

     public static WebDriver startBrowser(String browserName, String url){
         if(browserName.equalsIgnoreCase("edge")){
             // I making the relationship between the browser name and the driver to be
             // used, using an if statement.
                driver= new EdgeDriver();
         }
         else if(browserName.equalsIgnoreCase("chrome")){
               driver= new ChromeDriver();
         }
         else if(browserName.equalsIgnoreCase("firefox")){
               driver= new FirefoxDriver();
         }
         else{
             driver = new EdgeDriver();
         }
         driver.manage().window().maximize();
         driver.get(url);
         return driver;
     }
//     @Test
//    public void testBrowser(){
//         startBrowser("Athi", "https://ndosisimplifiedautomation.vercel.app/");
//     }
}
