package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.waitUtils;

public class PIMPage {
	
	WebDriver driver;
	waitUtils wait;
	
	//Locators
	
	@FindBy(xpath = "//span[text()='PIM']") private WebElement PIM_Menu;
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']") private WebElement ADDBtn;
	@FindBy(xpath = "//input[@name='firstName']") private WebElement FIRSTName;
	@FindBy(xpath = "//input[@name='lastName']") private WebElement LASTName;
	@FindBy(xpath = "//button[@type='submit']") private WebElement SAVEBtn;
	@FindBy(xpath = "//h6[text()='Personal Details']") private WebElement PersonalDetailsHeader;
	@FindBy(xpath = "//input[@placeholder='Type for hints...']") private WebElement EmployeeSearchBox;
	@FindBy(xpath = "//button[@type='submit']") private WebElement searchBtn;
	@FindBy(xpath = "//div[@role='row']") private WebElement resultRow;
	@FindBy(xpath = "//i[@class='oxd-icon bi-trash']") private WebElement deleteBtn;

	@FindBy(xpath = "//button[text()=' Yes, Delete ']") private WebElement confirmDeleteBtn;

	@FindBy(xpath = "//span[text()='No Records Found']") private WebElement noRecordText;
	
	
	public PIMPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new waitUtils(driver);
		
	}
	
	public void ClickPIMTab()
	{
		wait.waitForElementVisible(PIM_Menu);
		PIM_Menu.click();
	}
	
	public void ClickAddBtn()
	{
		wait.waitForElementVisible(ADDBtn);
		ADDBtn.click();
	}
	
	public void EnterEmployeeName(String firstname,String lastname)
	{
		wait.waitForElementVisible(FIRSTName);
		FIRSTName.sendKeys(firstname);
		LASTName.sendKeys(lastname);
	}
	
	public void SaveEmpDetails() throws Exception
	{
	/*    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement saveButton = wait.until(
	        ExpectedConditions.elementToBeClickable(SAVEBtn));

	    saveButton.click(); */
		
		wait.waitForElementClickable(SAVEBtn);

		Thread.sleep(2000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", SAVEBtn);
		
	}
	
	public boolean isPersonalDetailsTextDisplayed()
	{
		wait.waitForElementVisible(PersonalDetailsHeader);
		return PersonalDetailsHeader.isDisplayed();
	}
	
	public void searchEmployee(String name)
	{
		wait.waitForElementVisible(EmployeeSearchBox);
		EmployeeSearchBox.sendKeys(name);
		searchBtn.click();
		
	}
	
	public boolean isEmployeeFound()
	{
		wait.waitForElementVisible(resultRow);
		return resultRow.isDisplayed();
	}
	
	public void deleteEmployee()
	{
		wait.waitForElementVisible(deleteBtn);
		deleteBtn.click();
		
		wait.waitForElementVisible(confirmDeleteBtn);
		confirmDeleteBtn.click();
	}
	
	public boolean noRecordFoundText()
	{
		wait.waitForElementVisible(noRecordText);
		return noRecordText.isDisplayed();
	}

}
