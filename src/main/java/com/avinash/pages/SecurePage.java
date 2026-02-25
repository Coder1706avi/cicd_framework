package com.avinash.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SecurePage extends BasePage {

    @FindBy(id = "flash")
    WebElement successMsg;

    public SecurePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        PageFactory.initElements(driver, this);
    }

    public String getSuccessMessage() {
        return getText(successMsg);
    }
}