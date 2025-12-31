package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationPage {

	//declaration
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(name = "industry")
	private WebElement industrydrop;
	
	@FindBy(id = "phone")
	private WebElement phoneno;
	
	@FindBy(id = "email1")
	private WebElement emailid;
	
	@FindBy(name = "bill_street")
	private WebElement billadd;
	
	@FindBy(name = "ship_street")
	private WebElement shipadd;
	
	@FindBy(id = "bill_city")
	private WebElement billcity;
	
	@FindBy(id = "ship_city")
	private WebElement shipcity;
	
	@FindBy(id = "bill_state")
	private WebElement billstate;
	
	@FindBy(id = "ship_state")
	private WebElement shipstate;
	
	@FindBy(id = "bill_country")
	private WebElement billcountry;
	
	@FindBy(id = "ship_country")
	private WebElement shipcountry;
	
	@FindBy(name = "description")
	private WebElement description;
	
	@FindBy(xpath = "//input[@value='  Save  ']")
	private WebElement savebtn;
	
	@FindBy(xpath = "//input[@value='  Cancel  ']")
	private WebElement cancelbtn;
	
	//Initialization
	public OrganisationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilisation
	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getIndustrydrop() {
		return industrydrop;
	}

	public WebElement getPhoneno() {
		return phoneno;
	}

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getBilladd() {
		return billadd;
	}

	public WebElement getShipadd() {
		return shipadd;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShipcity() {
		return shipcity;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	
	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}

	public WebElement getPlusicon1() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getOrganisationHeaderText() {
		// TODO Auto-generated method stub
		return null;
	}

	public void selectByVisibleText(WebElement industryDropdown, String industryType) {
		// TODO Auto-generated method stub
		
	}
	
	
}