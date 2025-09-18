package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMGet {

	public POMGet(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="email")
	private WebElement Username;
	
	
	@FindBy(id="pass")
	private WebElement pass;

	public WebElement getUsername() {
		return Username;
	}

	public WebElement getPass() {
		return pass;
	}



	

}
