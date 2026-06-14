package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationassignment {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("---start-maximized");

		//I want to launch a browser
		WebDriver driver = new ChromeDriver(chromeoptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		
		//visit redbus.in
		driver.get("https://www.redbus.in");
		
		Thread.sleep(5000);
		
		By sourceInputLoactor=By.xpath("//div[contains(@class,'inputAndSwapWrapper')]");
		//By destInputLoactor=By.xpath("//div[contains(@class,'inputAndSwapWrapper')]//following-sibling::div[contains(@class,'srcDestWrapper')]");
		WebElement sourceButton = driver.findElement(sourceInputLoactor);
		Thread.sleep(5000);
		sourceButton.click();
		
		Thread.sleep(5000);
		//to enter source city 
		/*By srcInputLocator=By.xpath("//input[@id='srcinput']");
		WebElement srcInput=driver.findElement(srcInputLocator);
		srcInput.sendKeys("Mumbai"); */
		//to select city from auto suggestion box
	//jay	By searchSuggestionSectionLocator=By.xpath("//div[contains(@class,'commonSuggestionWrapper')]");
	//jay	wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSectionLocator));
		WebElement searchInputBox=driver.switchTo().activeElement();//give me that input textbox 
		searchInputBox.sendKeys("Mumbai");
		Thread.sleep(7000);
		
		//take list
		
		By searchLocatoreCategory=By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement>searchList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchLocatoreCategory, 1));
		System.out.println(searchList.size());
		
		WebElement locationSearchResult=searchList.get(0);
		//chaining of webelement
		By locationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");// it focuses  on specific area
		List<WebElement>locationList = locationSearchResult.findElements(locationNameLocator);
		System.out.println(locationList.size());
		
		for(WebElement location:locationList) {
			String lname = location.getText();
			
			if(lname.equalsIgnoreCase("Mumbai")) {
				location.click();
				break;
			}
		}
		
		// focus on TO section
		
		WebElement toTextBox = driver.switchTo().activeElement();
		
		toTextBox.sendKeys("Pune");
		
		By toSearchLocatoreCategory=By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement>toSearchList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(toSearchLocatoreCategory, 1));
		
		WebElement toLocationSearchResult=toSearchList.get(0);
		//chaining of webelement
		By toLocationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");// it focuses  on specific area
		
		List<WebElement>toLocationList = toLocationSearchResult.findElements(toLocationNameLocator);
		for(WebElement toLocation:toLocationList) {
			 
			System.out.println(toLocation.getText());
			
			if(toLocation.getText().equalsIgnoreCase("Pune")) {
				toLocation.click();
				break;
			}
		}
		
		//driver.close();
		
	}

}
