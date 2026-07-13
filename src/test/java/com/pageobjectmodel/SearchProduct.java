package com.pageobjectmodel;

import com.base.Base_Class;
import interfaceelements.SearchProductInterface;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProduct extends Base_Class implements SearchProductInterface {
    @FindBy(xpath = laptop_xpath)
    private static WebElement laptop;

    @FindBy(linkText = clickProduct_Link)
    private static WebElement clickProduct;

    public SearchProduct() {
        PageFactory.initElements(driver, this);
    }

    public static   void searchProduct() {
        navigateRefresh();
        clickElement(laptop);
        implicitWait(5);
        clickElement(clickProduct);
    }
}
