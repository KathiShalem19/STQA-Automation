import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class RegistrationFormTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
    }

    @Test
    public void verifyPageTitle() {
        String path = Paths.get("form.html").toAbsolutePath().toUri().toString();

        driver.get(path);

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "New Registration");

        System.out.println("Page title test passed!");
    }
    @Test
public void verifyEmptyFormValidation() {
    String path = Paths.get("form.html").toAbsolutePath().toUri().toString();

    driver.get(path);

    JavascriptExecutor js = (JavascriptExecutor) driver;

    boolean isValid = (boolean) js.executeScript(
        "return document.querySelector('form').checkValidity();"
    );

    Assert.assertFalse(isValid, "Empty form should not be valid.");

    System.out.println("Empty form validation test passed!");
}
@Test
public void verifyPasswordMismatch() {

    String path = Paths.get("form.html").toAbsolutePath().toUri().toString();
    driver.get(path);

    driver.findElement(By.id("userid")).sendKeys("user123");
    driver.findElement(By.id("password")).sendKeys("pass123");
    driver.findElement(By.id("confirm")).sendKeys("wrong123");
    driver.findElement(By.id("name")).sendKeys("Test User");
    driver.findElement(By.id("email")).sendKeys("test@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("2347");

    driver.findElement(By.cssSelector("button[type='submit']")).click();

    String alertText = driver.switchTo().alert().getText();

    Assert.assertEquals(
        alertText,
        "Password and Confirm Password do not match"
    );

    driver.switchTo().alert().accept();

    System.out.println("Password mismatch test passed!");
}
@Test
public void verifyInvalidCaptcha() {

    String path = Paths.get("form.html").toAbsolutePath().toUri().toString();
    driver.get(path);

    driver.findElement(By.id("userid")).sendKeys("user123");
    driver.findElement(By.id("password")).sendKeys("pass123");
    driver.findElement(By.id("confirm")).sendKeys("pass123");
    driver.findElement(By.id("name")).sendKeys("Test User");
    driver.findElement(By.id("email")).sendKeys("test@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("1234");

    driver.findElement(By.cssSelector("button[type='submit']")).click();

    String alertText = driver.switchTo().alert().getText();

    Assert.assertEquals(alertText, "Invalid verification number");

    driver.switchTo().alert().accept();

    System.out.println("Invalid CAPTCHA test passed!");
}
@Test
public void verifySuccessfulRegistration() {

    String path = Paths.get("form.html").toAbsolutePath().toUri().toString();
    driver.get(path);

    driver.findElement(By.id("userid")).sendKeys("user123");
    driver.findElement(By.id("password")).sendKeys("pass123");
    driver.findElement(By.id("confirm")).sendKeys("pass123");
    driver.findElement(By.id("name")).sendKeys("Test User");
    driver.findElement(By.id("email")).sendKeys("test@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("2347");

    driver.findElement(By.cssSelector("button[type='submit']")).click();

    String alertText = driver.switchTo().alert().getText();

    Assert.assertEquals(alertText, "Registration Successful!");

    driver.switchTo().alert().accept();

    System.out.println("Successful registration test passed!");
}

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}