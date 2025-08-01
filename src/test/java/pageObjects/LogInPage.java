package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogInPage {
	
	public WebDriver driver;
	
	//constructor
	
	public LogInPage(WebDriver driver)
	{
		this.driver=driver;
		//driver=new ChromeDriver();
		PageFactory.initElements(driver, this);
	}
	
//locators
@FindBy(xpath="//input[@id='Email']") WebElement txt_email;
@FindBy(xpath="//input[@id='Password']") WebElement txt_password;
@FindBy(xpath="//button[normalize-space()='Log in']") WebElement btn_login;
@FindBy(xpath="//a[normalize-space()='Logout']") WebElement btn_logout;


//action methods
public void setUserName(String email)
{
	txt_email.clear();
	txt_email.sendKeys(email);
}

public void setpassWord(String pwd)
{
	txt_password.clear();
	txt_password.sendKeys(pwd);
}

public void clickLogIn()
{
	btn_login.click();
}
public void clickLogout() throws InterruptedException
{
	
	btn_logout.click();
}


}
