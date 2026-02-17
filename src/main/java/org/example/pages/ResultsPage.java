package org.example.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ResultsPage extends BasePage {

    static HomePage homePage = new HomePage();

    private By resultsPageTitle = By.xpath("//h2[normalize-space()='Results']");
    private By targetProduct = By.xpath("//img[@alt='Asmodee SCSHJW01IT Sherlock Holmes Inspection Consultant: Jack the Ripper and Adventures in the West End Board Game Editio...']");
    private By priceLabel1=By.xpath("//span[@class='aok-offscreen']");

    public String getPageTitle() {
        return BasePage.syscoLabUI.getText(resultsPageTitle);
    }

    public void selectproduct() {
        BasePage.syscoLabUI.click(targetProduct);

    }

    public String getPrice(){

        String price= BasePage.syscoLabUI.getAttribute(priceLabel1,"innerText");
        return  price;
    }





}
