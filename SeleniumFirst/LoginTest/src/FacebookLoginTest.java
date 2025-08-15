// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.firefox.FirefoxDriver;
// import java.util.concurrent.TimeUnit;

// public class TestAutomation {

//     @SuppressWarnings("deprecation")
//     public static void main(String[] args) {

//         // Set the path to the geckodriver executable
//         System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe");

//         // Initialize the FirefoxDriver instance
//         WebDriver driver = new FirefoxDriver();

//         // Set an implicit wait for the WebDriver
//         driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

//         // Go to Gmail login page
//         driver.get("https://www.gmail.com");

//         // Test for email field
//         try {
//             driver.findElement(By.id("identifierId")).sendKeys("mdmracoz@gmail.com");
//             System.out.println("Email field found.");
//             // Send email for testing
//         } catch (Exception e) {
//             System.out.println("Email field not found. Error: " + e.getMessage());
//         }

//         // Proceed to the next step after entering the email
//         try {
//             driver.findElement(By.xpath("//*[@id='identifierNext']/div/button")).click();
//             System.out.println("Next button clicked.");
//         } catch (Exception e) {
//             System.out.println("Next button not found. Error: " + e.getMessage());
//         }

//         // Wait for the password field to appear (Gmail redirects to password entry after email)
//         try {
//             // Adding a short sleep to wait for the password field to load after redirection
//             Thread.sleep(3000);  // Adjust sleep time if necessary
//             driver.findElement(By.name("password"));
//             System.out.println("Password field found.");
//         } catch (Exception e) {
//             System.out.println("Password field not found. Error: " + e.getMessage());
//         }

//         // Test for login button (the one used after entering the password)
//         try {
//             driver.findElement(By.xpath("//*[@id='passwordNext']/div/button"));
//             System.out.println("Login button found.");
//         } catch (Exception e) {
//             System.out.println("Login button not found. Error: " + e.getMessage());
//         }

//         String title = driver.getTitle();
//         String url = driver.getCurrentUrl();
//         System.out.println("Title is: " + title);
//         System.out.println("Url is: " + url);
//         driver.quit();
//     }
// }



// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;
// import java.time.Duration;

// public class TestAutomation {
//     public static void main(String[] args) {
//         // Set the path for ChromeDriver
//         System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe"); 

//         // Initialize WebDriver (Chrome)
//         WebDriver driver = new ChromeDriver();
        
//         try {
//             // Navigate to Gmail login page
//             driver.get("https://www.gmail.com/");
            
//             // Maximize the browser window
//             driver.manage().window().maximize();
            
//             // Initialize WebDriverWait
//             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            
//             // Check if email input field is present
//             wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
//             System.out.println("Email field is present and visible.");
            
//             // Enter a dummy email
//             driver.findElement(By.id("identifierId")).sendKeys("testemail@gmail.com");
            
//             // Click 'Next' button after entering email
//             driver.findElement(By.xpath("//span[text()='Next']")).click();
            
//             // Wait for the password input field to appear
//             wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
//             System.out.println("Password field is present and visible.");
            
//             // Check if the 'Next' button (for password) is present
//             wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Next']")));
//             System.out.println("Login button is present and clickable.");
            
//         } catch (Exception e) {
//             System.out.println("Test failed: " + e.getMessage());
//         } finally {
//             // Close the browser
//             driver.quit();
//         }
//     }
// }



// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.firefox.FirefoxDriver;

// public class TestAutomation {
//     public static void main(String[] args) throws InterruptedException {
//         System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe");
//         WebDriver driver = new FirefoxDriver();
//         driver.manage().window().maximize();
//         driver.get("https://www.selenium.dev/");
//         Thread.sleep(3000);
//         String title = driver.getTitle();
//         String url = driver.getCurrentUrl();
//         System.out.println("Web title is: " + title);
//         System.out.println("Web url is: " + url);
//         driver.quit();
//     }
// }


//  
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FacebookLoginTest {
    public static void main(String[] args) {
        // Set up the WebDriver
        WebDriver driver = new FirefoxDriver();

        try {
            // Navigate to Facebook login page
            driver.get("https://www.facebook.com/");

            // Maximize the browser window
            driver.manage().window().maximize(); 

            // Locate the email field and enter the email
            WebElement emailField = driver.findElement(By.id("email"));
            emailField.sendKeys("your-email@example.com");

            // Locate the password field and enter the password
            WebElement passwordField = driver.findElement(By.id("pass"));
            passwordField.sendKeys("your-password");

            // Locate and click the login button
            WebElement loginButton = driver.findElement(By.name("login"));
            loginButton.click();

            // Get title
            String title = driver.getTitle();
            System.out.println("The Title is: "+ title);

            //Get Confirmation
            String conMessage = driver.findElement(By.cssSelector("#error_box > div.fsl.fwb.fcb")).getText();
            System.out.println("The Confirmation Message: " + conMessage);

            // print url
            String currentURL = driver.getCurrentUrl();
            System.err.println(currentURL);

            // view page source
            String pageSource = driver.getPageSource();
            System.err.println(pageSource);


            // // Wait and check the URL to verify if login was successful (optional)
            // Thread.sleep(2000); // Not recommended, use WebDriverWait instead for better performance

            // // Navigate back to the login page if needed
            // driver.navigate().back();

            // // Refresh the page
            // driver.navigate().refresh();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
        System.out.println("Test is successfully done!");
    }
}
