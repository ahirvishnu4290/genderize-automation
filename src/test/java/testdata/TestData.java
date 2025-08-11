package testdata;

import org.testng.annotations.DataProvider;

public class TestData {
    @DataProvider(name = "NameWithGender")
    public Object[][] getData() {
        Object[][] data = new Object[][]{
                {"Michael", "male"},
                {"Sarah", "female"},
                {"John", "male"}
        };
        return data;
    }
}
