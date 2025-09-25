package com.test.ppom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.test.pom.AddToCartPage;
import com.test.pom.ContinueShopingPage;
import com.test.pom.SearchPage;

public class PomManage {
	public static WebDriver driver;
	private PomManage()
	{
		
	}

	public PomManage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	public AddToCartPage getCartPage() {
		// TODO Auto-generated method stub
		AddToCartPage a = new AddToCartPage(driver);
		return a;
	}
	public ContinueShopingPage getContShopPage() {
		// TODO Auto-generated method stub
		ContinueShopingPage c = new ContinueShopingPage(driver);
		return c;
	}
	public SearchPage getSearchPage() {
		// TODO Auto-generated method stub
		SearchPage s = new SearchPage(driver);
		return s;
	}
}
