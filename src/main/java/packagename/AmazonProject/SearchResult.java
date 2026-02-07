package packagename.AmazonProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResult 
{
	WebDriver driver;
	public SearchResult(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[@class='a-section aok-relative s-image-tall-aspect']")
	List<WebElement> result;
	
	public void clickonFirstProduct()
	{
		result.get(0).click();
	}
}
