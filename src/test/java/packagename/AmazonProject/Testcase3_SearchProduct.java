package packagename.AmazonProject;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Testcase3_SearchProduct  extends BaseClass
{

 @Test
 public void searchproduct() throws InterruptedException
 {
	 
	Homepage1 homepage=new Homepage1(driver);
	Thread.sleep(1000);
	homepage.hoverOverAccountandList(driver);
	homepage.signinforlogin();
	
	LoginPage1 loginpage=new LoginPage1(driver);
	loginpage.username();
	Thread.sleep(1000);
	loginpage.continueButton();
	Thread.sleep(1000);
	loginpage.pwd();
	Thread.sleep(1000);
	loginpage.signin();
	homepage.search();
	
	SearchResult sr=new SearchResult(driver);
	sr.clickonFirstProduct();
	Set<String> ids = driver.getWindowHandles();
	Iterator<String> it = ids.iterator();

	String parentid = it.next();
	String childid = it.next();
	
	driver.switchTo().window(childid);
	Thread.sleep(3000);
	Actions actions = new Actions(driver);
	actions.scrollByAmount(0, 600).perform();
	Thread.sleep(3000);
	
	ProductPage p1=new ProductPage(driver);
	p1.addtocart();
	Thread.sleep(1000);
}
}
