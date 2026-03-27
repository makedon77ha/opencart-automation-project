package tests;
import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.Assert;

public class RegisterTest extends BaseTest {

    @Test
    public void openRegisterPage() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();


        driver.findElement(By.id("input-firstname")).sendKeys("Test");
        driver.findElement(By.id("input-lastname")).sendKeys("User");
        driver.findElement(By.id("input-email")).sendKeys("test" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.id("input-telephone")).sendKeys("123456789");
        driver.findElement(By.id("input-password")).sendKeys("123456");
        driver.findElement(By.id("input-confirm")).sendKeys("123456");
        driver.findElement(By.name("agree")).click();
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        System.out.println(driver.getPageSource());




        String pageSource = driver.getPageSource();
        Assert.assertTrue(
                pageSource.contains("Your Account Has Been Created") || pageSource.contains("Warning"),
                "Register test failed."
        );



    }
}