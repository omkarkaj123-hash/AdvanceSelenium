package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//input[@id='username']")
	private WebElement Username;
	
	@FindBy(xpath="//input[@id='inputPassword']")
	private WebElement Pass;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement login;

	public WebElement getLogin() {
		return login;
	}

	public WebElement getUsername() {
		return Username;
	}

	public WebElement getPass() {
		return Pass;
	}
	
	

}
