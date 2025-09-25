package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.runner.AmazonRunner;
import com.test.pom.AmazonProjectPomModel;
import com.test.ppom.PomManage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AmazonStepDef extends AmazonProjectPomModel {
	public static WebDriver driver=AmazonRunner.driver;
	PomManage p=new PomManage(driver);
	@Given("I launch the amazon application")
	public void i_launch_the_amazon_application() {
		urlLaunch("https://www.amazon.com/");
		maxWindow();
		WebElement conShop = p.getContShopPage().getContinueShop();
		waitSetting(10,conShop);
	    waitSetting2(10,By.xpath("//input[@data-action-type='DISMISS']"));
	}

	@When("I search for the product")
	public void i_search_for_the_product() {
		 sendValue(p.getSearchPage().getSearchBox(), "Poori maker");
			roboInit();
			pressDown();
			pressEnter();
	}

	@When("I select the first product from the search result")
	public void i_select_the_first_product_from_the_search_result() {
		waitSetting3(10,By.cssSelector("div[data-component-type='s-search-result']"));
		firstElement(By.xpath("//img[@class='s-image']/ancestor::a")); 
	}

	@When("I switch to the product detailed page")
	public void i_switch_to_the_product_detailed_page() {
		switchToLatestWindow();
		
	}

	@When("I click on the Add To cart button")
	public void i_click_on_the_add_to_cart_button() {
		clickAddToCart(10,By.id("add-to-cart-button")); 
	}

	@Then("the product should be added to the cart")
	public void the_product_should_be_added_to_the_cart() {
		WebElement ele2=p.getCartPage().getNavigateToCart();
		openCart(ele2);
	}

}
