package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;

public class OrderSuccessPage {
	WebDriver driver;
	public OrderSuccessPage(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(xpath="//h1")
	WebElement successMessage;
	public String getSuccessMessage() {
		return successMessage.getText();
	}
	public boolean isOrderPlaced() {
		return successMessage.getText().contains("Order Placed");
	}

}
