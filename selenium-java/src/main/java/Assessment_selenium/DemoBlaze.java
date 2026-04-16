package Assessment_selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import java.util.*;
public class DemoBlaze {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
        driver.findElement(By.id("login2")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("loginusername")).sendKeys("Malavicka");
        driver.findElement(By.id("loginpassword")).sendKeys("12345678");
        driver.findElement(By.xpath("//button[text()='Log in']")).click();
        Thread.sleep(3000);
        String text = driver.findElement(By.id("nameofuser")).getText();
        if (text.contains("Welcome")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
        driver.findElement(By.linkText("Laptops")).click();
        Thread.sleep(3000);
        List<WebElement> products = driver.findElements(By.xpath("//h4[@class='card-title']"));
        Set<String> productSet = new HashSet<>();
        for (WebElement p : products) {
            productSet.add(p.getText());
        }
        List<String> sortedList = new ArrayList<>(productSet);
        Collections.sort(sortedList);
        for (String productTitle : sortedList) {
            System.out.println("Found Laptop: " + productTitle);
        }
        WebElement macbook = driver.findElement(By.linkText("MacBook Pro"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", macbook);
        Thread.sleep(2000);
        Actions action = new Actions(driver);
        action.moveToElement(macbook).perform();
        if (macbook.getText().equals("MacBook Pro")) {
            System.out.println("MacBook Pro Found and Verified");
        }

        Thread.sleep(3000);
        driver.quit();
    }
}