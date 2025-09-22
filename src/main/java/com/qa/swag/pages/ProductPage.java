package com.qa.swag.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.swag.base.TestBase;

public class ProductPage extends TestBase {
	
	@FindBy(css=".app_logo")
	private WebElement swagLabsLogo;	
	
	public ProductPage(){
		PageFactory.initElements(driver, this);
	}
	
	
	public boolean isSwagLabsLogoDisplayed() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        wait.until(ExpectedConditions.visibilityOf(swagLabsLogo));
	        return swagLabsLogo.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}


}
