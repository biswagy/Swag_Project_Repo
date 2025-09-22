package com.qa.swag.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.swag.base.TestBase;
import com.qa.swag.pages.CheckoutPage;
import com.qa.swag.pages.LoginPage;
import com.qa.swag.pages.ProductPage;

public class LoginPageTest extends TestBase {
	
	LoginPage loginPage;
	CheckoutPage homePage;
	ProductPage productPage;
    
    public LoginPageTest() {
        super();
    }
    
    @BeforeMethod
    public void setup() throws InterruptedException {
    	initializeDriver();
        loginPage = new LoginPage();
    }
    
    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"locked_out_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            {"performance_glitch_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "userData", priority = 0)
    public void loginWithMultipleUsers(String username, String password) throws InterruptedException {
        productPage = loginPage.login(username, password);
        
        if (username.equals("locked_out_user")) {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not displayed for locked_out_user");
        } else {
            Assert.assertTrue(productPage.isSwagLabsLogoDisplayed(), "Login failed for user: " + username);
            
            CheckoutPage checkoutPage = new CheckoutPage();
            checkoutPage.logout();
            loginPage = new LoginPage();
        }
    }
    
    @Test(priority = 1)
    public void verifyLogoutApplication() {
        // Step 1: Login
        productPage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        Assert.assertTrue(productPage.isSwagLabsLogoDisplayed(), "Login failed - Product page not loaded");

        // Step 2: Logout
        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.logout();

        // Step 3: Verify back on login screen
        loginPage = new LoginPage(); 
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Logout failed - Login button not visible");
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


}
