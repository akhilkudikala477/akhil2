package com.swaglabs.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.swaglabs.pages.CheckoutOverviewPage;
import com.swaglabs.pages.CheckoutYourInformationPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductPage;
import com.swaglabs.pages.YourCartPage;

public class LoginTest extends BaseTest{

	WebDriver driver;
	LoginPage loginPage;
	ProductPage productPage;
	YourCartPage yourCartPage;
	CheckoutYourInformationPage checkoutYourInformationPage;
	CheckoutOverviewPage checkoutOverviewPage;

	@Test(priority = 1)
	public void setup() {
		/*
		 * WebDriverManager.chromedriver().setup(); ChromeOptions options = new
		 * ChromeOptions(); options.addArguments("--incognito"); driver = new
		 * ChromeDriver(options);
		 */
		driver = GetIEDriver();
		loginPage = new LoginPage(driver);
		productPage = new ProductPage(driver);
		yourCartPage = new YourCartPage(driver);
		checkoutYourInformationPage = new CheckoutYourInformationPage(driver);
		checkoutOverviewPage = new CheckoutOverviewPage(driver);

		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
	}

	@Test(priority = 2)
	public void testVaildLogin() throws InterruptedException {

		String header1 = driver.getTitle();
		Assert.assertEquals(header1, "Swag Labs");

		loginPage.EnterUserName();
		loginPage.EnterPassord();
		loginPage.clickOnLogin();

		String header = productPage.GetProductsText();
		Assert.assertEquals(header, "Products");
	}

	@Test(priority = 3)

	public void testAddTOCart() throws InterruptedException {
		productPage.ClickOnAadToCart();
		productPage.ClickOnAadToCart1();
		productPage.ClickOnAadToCart2();
		Thread.sleep(2000);
		productPage.ClickOnCartButton();

		String header = yourCartPage.GetYourCartText();
		Assert.assertEquals(header, "Your Cart");
	}

	@Test(priority = 4)
	public void testCheckOuTButton() throws InterruptedException {
		Thread.sleep(3000);

		yourCartPage.ClickOnCheckOutButton();
		Thread.sleep(3000);

	}

	@Test(priority = 5)
	public void TestCheckoutYourInformation() throws InterruptedException {
		checkoutYourInformationPage.EnterFirstName();
		checkoutYourInformationPage.EnterLastName();
		checkoutYourInformationPage.EnterZipCode();
		checkoutYourInformationPage.ClickOnContinue();

		Thread.sleep(3000);
	}

	@Test(priority = 6)
	public void TestFinishButton() throws InterruptedException {
		checkoutOverviewPage.ClickOnFinishButton();
		Thread.sleep(3000);
		driver.quit();
	}

}
