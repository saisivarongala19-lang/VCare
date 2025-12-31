package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.wecare.genericlibrary.SeleniumUtility;

public class HomePage {
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminicon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Organizations")
	private WebElement orgelement;
	
	@FindBy(linkText = "Contacts")
	private WebElement contelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opporelement;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getAdminicon() {
		return adminicon;
	}

	public WebElement getSignout() {
		return signout;
	}
	

	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContelement() {
		return contelement;
	}

	public WebElement getOpporelement() {
		return opporelement;
	}

	//business logic
	public void logout(WebDriver driver) {
		HomePage h=new HomePage(driver);
		WebElement element = h.getAdminicon();
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.mousehover(driver, element);
		h.getSignout().click();
	}

}