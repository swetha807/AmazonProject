package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage 
{
	WebDriver driver;
//step1
	@FindBy(id="email")
	WebElement un;
	@FindBy(id="pass")
	WebElement pwd;
	@FindBy(name="login")
	WebElement login;
//step2
	public void userName()
	{
		un.sendKeys("swethakk38@gmail.com");
	}
	public void password()
	{
		pwd.sendKeys("123456");
	}
	public void loginWithValidCredentials()
	{
		login.click();
	}
	//step3
	public Loginpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
