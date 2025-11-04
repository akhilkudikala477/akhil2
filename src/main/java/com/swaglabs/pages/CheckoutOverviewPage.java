package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage {
	
	@FindBy(xpath="/html/body/div/div[2]/div[3]/div/div[2]/div[8]/a[2]")
	WebElement FinishButton;
	
	public CheckoutOverviewPage (WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}
	
	public void ClickOnFinishButton() {
		
		FinishButton.click();
	}

}
 