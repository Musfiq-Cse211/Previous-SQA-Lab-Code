package test;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class ModularProgramming {

    static String browser;
    static WebDriver driver;
    static String fName = "John";
    static String lName = "Doe";
    static String email = "sqaengineer@gmail.com";
    static String pass = "#sqa@123";


    public static void setBrowser() {
        browser = "Firefox";
    }

    public static void browserConfig() {

//        System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe");
        driver = new FirefoxDriver();
        driver.get("https://www.facebook.com/r.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    public static void testExecution() throws InterruptedException {
        driver.findElement(By.name("firstname")).sendKeys(fName);
        driver.findElement(By.name("lastname")).sendKeys(lName);
        
        new Select(driver.findElement(By.id("day"))).selectByIndex(10);
        new Select(driver.findElement(By.id("month"))).selectByVisibleText("Aug");
        new Select(driver.findElement(By.id("year"))).selectByValue("1990");

        driver.findElement(By.xpath("//input[@value='2']")).click(); // Adjust the xpath for gender
        driver.findElement(By.name("reg_email__")).sendKeys(email);
        driver.findElement(By.name("reg_passwd__")).sendKeys(pass);
        driver.findElement(By.name("websubmit")).click();

        String title = driver.getTitle();
        System.out.println("The TITLE of the Page is: " + title);

        String currentURL = driver.getCurrentUrl();
        System.err.println(currentURL);

        driver.close();
        driver.quit();

        System.out.println("FINALLY TEST SUCCESSFULLY COMPLETED!!");
    }

    public static void main(String[] args) throws InterruptedException {

        setBrowser();
        browserConfig();
        testExecution();
    }
    
}