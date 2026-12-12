package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.AbstractComponents;

public class LoginPage extends AbstractComponents {
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "username")
	WebElement username;

	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(xpath = "//button[@id='submit']")
	WebElement loginButton;
	
	By loginByttonBy =By.xpath("//button[@id='submit']");
	
	public void enterUserName(String userName) {
		username.clear();
		username.sendKeys(userName);
		
	}
	
	public void enterPassword(String pwd) {
		password.clear();
		password.sendKeys(pwd);
		
	}
	
	public void clickLogin() {
		waitForElements(loginByttonBy);
		loginButton.click();
	}
	
	

}
