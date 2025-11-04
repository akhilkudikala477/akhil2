package com.swaglabs.tests;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver;
	public WebDriver GetChromeDriver() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		return driver;
	}
	public WebDriver GetFireFoxDriver() {
		WebDriverManager.firefoxdriver().setup();
		
		driver = new FirefoxDriver();
		return driver;
	}
	
	public WebDriver GetIEDriver() {
		WebDriverManager.edgedriver().setup();

        // Set IE options
		EdgeOptions options = new EdgeOptions();
		options.setCapability("se:ieOptions", new InternetExplorerOptions());
		options.setCapability("ms:edgeOptions", Map.of("ieMode", true));

		WebDriver driver = new EdgeDriver(options);

        // Create IE Driver instance
		return driver;
	}
}
