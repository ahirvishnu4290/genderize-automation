package io.genderize.testsuite;

import io.genderize.customlisteners.CustomListeners;
import io.genderize.pages.HomePage;
import io.genderize.testbase.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import testdata.TestData;

@Listeners(CustomListeners.class)
public class HomePageTest extends BaseTest {

    HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();

    }

    @Test(dataProvider = "NameWithGender", dataProviderClass = TestData.class)
    public void testMultipleNames(String name, String gender) {
        homePage.enterName(name);
        homePage.clickOnSearchBtn();
        homePage.verifyTheGenderResults(gender);

    }
}
