package org.example.functions;

import org.example.pages.AddToCartPage;


public class AddToCart {

    private AddToCart(){

    }

    static AddToCartPage addToCartPage = new AddToCartPage();

    public static String getPrice() {
        return addToCartPage.getPrice();
    }
}
