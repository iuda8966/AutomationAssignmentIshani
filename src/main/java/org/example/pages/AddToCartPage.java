package org.example.pages;

import org.openqa.selenium.By;

public class AddToCartPage extends BasePage {


    private final By priceLabel1 = By.xpath("//span[@class='aok-offscreen']");

    public String getPrice() {

        String price = BasePage.syscoLabUI.getAttribute(priceLabel1, "innerText");
        String actualPrice=price.substring(1);
        return actualPrice;
    }
}
