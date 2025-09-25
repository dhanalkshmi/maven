package com.test.reusableclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonReusableClass {
	public static WebDriver driver;
	public static Robot robot;

	public static WebDriver browserLaunch(String browser) {
		// TODO Auto-generated method stub
		if (browser.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		return driver;
	}

	public static void waitSetting(int sec, WebElement ele) {

		try {
			WebDriverWait wait = new WebDriverWait(driver, sec);
			WebElement continueShop = wait.until(ExpectedConditions.elementToBeClickable(ele));
			continueShop.click();
		} catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub

	}

	public static void waitSetting2(int sec, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, sec);

		try {

			WebElement dismiss = wait.until(ExpectedConditions.elementToBeClickable(locator));
			dismiss.click();
		} catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub

	}

	public static void waitSetting3(int sec, By locator) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, sec);
			WebElement search = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
			search.click();
		} catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub

	}
	public static void switchToLatestWindow() {
	    try {
	        Set<String> windowHandles = driver.getWindowHandles();
	        for (String handle : windowHandles) {
	            driver.switchTo().window(handle);
	        }
	        System.out.println("Switched to latest window");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public static void clickAddToCart(int sec,By locator) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver,sec);
	        WebElement addToCartButton = wait.until(
	                ExpectedConditions.elementToBeClickable(locator));
	        addToCartButton.click();
	        System.out.println("Clicked Add to Cart button");
	    } catch (Exception e) {
	        System.out.println("Add to Cart button not found");
	    }
	}
	
	public static void openCart(WebElement ele) {
	    try {
	        ele.click();
	        System.out.println("Opened Cart");
	    } catch (Exception e) {
	        System.out.println("Cart not found");
	    }
	}

	public static void firstElement(By locator) {
		// TODO Auto-generated method stub
		try {
			List<WebElement> results = driver.findElements(locator);
			if (!results.isEmpty()) {
				results.get(1).click();
			} else {
				System.out.println("No search results found.");
				return;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void decreaseQuantity(WebElement ele) {
	    try {
	      ele.click();
	        System.out.println("Decreased quantity");
	    } catch (Exception e) {
	        System.out.println("Quantity decrement button not found");
	    }
	}
	public static void sendValue(WebElement ele, String value1) {
		// TODO Auto-generated method stub
		ele.sendKeys(value1);

	}

	public static void urlLaunch(String url) {
		// TODO Auto-generated method stub
		driver.get(url);

	}

	public static void roboInit() {
		// TODO Auto-generated method stub
		try {
			robot = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	public static void pressDown() {
		// TODO Auto-generated method stub
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
	}

	public static void pressEnter() {
		// TODO Auto-generated method stub
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void maxWindow() {
		driver.manage().window().maximize();
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
