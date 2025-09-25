package com.test.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {
	public static WebDriver driver;

	public AddToCartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="add-to-cart-button")
	private WebElement addToCart;
	
	public WebElement getAddToCart() {
		return addToCart;
	}

	public WebElement getNavigateToCart() {
		return navigateToCart;
	}

	public WebElement getDeleteFromCart() {
		return deleteFromCart;
	}
	@FindBy(id="nav-cart")
	private WebElement navigateToCart;
	
	@FindBy(css ="[data-action='a-stepper-decrement']")
	private WebElement deleteFromCart;

}
