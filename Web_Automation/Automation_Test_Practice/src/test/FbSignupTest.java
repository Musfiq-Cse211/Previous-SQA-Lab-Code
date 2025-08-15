package test;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;

public class FbSignupTest {
    public static void main(String[] args) {

        String fName = "John";
        String lName = "Doe";
        String email = "sqaengineer@gmail.com";
        String pass = "#sqa@123";

//        System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.facebook.com/r.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        driver.findElement(By.name("firstname")).sendKeys(fName);
        driver.findElement(By.name("lastname")).sendKeys(lName);
        
        new Select(driver.findElement(By.id("day"))).selectByIndex(10);
        new Select(driver.findElement(By.id("month"))).selectByVisibleText("Aug");
        new Select(driver.findElement(By.id("year"))).selectByValue("1990");

        driver.findElement(By.xpath("//input[@value='2']")).click(); // Adjust the xpath for gender
        driver.findElement(By.name("reg_email__")).sendKeys(email);
        driver.findElement(By.name("reg_passwd__")).sendKeys(pass);
        driver.findElement(By.name("websubmit")).click();
        
        // Explicit wait for an element on the next page (adjust the locator based on the element present on the next page)
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//some-element-xpath")));

        // Perform actions on the next page if needed
        // System.out.println("Navigated to the next page successfully!");

        String title = driver.getTitle();
        System.out.println("The TITLE of the Page is: " + title);

        String currentURL = driver.getCurrentUrl();
        System.err.println(currentURL);

        driver.close();
        driver.quit();

        System.out.println("FINALLY TEST SUCCESSFULLY COMPLETED!!");
    }
}
