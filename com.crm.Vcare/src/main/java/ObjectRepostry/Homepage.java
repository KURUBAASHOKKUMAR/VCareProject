package ObjectRepostry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Vcare.GanaricLibrary.SeleniumUtility;

public class Homepage {
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminIcon;

	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;

	@FindBy(linkText = "Organizations")
	private WebElement orgelement;

	@FindBy(linkText = "contacts")
	private WebElement contactelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opporunitieselement;

	public WebElement getAdminIcon() {
		return adminIcon;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContactelement() {
		return contactelement;
	}

	public WebElement getOpporunitieselement() {
		return opporunitieselement;
	}
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//bussiness logic 
	public void logout(WebDriver driver) {
		Homepage hp= new Homepage(driver);
		WebElement element= hp.getAdminIcon();
		SeleniumUtility sutil = new SeleniumUtility();
		sutil.MouseHover(driver, element);
		hp.getSignoutlink().click();
	}

}
