package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.WebElement;
public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(linkText="My Account")
	WebElement myAccount;
	@FindBy(linkText="Login")
	WebElement loginLink;
	@FindBy(id="input-email")
	WebElement email;
	@FindBy(id="password")
	WebElement password;
	@FindBy(xpath="//input[@value='Login]")
	WebElement loginBtn;
	public void login(String user,String pass) {
		myAccount.click();
		loginLink.click();
		email.sendKeys(user);
		password.sendKeys(pass);
		loginBtn.click();
	}
	

}
