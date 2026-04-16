package part02.com.saucedemo.tests.login;

import org.testng.annotations.Test;

import part02.com.saucedemo.base.BaseTest;

public class LoginTests extends BaseTest {

    @Test
    public void testLoginErrorMessage(){
        loginPage.setUsername("standard_user");
        loginPage.setPassword("exyel4747");
        loginPage.clickLoginButton();
    }
}
