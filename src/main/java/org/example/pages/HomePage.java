package org.example.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import com.syscolab.qe.core.ui.web.SyscoLabWUI;
import org.example.common.Constants;
import org.openqa.selenium.By;

public class HomePage extends BasePage{

    private By serachProductText = By.id("twotabsearchtextbox");
    private By searchIcon=By.id("nav-search-submit-button");




public void  enterProductName(String productName){
    BasePage.syscoLabUI.isDisplayed(serachProductText);
    BasePage.syscoLabUI.sendKeys(serachProductText,productName);

}

public  void clickOnProductSearch(){

        BasePage.syscoLabUI.click(searchIcon);
}

}
