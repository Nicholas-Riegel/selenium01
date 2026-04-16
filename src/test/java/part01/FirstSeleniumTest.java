package part01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    WebDriver driver;

    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void testLoggingIntoApplication() throws InterruptedException {

        Thread.sleep(2000);
        
        // get username input
        WebElement username = driver.findElement(By.name("username"));

        // enter username
        username.sendKeys("Admin");

        // get password input
        var password = driver.findElement(By.name("password"));

        // enter password
        password.sendKeys("admin123");

        // click login button
        driver.findElement(By.tagName("button")).click();

        Thread.sleep(2000);

        // get text of h6
        String actualResult = driver.findElement(By.tagName("h6")).getText();
        
        // set expected result
        String expectedResult = "Dashboard";

        // assert actual equals expected
        Assert.assertEquals(actualResult, expectedResult);
    }
}
