package arun.test;


import arun.components.Base;
import org.openqa.selenium.By;
import org.testng.annotations.*;

public class FacebookTest extends Base {

@Test(groups = {"Smoke", "Regression", "Sanity"})
    public void faceBookTest(){
    driver.get("https://www.facebook.com/");
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("hello");
driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("1234");
//driver.findElement(By.xpath("//button[@id='loginbutton']")).click();

    }
}
