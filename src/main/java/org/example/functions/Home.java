package org.example.functions;

import org.example.pages.BasePage;
import org.example.pages.HomePage;

public class Home {
    static HomePage homePage = new HomePage();

    private Home() {

    }

    public static void loadYourApplication() {
        BasePage.loadApplication();

    }

    public static void enterProductName(String productName) {
        homePage.enterProductName(productName);

    }

    public static void clickOnSearch() {
        homePage.clickOnProductSearch();
    }


}
