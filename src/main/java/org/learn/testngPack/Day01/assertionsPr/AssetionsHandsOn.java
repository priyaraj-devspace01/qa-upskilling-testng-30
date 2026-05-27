package org.learn.testngPack.Day01.assertionsPr;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AssetionsHandsOn {


    @Test
    public void checkAssertionWithText() throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='logo']//a[normalize-space()='Qafox.com']")));
        // assertTrue
//        Assert.assertTrue(logText.isDisplayed());
        // AssertFalse
//        Assert.assertFalse(logText.getText().equals("Qafox.come")); //as wrong text given, it will pass
        // AssertEquals
        Assert.assertEquals(logText.getText(), "Qafox.com");

        // Assert.notNull
        // suppose when we want to check and fail if the list is empty
        List<WebElement> navLinks = driver.findElements(By.xpath("//li[@class='dropdown']//a[@class='dropdown-toggle']"));
        // but if i pass wrong xpath, for which the list will be empty, will be failed here

//        Assert.assertNotNull(navLinks, "navLinks are empty please check carefully");// it is never null

        for(WebElement navLink : navLinks) {
            System.out.println(navLink.getText());
        }


        System.out.println("Successfully logged in ");


        Thread.sleep(2000);
        driver.quit();
    }
}
