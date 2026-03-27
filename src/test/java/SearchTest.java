package tests;
import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class SearchTest extends BaseTest {



    @Test
    public void searchProductTest() {

        driver.findElement(By.name("search")).sendKeys("macbook");
        driver.findElement(By.cssSelector("button[type='button'][class='btn btn-default btn-lg']")).click();

        Assert.assertTrue(
                driver.getPageSource().toLowerCase().contains("macbook"),
                "Search result does not contain expected product."
        );
    }
}