package test;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoBlazeFindElements {
    public static void main(String[] args) {
        
        WebDriver driver = new FirefoxDriver();

        try {
            driver.get("https://demoblaze.com/index.html");
            driver.manage().window().maximize();

            System.out.println("Website URL: " + driver.getCurrentUrl());
            System.out.println("Website Title: " + driver.getTitle());

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".card-title")));
            List<WebElement> productTitles = driver.findElements(By.cssSelector(".card-title"));

            System.out.println("Show List of Product Titles:");
            int productNumber = 1;
            for (WebElement title : productTitles) {
                System.out.println("Product " + String.format("%02d", productNumber) + " --> " + title.getText());
                productNumber++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}


