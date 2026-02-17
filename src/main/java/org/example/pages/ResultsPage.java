package org.example.pages;

import org.openqa.selenium.By;

public class ResultsPage extends BasePage {

    private final By resultsPageTitle = By.xpath("//h2[normalize-space()='Results']");


    public String getPageTitle() {
        BasePage.syscoLabUI.isDisplayed(resultsPageTitle);
        return BasePage.syscoLabUI.getText(resultsPageTitle);
    }

    private By getTargetProductLocator(String productName) {

        return By.xpath("//span[@data-component-type='s-search-results']//h2[contains(@aria-label, '" + productName + "')]");
    }

    public void selectproduct(String productName) {
        BasePage.syscoLabUI.isDisplayed(getTargetProductLocator(productName));
        BasePage.syscoLabUI.click(getTargetProductLocator(productName));

    }


}
