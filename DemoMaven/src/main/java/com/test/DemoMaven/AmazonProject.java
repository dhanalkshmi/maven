package com.test.DemoMaven;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.test.property.PropertyFileHelper;
import com.test.property.PropertyFileReader;
import com.test.reusableclass.AmazonReusableClass;

public class AmazonProject extends AmazonReusableClass {

	public static void main(String[] args) {
		try {
		// TODO Auto-generated method stub
		//PropertyFileReader pr=new PropertyFileReader();
		browserLaunch(PropertyFileHelper.getPropertyFileReader().getBrowser());
		//browserLaunch("chrome");
		urlLaunch("https://www.amazon.com/");
		maxWindow();
		WebElement conShop = driver.findElement(By.xpath("//button[@alt='Continue shopping']"));
		waitSetting(10,conShop);
	    waitSetting2(10,By.xpath("//input[@data-action-type='DISMISS']"));
		WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
		sendValue(ele, "Poori maker");
		roboInit();
		pressDown();
		pressEnter();
		waitSetting3(10,By.cssSelector("div[data-component-type='s-search-result']"));
		firstElement(By.xpath("//img[@class='s-image']/ancestor::a"));
		switchToLatestWindow();
		clickAddToCart(10,By.id("add-to-cart-button"));
		WebElement ele2=driver.findElement(By.id("nav-cart"));
		openCart(ele2);
		WebElement ele3= driver.findElement(By.cssSelector("[data-action='a-stepper-decrement']"));
		decreaseQuantity(ele3);
	}
	
	catch(IOException e)
	{
		e.printStackTrace();
	}

}

}
