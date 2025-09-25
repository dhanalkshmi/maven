package com.runner;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.test.DemoMaven.AmazonProject;
import com.test.pom.AmazonProjectPomModel;
import com.test.property.PropertyFileHelper;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\main\\java\\com\\test\\feature\\amazon.feature", glue = "com.stepdef", monochrome = true,
plugin= {"html:Reports/amazon.html","pretty","json:Reports/amazon.json","junit:Reports/amazon.xml"})
public class AmazonRunner extends AmazonProjectPomModel {
	
	public static WebDriver driver;

	@BeforeClass
	public static void setUp() throws IOException {
		// TODO Auto-generated method stub
		driver = browserLaunch(PropertyFileHelper.getPropertyFileReader().getBrowser());
	}

	@AfterClass
	public static void tearDown() {
		// TODO Auto-generated method stub
		driver.close();
	}
}
