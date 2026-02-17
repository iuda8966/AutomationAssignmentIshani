package org.example.functions;

import org.example.pages.HomePage;
import org.example.pages.ResultsPage;

public class Results {

    static ResultsPage resultsPage=new ResultsPage();

    public static String verifyResultsPage(){
       return resultsPage.getPageTitle();
    }

    public static void selectTargetProduct(){
        resultsPage.selectproduct();
    }

    public static String getPrice(){
        return resultsPage.getPrice();
    }

}
