package com.test.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.test.ppom.PomManage;
import com.test.reusableclass.AmazonReusableClass;

public class AmazonProjectPomModel extends AmazonReusableClass{
public static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver=browserLaunch("chrome");
		urlLaunch("https://www.amazon.com/");
		maxWindow();
		PomManage p=new PomManage(driver);
//		ContinueShopingPage c=new ContinueShopingPage(driver);
//		SearchPage s=new SearchPage(driver);
		WebElement conShop = p.getContShopPage().getContinueShop();
		//WebElement conShop = c.getContinueShop();
		//WebElement conShop = driver.findElement(By.xpath("//button[@alt='Continue shopping']"));
		waitSetting(10,conShop);
	    waitSetting2(10,By.xpath("//input[@data-action-type='DISMISS']"));
		//WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
	     sendValue(p.getSearchPage().getSearchBox(), "Poori maker");
	     //sendValue(s.getSearchBox(), "Poori maker");
		roboInit();
		pressDown();
		pressEnter();
		waitSetting3(10,By.cssSelector("div[data-component-type='s-search-result']"));
		firstElement(By.xpath("//img[@class='s-image']/ancestor::a"));
		switchToLatestWindow();
		clickAddToCart(10,By.id("add-to-cart-button"));
		WebElement ele2=p.getCartPage().getNavigateToCart();
		//WebElement ele2=driver.findElement(By.id("nav-cart"));
		openCart(ele2);
		WebElement ele3= p.getCartPage().getDeleteFromCart();
		//WebElement ele3= driver.findElement(By.cssSelector("[data-action='a-stepper-decrement']"));
		decreaseQuantity(ele3);

	}

}
