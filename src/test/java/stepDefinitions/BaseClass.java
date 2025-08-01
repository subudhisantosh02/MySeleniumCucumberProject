package stepDefinitions;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import pageObjects.AddCustomerPage;
import pageObjects.LogInPage;
import pageObjects.SearchCustomerPage;

public class BaseClass {
	
	public WebDriver driver;
	public LogInPage lp;
	public AddCustomerPage addcust;
	public SearchCustomerPage searchCust;
	public static Logger logger;
	public Properties configprop;
	
	
	//created for generating random string for unique email
	public static String randomstring()
	{
		
		String geneatedString1=RandomStringUtils.randomAlphabetic(5);
		return (geneatedString1);
		
	}
	
	
	

}
