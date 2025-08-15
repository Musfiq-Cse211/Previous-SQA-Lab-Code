package test;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;;

public class DemoBlazeEmptyFindElements {

public static void main(String[] args) {

 	WebDriver driver = new FirefoxDriver();

    try {
        driver.get("https://demoblaze.com/index.html");
        driver.manage().window().maximize();
        
        List<WebElement> nonExistentElements = driver.findElements(By.cssSelector(".non-existent-class"));
        System.out.println("Number of Non-Existent Elements Found of DemoBlaze Website: " + nonExistentElements.size());
        if (nonExistentElements.isEmpty()) {
            System.out.println("No elements matching the criteria were found.");
        }

    } catch (Exception e) {
    	System.err.println("An error occurred: " + e.getMessage());
    } finally {
        driver.quit();
    }
}
}


