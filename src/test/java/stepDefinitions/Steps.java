package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.junit.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AddCustomerPage;
import pageObjects.LogInPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass {

	@Before
	public void setup() throws IOException {
        //logger setup
		logger = LogManager.getLogger(this.getClass());

		// Reading config.properties

		configprop = new Properties();
		FileInputStream fis = new FileInputStream("config.properties");// file is in project location
		configprop.load(fis);
		String br = configprop.getProperty("browser");
		if (br.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		} else if (br.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}

		else if (br.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}

	}

	@Given("User launch the Chrome Browser")
	public void user_launch_the_chrome_browser() {
		
		

		logger.info("***************Launching browser****************************");
		lp = new LogInPage(driver);

	}

	@When("User open URL {string}")
	public void user_open_url(String url) {
		logger.info("***************Opening  URL****************************");
		driver.get(url);

	}

	@When("User enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
		logger.info("***************Providing login details****************************");
		lp.setUserName(email);
		lp.setpassWord(password);
	}

	@When("click on Login")
	public void click_on_login() {

		logger.info("***************started login process****************************");
		lp.clickLogIn();
		// Alert alert=driver.switchTo().alert();
		// alert.accept();

	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String title) {
		if (driver.getPageSource().contains("Login was unsuccessful.")) {
			driver.close();
			Assert.assertTrue(false);
		} else {
			Assert.assertEquals(title, driver.getTitle());
		}
	}

	@When("User click on Logout link")
	public void user_click_on_logout_link() throws InterruptedException {
		logger.info("***************logout ****************************");
		Thread.sleep(3000);
		lp.clickLogout();
		Thread.sleep(2000);

	}

	@Then("close Browser")
	public void close_browser() {
		logger.info("***************closing browser ****************************");
		driver.quit();

	}

	// customer feature step definitions

	@Then("User can view Dashboard")
	public void user_can_view_dashboard() {

		addcust = new AddCustomerPage(driver);
		Assert.assertEquals("Dashboard / nopCommerce administration", addcust.getPageTitle());

	}

	@When("User click on customers Menu")
	public void user_click_on_customers_menu() throws InterruptedException {
		Thread.sleep(3000);
		addcust.clickOnCustomersMenu();
	}

	@When("click on custmers Menu Item")
	public void click_on_custmers_menu_item() throws InterruptedException {
		Thread.sleep(2000);
		addcust.clickOnCustomersMenuItem();
	}

	@When("click on Add new button")
	public void click_on_add_new_button() throws InterruptedException {

		addcust.clickOnAddnew();
		Thread.sleep(2000);

	}

	@Then("user can view Add new customer page")
	public void user_can_view_add_new_customer_page() {

		Assert.assertEquals("Add a new customer / nopCommerce administration", addcust.getPageTitle());
	}

	@When("user enter customer info")
	public void user_enter_customer_info() throws InterruptedException {

		String email = randomstring() + "@gmail.com";
		addcust.setEmail(email);
		addcust.setPassword("test123");
		// registered deafult
		// not possible for both guest and registered
		// guests or registered
		addcust.setCustomerRoles("Guest");
		Thread.sleep(3000);

		addcust.setManagerOfVendor("Vendor 2");
		addcust.setGender("Male");
		addcust.setFirstName("Pavan");
		addcust.setLastName("Kumar");
		// addcust.setDob("7/05/1985"); // Format: D/MM/YYY
		addcust.setCompanyName("busyQA");
		addcust.setAdminContent("This is for testing.........");

	}

	@When("click on Save button")
	public void click_on_save_button() throws InterruptedException {
		addcust.clickOnSave();
		Thread.sleep(2000);
	}

	@Then("user can view confirmation message {string}")
	public void user_can_view_confirmation_message(String msg) {

		Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
				.contains("The new customer has been added successfully."));

	}

	// steps for searching a customer through email id

	@When("Enter customer EMail")
	public void enter_customer_e_mail() {
		searchCust = new SearchCustomerPage(driver);
		searchCust.setEmail("victoria_victoria@nopCommerce.com");

	}

	@When("Click on search button")
	public void click_on_search_button() throws InterruptedException {

		searchCust.clickSearch();
		Thread.sleep(3000);
	}

	@Then("User should found Email in the Search table")
	public void user_should_found_email_in_the_search_table() {

		boolean status = searchCust.searchCustomerByEmail("victoria_victoria@nopCommerce.com");
		Assert.assertEquals(true, status);
	}

	// searching a customer by using firstname and lastname

	@When("Enter customer FirstName")
	public void enter_customer_first_name() {
		searchCust = new SearchCustomerPage(driver);
		searchCust.setFirstName("Victoria");
	}

	@When("Enter customer LastName")
	public void enter_customer_last_name() {
		searchCust.setLastName("Terces");
	}

	@Then("User should found Name in the Search table")
	public void user_should_found_name_in_the_search_table() {

		boolean status = searchCust.searchCustomerByName("Victoria Terces");
		Assert.assertEquals(true, status);

	}

}
