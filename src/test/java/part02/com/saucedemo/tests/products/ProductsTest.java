package part02.com.saucedemo.tests.products;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

import com.saucedemo.pages.ProductsPage;

import part02.com.saucedemo.base.BaseTest;

public class ProductsTest extends BaseTest {

    @Test
    public void testProdutsHeaderIsDisplayed(){
        
        ProductsPage productsPage = loginPage.logIntoApplication("standard_user", "secret_sauce");
        
        assertTrue(productsPage.isProductsHeaderDisplayed(), "\n !!!Products Header Is Not Displayed!!! \n");

    }
}
