package packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage1 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
public Homepage1(WebDriver driver) 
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
	wait.until(ExpectedConditions.visibilityOf(signin));
	signin.click();
}
@FindBy(xpath="//input[@id='twotabsearchtextbox']")
WebElement search;
public void search() 
{
	wait.until(ExpectedConditions.visibilityOf(search));
	search.sendKeys("shoe"+Keys.ENTER);
}

}

