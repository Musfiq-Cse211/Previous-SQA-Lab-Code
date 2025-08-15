package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DemoBlazeFindElement {

    public static WebDriver initializeDriver() {
        return new FirefoxDriver();
    }
    
    public static void openWebsite(WebDriver driver, String url) {
        driver.get(url);
        driver.manage().window().maximize();
        System.out.println("Website URL: " + driver.getCurrentUrl());
    }

    public static void printWebsiteTitle(WebDriver driver) {
        String title = driver.getTitle();
        System.out.println("Website Title: " + title);
    }

    public static void showFirstProductTitle(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        try {
            WebElement firstProduct = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".card-title")));
            System.out.println("First Product Title of DemoBlaze Website: " + firstProduct.getText());
        } catch (Exception e) {
            System.out.println("Unable to locate the first product title.");
        }
    }

    public static void main(String[] args) {
        WebDriver driver = initializeDriver();

        try {
            String url = "https://demoblaze.com/index.html";
            openWebsite(driver, url);
            printWebsiteTitle(driver);
            showFirstProductTitle(driver);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

