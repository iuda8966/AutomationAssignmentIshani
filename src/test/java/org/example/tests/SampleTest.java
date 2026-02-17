package org.example.tests;

import org.example.functions.Login;
import org.example.util.TestBase;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SampleTest extends TestBase {

    private String customerNumber = "123";

    @BeforeClass(alwaysRun = true)
    public void init(ITestContext iTestContext) {
        iTestContext.setAttribute("feature", "Module Name - Feature Name");
    }

    @Test(description = "QMetry TC ID")
    public void testSampleE2EFlowDemonstration() throws Exception {
        Login.loadYourApplication(customerNumber); //this parameter is passed as an example.
        softAssert.assertTrue(Login.isSyscoLogoDisplayed(),"Sysco logo is not available");
        softAssert.assertAll();
    }

    @Test(description = "QMetry TC ID")
    public void testSampleE2EFlowDemonstrationInQLabV2() throws Exception {
        Login.loadYourApplicationInQLabV2();
        softAssert.assertTrue(Login.isSyscoLogoDisplayed(),"Sysco logo is not available");
        softAssert.assertAll();
    }
}
