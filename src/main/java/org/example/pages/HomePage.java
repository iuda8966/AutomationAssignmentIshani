package org.example.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By serachProductText = By.id("twotabsearchtextbox");
    private final By searchIcon = By.id("nav-search-submit-button");


    public void enterProductName(String productName) {
        BasePage.syscoLabUI.isDisplayed(serachProductText);
        BasePage.syscoLabUI.sendKeys(serachProductText, productName);

    }

    public void clickOnProductSearch() {
        BasePage.syscoLabUI.isEnabled(searchIcon);
        BasePage.syscoLabUI.click(searchIcon);
    }

}
