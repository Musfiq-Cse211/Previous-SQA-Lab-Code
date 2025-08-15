package test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GmailTitleVerification {

    public static void main(String[] args) throws IOException {
    	
       
    	WebDriver driver = new FirefoxDriver();
       
        driver.get("https://www.google.com/");
       
        String pageTitle = driver.getTitle();
       
        String expectedTitle = "Google";
       
        boolean titleMatch = pageTitle.equals(expectedTitle);
       
        System.out.println("Actual Title: " + pageTitle);
        System.out.println("Expected Title: " + expectedTitle);
        System.out.println("Title Match: " + titleMatch);
       
        BufferedWriter writer = new BufferedWriter (new FileWriter("test_result.csv"));
        writer.write("Actual Title, Expected Title, Title Match\n");
        writer.close();
        System.out.println("Test results saved");
    }  
   
   
}