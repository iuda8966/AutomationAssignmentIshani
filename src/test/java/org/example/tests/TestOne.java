package org.example.tests;

import org.example.functions.Home;
import org.example.functions.Results;
import org.example.pages.BasePage;
import org.example.util.TestBase;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestOne extends TestBase {
    private String productName="Sherlock Holmes consulting detective";

    @BeforeClass(alwaysRun = true)
    public void init(ITestContext iTestContext) {
        iTestContext.setAttribute("feature", "Module Name - Feature Name");
    }


    @Test(description = "QMetry TC ID")
    public void verifySearchFunction(){
        Home.loadYourApplication();
        Home.enterProductName(productName);
        Home.clickOnSearch();
        Assert.assertEquals(Results.verifyResultsPage(),"Results");
        Results.selectTargetProduct();
        Assert.assertEquals(Results.getPrice(),"S$96.16");


    }

    @AfterClass
    public void quitApplication(){
        BasePage.quitApplication();
    }




}
