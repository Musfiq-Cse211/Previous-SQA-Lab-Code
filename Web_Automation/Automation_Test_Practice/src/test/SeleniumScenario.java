package test;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SeleniumScenario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Initialize WebDriver
    	WebDriver driver = new FirefoxDriver();

        try {
            // Step 1: Open the application under test (AUT)
            driver.get("https://demo.guru99.com/test/ajax.html");

            // Step 2: Use findElement to locate a specific radio button and click it
            WebElement specificRadioButton = driver.findElement(By.id("no"));
            specificRadioButton.click();
            System.out.println("Clicked on the radio button with ID 'no'.");

            // Step 3: Use findElements to locate all radio buttons by their name attribute
            List<WebElement> radioButtons = driver.findElements(By.name("name"));

            // Step 4: Print the total number of radio buttons found
            System.out.println("Number of radio buttons: " + radioButtons.size());

            // Step 5: Iterate through the list of radio buttons and print their text (value attribute)
            for (WebElement radioButton : radioButtons) {
                System.out.println("Radio button value: " + radioButton.getAttribute("value"));

                // Optional: Click each radio button (for demonstration)
                radioButton.click();
                System.out.println("Clicked radio button with value: " + radioButton.getAttribute("value"));
            }

            // Step 6: Locate another specific element (e.g., a button) and click it
            WebElement checkButton = driver.findElement(By.id("buttoncheck"));
            checkButton.click();
            System.out.println("Clicked on the 'Check' button.");

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            // Step 7: Close the browser
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
   
}