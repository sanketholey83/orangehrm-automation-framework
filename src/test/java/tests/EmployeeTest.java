package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.PIMPage;

public class EmployeeTest extends BaseTest {
	
	
	@Test
	public void AddEmployeeTest() throws Exception
	{
		//Login
		
		loginToApplication("Admin", "admin123");  // ✅ reuse
		
		//PIM 
		
		PIMPage emp = new PIMPage(driver);
		emp.ClickPIMTab();
		emp.ClickAddBtn();
		emp.EnterEmployeeName("Sanket", "Test");
		emp.SaveEmpDetails();
		
		//Assertion
		
		boolean results = emp.isPersonalDetailsTextDisplayed();
		Assert.assertTrue(results, "Employee not Added");
		
		//SearchEmployee
		
		emp.ClickPIMTab();
		emp.searchEmployee("Sanket");
		
		//Assertion
		boolean actualresults = emp.isEmployeeFound();
		Assert.assertTrue(actualresults, "Employee not Found");
		
		emp.deleteEmployee();
		
		//Assertion
		
		boolean result2 = emp.noRecordFoundText();
		Assert.assertTrue(result2, "Employee not deleted");
	}

}
