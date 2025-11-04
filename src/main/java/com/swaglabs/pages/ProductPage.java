package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	@FindBy(xpath = "/html/body/div/div[2]/div[2]/div/div[1]/div[3]/div")
	WebElement ProductsHeader;

	@FindBy(xpath = "/html/body/div/div[2]/div[2]/div/div[2]/div/div[1]/div[3]/button")
	WebElement AadToCart;

	@FindBy(xpath = "/html/body/div/div[2]/div[2]/div/div[2]/div/div[2]/div[3]/button")
	WebElement AadToCart1;
	
	@FindBy(xpath = "/html/body/div/div[2]/div[2]/div/div[2]/div/div[5]/div[3]/button")
	WebElement AadToCart2;
	

	@FindBy(xpath = "/html/body/div/div[2]/div[1]/div[2]/a")
	WebElement CartButton;

	public ProductPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);

	}

	public String GetProductsText() {
		return ProductsHeader.getText();
	}

	public void ClickOnAadToCart() {
		AadToCart.click();
	}

	public void ClickOnAadToCart1() {
		AadToCart1.click();
	}

	public void ClickOnAadToCart2() {
		AadToCart2.click();
	}
	
	
	public void ClickOnCartButton() {
		CartButton.click();
	}
}
