package com.test.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	public static WebDriver driver;

	public SearchPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "twotabsearchtextbox")
	private WebElement searchBox;
	
	@FindBy(xpath="//img[@class='s-image']/ancestor::a")
	private WebElement firstSearch;

	public WebElement getFirstSearch() {
		return firstSearch;
	}

	public WebElement getSearchBox() {
		return searchBox;
	}

}
