package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;
public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(linkText="Checkout")
	WebElement checkoutButton;
	public void checkout() {
		checkoutButton.click();
	}

}
