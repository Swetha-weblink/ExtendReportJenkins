package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeTest {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            EdgeOptions options = new EdgeOptions();

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");

            driver = new EdgeDriver(options);

            driver.get("https://www.google.com");

            System.out.println("Browser launched successfully");

            System.out.println("Title: " + driver.getTitle());

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            if (driver != null) {
                driver.quit();
            }
        }
    }
}
