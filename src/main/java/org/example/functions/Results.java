package org.example.functions;

import org.example.pages.ResultsPage;

public class Results {
    static ResultsPage resultsPage = new ResultsPage();

    private Results() {

    }

    public static String verifyResultsPage() {
        return resultsPage.getPageTitle();
    }

    public static void selectTargetProduct(String productName) {
        resultsPage.selectproduct(productName);
    }


}
