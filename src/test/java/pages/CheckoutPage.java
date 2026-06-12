package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.JavascriptExecutor;
public class CheckoutPage {
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		this.driver =driver;
	}
	@FindBy(id="button-payment-address")
	WebElement paymentAddressContinue;
	@FindBy(id="button-shipping-address")
	WebElement shippingAddressContinue;
	@FindBy(id="button-shipping-method")
	WebElement shippingMethodContinue;
	@FindBy(name="agree")
	WebElement termsConditions;
	@FindBy(id="button-payment-method")
	WebElement paymentMethodContinue;
	@FindBy(id="button-confirm")
	WebElement confirmOrder;
	public void completeCheckout() {
		try {
		paymentAddressContinue.click();
		
		shippingAddressContinue.click();
		shippingMethodContinue.click();
		((JavascriptExecutor)driver).executeScript("arguments[0].click();",termsConditions);
		paymentMethodContinue.click();
		confirmOrder.click();
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	}
}
