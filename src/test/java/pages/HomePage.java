package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(name="search")
	WebElement searchBox;
	@FindBy(xpath="//button[contains(@class,'btn-default')]")
	WebElement searchButton;
	public void searchProduct(String product) {
		searchBox.clear();
		searchBox.sendKeys(product);
		searchButton.click();
	}

}
