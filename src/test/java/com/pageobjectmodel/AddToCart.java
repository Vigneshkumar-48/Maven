package com.pageobjectmodel;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import interfaceelements.AddToCartInterface;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddToCart extends Base_Class implements AddToCartInterface {
    @FindBy(linkText = addToCart_link)
    private WebElement addToCart;

    @FindBy(css = cart_css)
    private WebElement cartPage;

    @FindBy(xpath = placeOrder_xpath)
    private WebElement placeOrder;

    @FindBy(css = details_css)
    private WebElement nameDetail;

    @FindBy(css = country_css)
    private WebElement country;

    @FindBy(css = city_css)
    private WebElement city;

    @FindBy(css = creditCard_css)
    private WebElement creditCard;

    @FindBy(css = month_css)
    private WebElement month;

    @FindBy(css = year_css)
    private WebElement year;

    @FindBy(xpath = purchase_xpath)
    private WebElement purchase;

    public AddToCart() {
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {

        clickElement(addToCart);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();


        implicitWait(2);
        clickElement(cartPage);
        implicitWait(2);
        clickElement(placeOrder);


        implicitWait(5);
        passInput(nameDetail, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Name"));
        passInput(country, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Country"));
        passInput(city, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("City"));
        passInput(creditCard, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("CreditCard"));
        passInput(month, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Month"));
        passInput(year, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Year"));


        implicitWait(3);
        clickElement(purchase);
    }


}
