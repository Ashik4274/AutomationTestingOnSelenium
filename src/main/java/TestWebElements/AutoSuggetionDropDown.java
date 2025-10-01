package TestWebElements;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AutoSuggetionDropDown {

    WebDriver driver;

    @BeforeTest

    public void setup() {
        //WebDriver Initialization
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().window().maximize();
    }

    @Test

    public void AutoSuggetionDropDown(){

        WebElement autoSuggest = driver.findElement(By.id("autosuggest"));
        autoSuggest.sendKeys("Ban");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#autosuggest")));

        List<WebElement> options = driver.findElements(By.cssSelector("#autosuggest"));

        for(WebElement option : options){
            if (option.getText().equalsIgnoreCase("Bangladesh")){
                option.click();
                break;
            }

        }

    }

}
