package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.waitUtils;


public class LoginPage  {
	
	WebDriver driver;
	waitUtils wait;
	
	//Locators
	
	@FindBy(xpath = "//input[@name = 'username']") private WebElement username;
	@FindBy(xpath = "//input[@name = 'password']") private WebElement password;
	@FindBy(xpath = "//button[@class = 'oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']") private WebElement loginbtn;
	@FindBy(xpath = "//h6[text()='Dashboard']") private WebElement dashboradText;
	@FindBy(xpath = "//p[@class = 'oxd-text oxd-text--p oxd-alert-content-text']") private WebElement errorMsg;
	
	
	//constructor
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;                 //this structure help us to performed parallel testing
		PageFactory.initElements(driver,this);
		wait = new waitUtils(driver);
	}
	
	public void enteredusername(String userid)
	{
		username.sendKeys(userid);
	}
	
	public void enteredpassword(String userpass)
	{
		password.sendKeys(userpass);
	}
	
	public void loginbtnClick()
	{
		loginbtn.click();
	}
	
	public boolean isDashboardDisplayed()
	{
		return dashboradText.isDisplayed();
	}
	
	public boolean isErrorDisplayed() {
	    wait.waitForElementVisible(errorMsg);   // explicit wait
	    return errorMsg.isDisplayed();
	}
	

}
