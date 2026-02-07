package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase1_LogintoFacebooksearchfriend
{
	WebDriver driver;
	@Test
public void withValidCredentials()
{
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	Loginpage loginpage=new Loginpage(driver);
	loginpage.userName();
	loginpage.password();
	loginpage.loginWithValidCredentials();
}
}
