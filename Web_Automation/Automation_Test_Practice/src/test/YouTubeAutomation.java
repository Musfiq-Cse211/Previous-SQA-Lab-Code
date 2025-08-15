package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
public class YouTubeAutomation {
    public static void main(String[] args) throws InterruptedException {
        // Set the path to your ChromeDriver
//        System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe");

        // Initialize the ChromeDriver
        WebDriver driver = new FirefoxDriver();

        try {
            // Go to YouTube
            driver.get("https://www.youtube.com");

            // Find the search box and enter the search term
            WebElement searchBox = driver.findElement(By.name("search_query"));
            searchBox.sendKeys("Sustainable Technologies for Industry GUB");
            searchBox.submit();

            // Wait for the results to load
            Thread.sleep(3000); // Adjust if necessary

            // Click the first video
            WebElement firstVideo = driver.findElement(By.xpath("(//a[@id='video-title'])[3]"));
            firstVideo.click();

            // Wait for the video to play for 5 seconds
            Thread.sleep(8000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.close();
        }
    }
}