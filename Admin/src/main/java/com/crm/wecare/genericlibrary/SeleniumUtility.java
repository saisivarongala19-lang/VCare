package com.crm.wecare.genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	
	public void maximiseBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void navigate(WebDriver driver, String URL) {
		driver.get(URL);
	}
	
	public void mousehover(WebDriver driver,WebElement element) {
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
	}
	
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	//handling single select listbox by visible text
	public void selectByVisibleText(WebElement address,String text) {
		Select s=new Select(address);
		s.selectByVisibleText(text);
	}

	public void implicitWait1(WebDriver driver) {
		// TODO Auto-generated method stub
		
	}

}