package tests;

import base.BaseTest;
import org.openqa.selenium.By;

import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();



        driver.findElement(By.id("input-email")).sendKeys("test@test.com");
        driver.findElement(By.id("input-password")).sendKeys("123456");

        driver.findElement(By.cssSelector("input[type='submit']")).click();
        Assert.assertTrue(
                driver.getPageSource().contains("My Account"),
                "Login was not successful."
        );




    }
}