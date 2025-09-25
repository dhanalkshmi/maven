package com.test.DemoMaven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.test.reusableclass.ReusableClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumAddedJar extends ReusableClass{
public static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		//WebDriverManager.chromedriver().setup();
		WebDriverManager.firefoxdriver().setup();
		FirefoxOptions opt=new FirefoxOptions();
		opt.addArguments("--start-maximized");
		opt.addArguments("--private");
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-popup-blocking");
		//opt.addArguments("--headless");
	   // WebDriver driver = new FirefoxDriver(opt);
		//driver.get("https://www.facebook.com/");
//		String title = driver.getTitle();
//		System.out.println(title);
		driver = browserSetup("chrome");
		openUrl("https://www.facebook.com/");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("Helo");
	}
}
