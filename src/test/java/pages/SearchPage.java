package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;

public class SearchPage {
	WebDriver driver;
	public SearchPage(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(xpath="//span[text()='Add to Cart']")
	WebElement addToCart;
	@FindBy(xpath="//a[@title='Shopping Cart']")
	WebElement shoppingCart;
	public void addProductToCart() {
		addToCart.click();
	}
	public void openCart() {
		shoppingCart.click();
	}

}
