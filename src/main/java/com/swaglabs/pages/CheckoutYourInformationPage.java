package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutYourInformationPage {
	@FindBy(xpath = "/html/body/div/div[2]/div[3]/div/form/div[1]/input[1]")
	WebElement FirstNameField;

	@FindBy(xpath = "/html/body/div/div[2]/div[3]/div/form/div[1]/input[2]")
	WebElement LastNameField;

	@FindBy(xpath = "/html/body/div/div[2]/div[3]/div/form/div[1]/input[3]")
	WebElement ZipCodeField;

	@FindBy(xpath = "/html/body/div/div[2]/div[3]/div/form/div[2]/input")
	WebElement ContinueButton;

	public CheckoutYourInformationPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}

	public void EnterFirstName() {
		FirstNameField.sendKeys("kudikala");
	}

	public void EnterLastName() {
		LastNameField.sendKeys("akhil");
	}

	public void EnterZipCode() {
		ZipCodeField.sendKeys("505209");
	}

	public void ClickOnContinue() {
		ContinueButton.click();
	}

}
