package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 
{
	WebDriver driver;
	public LoginPage1(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="email")
	WebElement email;
	public void username()
	{
		email.sendKeys("9550361163");
	}
	@FindBy(xpath="//input[@type='submit']")
	WebElement continueButton;
    public void continueButton() 
    {
		
		continueButton.click();
	}
	@FindBy(xpath="//input[@type='password']")
	WebElement pwd;
	public void pwd()
	{
		pwd.sendKeys("swetha@123");
	}@FindBy(id="signInSubmit")
	WebElement signin;
	public void signin()
	{
		signin.click();
	}
	
	}
