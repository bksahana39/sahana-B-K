package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basepage {
	WebDriver driver;
	Dashboardpage dp;
	Loginpage lp;
	
	//@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrm.com/web/index.php/auth/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		lp = new Loginpage(driver);
		dp = new Dashboardpage(driver);
		lp.enterusername("admin");
		lp.enterpassword("admin123");
		lp.clickLogin();
		
	}
	//@aftermethods
	
	public void tearDown()
	{
		dp.clickoptions();
		dp.clickoLogout();
		driver.quit();
	}
	
	

}
