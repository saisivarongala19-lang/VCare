package objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//declaration
	@FindBy(name = "user_name")
	private WebElement untbx;

	@FindBy(xpath = "//div[text()='Password']")
	private WebElement pwtxt;

	@FindBy(name = "user_password")
	private WebElement pwtbx;

	@FindBy(id = "submitButton")
	private WebElement lgnbtn; 
	
	//Initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilisation
	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLgnbtn() {
		return lgnbtn;
	}
	
	//Business login
	public void loginToWeCare(WebDriver driver, String un, String pw) {
		LoginPage l=new LoginPage(driver);
		l.getUntbx().sendKeys(un);
		l.getPwtbx().sendKeys(pw);
		l.getLgnbtn().click();
	}

	public void loginToWeCare1(WebDriver driver, String un, String pw) {
		// TODO Auto-generated method stub
		
	}

}



















/*

@FindBy(xpath = "//img[@alt='logo']")
private WebElement logo;

@FindBy(linkText = "vtiger")
private WebElement vtlink;

@FindBy(xpath = "//div[text()='User Name']")
private WebElement untxt;

@FindBy(name = "user_name")
private WebElement untbx;

@FindBy(xpath = "//div[text()='Password']")
private WebElement pwtxt;

@FindBy(name = "user_password")
private WebElement pwtbx;

@FindBy(id = "submitButton")
private WebElement lgnbtn; //type is submit btn

@FindBy(xpath = "//img[@alt='Outlook Plugin']")
private WebElement plugin;

@FindBy(xpath = "//img[@alt='Exchange Connector']")
private WebElement conn;

@FindBy(xpath = "//img[@alt='vtiger iPhone Application'][1]")
private WebElement scn1;

@FindBy(xpath = "//img[@alt='vtiger iPhone Application'][2]")
private WebElement scn1b;

@FindBy(xpath = "//img[@alt='vtiger Android Application'][1]")
private WebElement scn2;

@FindBy(xpath = "//img[@alt='vtiger Android Application'][2]")
private WebElement scn2b;

@FindBy(xpath = "//td[contains(text(),'Connect with us')]")
private WebElement connect;

@FindBy(xpath = "//img[@alt='Facebook']")
private WebElement fb;

@FindBy(xpath = "//img[@alt='Twitter']")
private WebElement tw;

@FindBy(xpath = "//img[@alt='Linkedin']")
private WebElement lk;

@FindBy(xpath = "//img[@alt='Videos']")
private WebElement yt;

@FindBy(xpath = "//img[@alt='Manuals']")
private WebElement mn;

@FindBy(xpath = "//img[@alt='Forums']")
private WebElement fm;

@FindBy(xpath = "//img[@alt='Blogs']")
private WebElement blg;

@FindBy(xpath = "//div[@class='poweredBy']")
private WebElement power;

@FindBy(linkText = "Read License")
private WebElement lice;

@FindBy(linkText = "Privacy Policy")
private WebElement policy;

@FindBy(xpath = "//td[contains(text(),'Get more out')]")
private WebElement adv;

//initialisation
public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getLogo() {
	return logo;
}

public WebElement getVtlink() {
	return vtlink;
}

public WebElement getUntxt() {
	return untxt;
}

public WebElement getUntbx() {
	return untbx;
}

public WebElement getPwtxt() {
	return pwtxt;
}

public WebElement getPwtbx() {
	return pwtbx;
}

public WebElement getLgnbtn() {
	return lgnbtn;
}

public WebElement getPlugin() {
	return plugin;
}

public WebElement getConn() {
	return conn;
}

public WebElement getScn1() {
	return scn1;
}

public WebElement getScn1b() {
	return scn1b;
}

public WebElement getScn2() {
	return scn2;
}

public WebElement getScn2b() {
	return scn2b;
}

public WebElement getConnect() {
	return connect;
}

public WebElement getFb() {
	return fb;
}

public WebElement getTw() {
	return tw;
}

public WebElement getLk() {
	return lk;
}

public WebElement getYt() {
	return yt;
}

public WebElement getMn() {
	return mn;
}

public WebElement getFm() {
	return fm;
}

public WebElement getBlg() {
	return blg;
}

public WebElement getPower() {
	return power;
}

public WebElement getLice() {
	return lice;
}

public WebElement getPolicy() {
	return policy;
}

public WebElement getAdv() {
	return adv;
}


*/