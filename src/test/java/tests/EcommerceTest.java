package tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import base.BaseTest;import pages.LoginPage;
import pages.SearchPage;
import pages.CartPage;
import pages.HomePage;
import pages.OrderSuccessPage;
import pages.CheckoutPage;
public class EcommerceTest extends BaseTest{
  @Test
  public void completeOrderFlow() {
	  LoginPage login= new LoginPage(driver);
	  HomePage home = new HomePage(driver);
	  home.searchProduct("iPhone");
	  SearchPage search = new SearchPage(driver);
	  search.addProductToCart();
	  search.openCart();
	  CartPage cart = new CartPage(driver);
	  cart.checkout();
	  CheckoutPage checkout = new CheckoutPage(driver);
	  checkout.completeCheckout();
	  OrderSuccessPage success= new OrderSuccessPage(driver);
	  Assert.assertTrue(success.isOrderPlaced(),"Order placement failed");
  }
}
