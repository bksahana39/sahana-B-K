package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	private By usn = By.name("usernmae");
	private By psw = By.name("password");
	private By loginbtn = By.xpath("//button[.='Login']");
	private WebDriver driver;
	
	public Loginpage(WebDriver driver)
	{
		this.driver = driver;
	}
	public void enterusername(String text)
	{
		driver.findElement(usn).sendKeys(text);
	}
	public void enterpassword(String text)
	{
		driver.findElement(psw).sendKeys(text);
	}
	public void clickLogin()
	{
		driver.findElement(loginbtn).click();
	}

}
