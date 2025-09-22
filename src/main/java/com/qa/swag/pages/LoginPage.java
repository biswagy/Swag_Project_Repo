package com.qa.swag.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.swag.base.TestBase;

public class LoginPage extends TestBase {
	
	@FindBy(id="user-name")
	private WebElement usernameTextBox;
	
	@FindBy(id="password")
	private WebElement passwordTextBox;
	
	@FindBy(id="login-button")
	private WebElement loginBtn;
	
	By errorMessage = By.cssSelector("h3[data-test='error']");
	
	
	public LoginPage(){
		PageFactory.initElements(driver, this);
	}
	
	
	public ProductPage login(String username, String password) {
	    usernameTextBox.sendKeys(username);
	    passwordTextBox.sendKeys(password);
	    loginBtn.click();
	    return new ProductPage();
	}
	
	public boolean isLoginButtonVisible() {
	    try {
	        return loginBtn.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public boolean isErrorMessageDisplayed() {
        try {
            WebElement error = driver.findElement(errorMessage);
            return error.isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }


}
