package io.genderize.pages;

import com.aventstack.extentreports.Status;
import io.genderize.customlisteners.CustomListeners;
import io.genderize.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class HomePage extends Utility {
    private static final Logger log = LogManager.getLogger(HomePage.class);

    @CacheLookup
    @FindBy(id = "trial-input")
    WebElement enterName;

    @CacheLookup
    @FindBy(xpath = "//button[@aria-label='Check gender']")
    WebElement searchBtn;

    @CacheLookup
    @FindBy(xpath = "//p[@class='max-w-[400px] text-center mt-6 text-smi font-mono']")
    WebElement resultText;

    public void enterName(String name) {
        Reporter.log("Enter name as : " + name);
        log.info("Enter name as : " + name);
        CustomListeners.test.log(Status.PASS, "Enter name as : " + name);
        sendTextToElement(enterName, name);
    }

    public void clickOnSearchBtn() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        log.info("Click on search button");
        CustomListeners.test.log(Status.PASS, "Click on search button");
        clickOnElement(searchBtn);
    }

    public void verifyTheGenderResults(String expected) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Reporter.log("get text of result  : " + getTextFromElement(resultText));
        log.info("get text of result  : " + getTextFromElement(resultText));
        CustomListeners.test.log(Status.PASS, "get text of result : " + getTextFromElement(resultText));
        Assert.assertTrue(getTextFromElement(resultText).contains(expected));
    }

}
