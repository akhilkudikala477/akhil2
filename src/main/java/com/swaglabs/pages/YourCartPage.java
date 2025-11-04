package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YourCartPage {
	@FindBy(xpath = "/html/body/div/div[2]/div[3]/div/div[2]/a[2]")
	WebElement CheckOutButton;

	@FindBy(xpath = "/html/body/div/div[2]/div[2]")
	WebElement YourCartHeader;

	public YourCartPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}

	public void ClickOnCheckOutButton() {
		CheckOutButton.click();
	}

	public String GetYourCartText() {
		return YourCartHeader.getText();
	}

}
