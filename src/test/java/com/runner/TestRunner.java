package com.runner;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.util.Date;

public class TestRunner extends Base_Class {
    public static void main(String[] args) throws Exception {
        browserLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
        PageObjectManager.getPageObjectManager().getLoginPage().loggedIn();
        PageObjectManager.getPageObjectManager().getSearchProduct().searchProduct();
        PageObjectManager.getPageObjectManager().getAddToCart().addToCart();


        Date currentDate = new Date();
        String dateFile = currentDate.toString().replace(" ", "").replace(":", "");
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Screenshots");
        File destination = new File("C:\\Users\\vigne\\IdeaProjects\\Maven_Task1\\src\\Screenshots" + dateFile + ".png");
        FileHandler.copy(screenshot, destination);
        System.out.println("Screenshot saved at: " + destination.getAbsolutePath());

        driver.quit();
    }
}
