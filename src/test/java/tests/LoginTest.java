package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.excelUtils;

public class LoginTest extends BaseTest {
	
	
	@Test(dataProvider = "loginData")
	public void LoginPageScenario(String username,String password,String expectedResult)
	{
		//Reusable login
		loginToApplication(username, password);
		
		LoginPage login = new LoginPage(driver);
		
		//Condition base validation
		if (expectedResult.equalsIgnoreCase("valid")) {
			Assert.assertTrue(login.isDashboardDisplayed(), "Login failed");
	    } else {
	        Assert.assertTrue(login.isErrorDisplayed(), "Error message not displayed");
	    }
	}
	
	// DataProvider
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws Exception {

        return excelUtils.getData(
                "src/test/resources/testdata.xlsx",
                "Sheet1"
        );
    }

}
