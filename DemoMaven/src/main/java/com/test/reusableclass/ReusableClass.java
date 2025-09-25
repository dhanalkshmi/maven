package com.test.reusableclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReusableClass {
	public static WebDriver driver;

	public static WebDriver browserSetup(String drive) {
		// TODO Auto-generated method stub
		if (drive.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		return driver;
	}

	public static void openUrl(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
