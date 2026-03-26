package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Dashboardpage {

	private By dashboard = By.xpath("//h6[.='Dashboard']");
	private By profileoptions = By.xpath("//span[@class='0xd-userdropdown-tab']");
	private By logout = By.xpath("//a[.='Logout']");
	private WebDriver driver;
	
	public Dashboardpage(WebDriver driver) {
	this.driver = driver;
	
	}
		 public WebElement getDashboard()
		 {
			 WebElement dashboardElement = driver.findElement(dashboard);
			 return dashboardElement;
			 
		 }
		 public void clickoptions()
		 {
			 driver.findElement(profileoptions).click();
		
			
		}
		 public void clickoLogout()
		 {
			 driver.findElement(logout).click();
	}
		
	}


