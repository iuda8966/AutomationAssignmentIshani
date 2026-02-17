package org.example.functions;

import org.example.pages.HomePage;
import org.example.pages.LoginPage;

public class Home {

    static HomePage homePage=new HomePage();


    public static void loadYourApplication(){
        homePage.loadApplication();

    }

    public  static void enterProductName(String productName){
        homePage.enterProductName(productName);

    }
    public static void clickOnSearch(){
        homePage.clickOnProductSearch();
    }






}
