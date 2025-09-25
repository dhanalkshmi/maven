package com.test.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContinueShopingPage {
	public static WebDriver driver;

	public ContinueShopingPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@alt='Continue shopping']")
	private WebElement continueShop;

	// dismiss element

	public WebElement getDisMiss() {
		return disMiss;
	}

	@FindBy(xpath = "//input[@data-action-type='DISMISS']")
	private WebElement disMiss;

	public WebElement getContinueShop() {
		return continueShop;
	}

}
