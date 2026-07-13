package com.pageobjectmodel;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import interfaceelements.LoginInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static com.base.Base_Class.*;
import static interfaceelements.LoginInterfaceElements.*;

public class LoginPage extends Base_Class implements LoginInterfaceElements {
    @FindBy(id = logIn_id)
    private WebElement loginBtn;

    @FindBy(css = userName_Css)
    private WebElement username;

    @FindBy(xpath = pwd_xpath)
    private WebElement password;

    @FindBy(xpath = signIn_contains)
    private WebElement signInBtn;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public void loggedIn() {
        clickElement(loginBtn);
        implicitWait(3);
        passInput(username, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("Username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("password"));
        clickElement(signInBtn);
    }
}
