package packagename.AmazonProject;

import org.testng.annotations.Test;

public class Testcase2_Login_Amazon extends BaseClass
{
@Test
public void withValidCredentials() throws InterruptedException
{
	Homepage homepage=new Homepage(driver);
	Thread.sleep(3000);
	homepage.hoverOverAccountandList(driver);
	homepage.signinforlogin();
	Thread.sleep(3000);
	LoginPage1 loginpage=new LoginPage1(driver);
	loginpage.username();
	Thread.sleep(3000);
	loginpage.continueButton();
	Thread.sleep(3000);
	loginpage.pwd();
	Thread.sleep(3000);
	loginpage.signin();
}
}
