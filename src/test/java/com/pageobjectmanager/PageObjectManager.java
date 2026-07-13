package com.pageobjectmanager;

import com.pageobjectmodel.AddToCart;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchProduct;
import utility.FileReaderManager;

public class PageObjectManager {
    private LoginPage loginPage;
    private FileReaderManager fileReaderManager;
    private static PageObjectManager pageObjectManager;
    private SearchProduct searchProduct;
    private AddToCart addToCart;

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public FileReaderManager getFileReaderManager() {
        if (fileReaderManager == null) {
            fileReaderManager = new FileReaderManager();
        }
        return fileReaderManager;
    }

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }

    public SearchProduct getSearchProduct() {
        if (searchProduct == null) {
            searchProduct = new SearchProduct();
        }
        return searchProduct;
    }

    public AddToCart getAddToCart() {
        if (addToCart == null) {
            addToCart = new AddToCart();
        }
        return addToCart;
    }
}
