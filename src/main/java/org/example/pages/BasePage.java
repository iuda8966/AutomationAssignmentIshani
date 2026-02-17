package org.example.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import com.syscolab.qe.core.ui.web.SyscoLabWUI;
import org.example.common.Constants;

public class BasePage {
    static SyscoLabUI syscoLabUI;

    BasePage() {

    }

    public static void loadApplication() {
        syscoLabUI = new SyscoLabWUI(Constants.BROWSER);
        syscoLabUI.maximizeWindow();
        syscoLabUI.navigateTo(Constants.APP_URL);
        syscoLabUI.setTimeOut(45);

    }

    public static void quitApplication() {
        if (BasePage.syscoLabUI != null)
            BasePage.syscoLabUI.quit();
    }
}
