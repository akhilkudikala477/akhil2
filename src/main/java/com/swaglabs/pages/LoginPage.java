package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(tagName  = "//title")
	WebElement SwagLabsHeader1;
	
	@FindBy(xpath = "/html/body/div[2]/div[1]/div/div/form/input[1]")
	WebElement UserNameField;

	@FindBy(xpath = "/html/body/div[2]/div[1]/div/div/form/input[2]")
	WebElement PasswardField;

	@FindBy(xpath = "/html/body/div[2]/div[1]/div/div/form/input[3]")
	WebElement LoginButton;

	public LoginPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}
	public String GetSwagLabsText() {
		return SwagLabsHeader1.getText();
	}
	

	public void EnterUserName() {
		UserNameField.sendKeys("standard_user");
	}

	public void EnterPassord() {
		PasswardField.sendKeys("secret_sauce");
	}

	public void clickOnLogin() {
		LoginButton.click();
	}

}
