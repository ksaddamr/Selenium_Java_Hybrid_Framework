
package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pages.LoginPage;
import com.automation.dataproviders.LoginDataProvider;

public class LoginDataDrivenTest extends BaseClass {


@Test(dataProvider = "loginData",
      dataProviderClass = LoginDataProvider.class)

public void verifyLoginWithMultipleData(
        String username,
        String password,
        String expectedResult) {

    LoginPage loginPage = new LoginPage(driver);

    loginPage.login(username, password);

    if (expectedResult.equalsIgnoreCase("Success")) {

        loginPage.waitForProductsPage();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"),
            "Login should be successful!"
        );

    } else {

        loginPage.waitForLoginError();

        String actualError = loginPage.getLoginErrorMessage();

        if (expectedResult.equalsIgnoreCase("LockedOut")) {

            Assert.assertTrue(
                actualError.contains("locked out"),
                "Expected locked out error!"
            );

        } else if (expectedResult.equalsIgnoreCase("Failure")) {

            Assert.assertTrue(
                actualError.contains("Username and password do not match"),
                "Expected invalid credentials error!"
            );
        }
    }

    System.out.println("Username: " + username);
    System.out.println("Expected Result: " + expectedResult);
    System.out.println("Test Passed!");
}

}
