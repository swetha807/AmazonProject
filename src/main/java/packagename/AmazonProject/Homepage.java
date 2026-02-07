package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage 
{
	WebDriver driver;
    public Homepage(WebDriver driver) 
    {
    	PageFactory.initElements(driver, this);
    }
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement accountandlist;
	public void hoverOverAccountandList(WebDriver driver) 
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountandlist).perform();
	}
	@FindBy(xpath="//span[.='Sign in']")
	WebElement signin;
	public void signinforlogin() 
	{
		signin.click();
	}
}
