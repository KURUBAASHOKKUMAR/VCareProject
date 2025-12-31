package com.crm.Vcare.GanaricLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
/*
 * 
 */
public class SeleniumUtility {
	/**
	 * this method is used for maximize the browser.
	 * 
	 * @param driver
	 */
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
/**
 * this  implicityWait() is used for the waiting until the  application get's opened.
 * this method is only work for findelement() and findelements().   
 * @param driver
 */
	public void implicityWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	/**
	 * this method is used for 
	 * @param driver
	 * @param u
	 */
	public void NavigateToApp(WebDriver driver, String u) {
		driver.get(u);
		
	}
/**
 * 
 * @param driver
 * @param element
 */
	public void MouseHover(WebDriver driver, WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element).perform();
	}
	/**
	 * 
	 * @param driver
	 */
	public void closedBroswer(WebDriver driver) {
		driver.quit();
	}
	/**
	 * 
	 * @param address
	 * @param text
	 */
	public void SelectByVisibleText(WebElement address, String text) {
		Select s= new Select(address);
		s.selectByVisibleText(text);
	}
	/**
	 * 
	 * @param address
	 * @param indexing
	 */
	public void SelectByindexing(WebElement address, int indexing) {
		Select s= new Select(address);
		s.deselectByIndex(indexing);
	}
	
	
}
