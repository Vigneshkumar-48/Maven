package com.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Base_Class {
    public static WebDriver driver;

    public static WebDriver browserLaunch(String browserType) {
        if (browserType.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public static void launchUrl(String url) {
        driver.get(url);
    }

    public static void clickElement(WebElement element) {
        element.click();
    }

    public static void passInput(WebElement element, String value) {
        element.sendKeys(value);
    }

    public static void implicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public static void navigateRefresh() {
        driver.navigate().refresh();
    }


}
