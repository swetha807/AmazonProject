package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase1_Homepage extends BaseClass
{

 @Test
 public void Homepage() throws InterruptedException
 {
	 
	 Homepage1 h1=new Homepage1(driver);
	 h1.hoverOverAccountandList(driver);
	 h1.signinforlogin();
	 
 }
 
}
