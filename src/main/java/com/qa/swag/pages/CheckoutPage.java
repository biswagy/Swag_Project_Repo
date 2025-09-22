package com.qa.swag.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.swag.base.TestBase;

public class CheckoutPage extends TestBase {
	
	@FindBy(xpath="//button[text()='Open Menu']")
	private WebElement openMenuBtn;
	
	@FindBy(id="logout_sidebar_link")
	private WebElement logoutButton;
	
	
	public CheckoutPage(){
		PageFactory.initElements(driver, this);
	}
	
	
	public void logout() {
		openMenuBtn.click();
		logoutButton.click();
	}

}
