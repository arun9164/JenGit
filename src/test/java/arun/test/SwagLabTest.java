package arun.test;

import arun.components.Base;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class SwagLabTest extends Base {

    @Test(groups = {"Sanity", "Regression"})
    public void swagLabMethodTest() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
}
