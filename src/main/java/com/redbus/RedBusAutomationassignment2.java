package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationassignment2 {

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
		selectLocation(driver, wait, "Mumbai"); // from 
		selectLocation(driver, wait, "Pune"); //To
		
		By searchButtonLocator = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();
		
		 By primoButtonLocator=By.xpath("//div[contains(text(),'Primo')]");
		 WebElement primoButton=wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		 primoButton.click();
		 
		 Thread.sleep(4000);
		 
		 By eveningButtonLocator = By.xpath("//div[contains(text(),'18:00-24:00')]");
		 WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		 eveningButton.click();
		 
		 By subTitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
		 WebElement subTitle = null;
		 
		 if (wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses"))) {
		 
			 subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		 }
		 System.out.println(subTitle.getText());
		 
		 
		 By tupleWraperLocator=By.xpath("//li[contains(@class,'tupleWrapper')]");
		 By busesNameLocator = By.xpath(".//div[contains(@class,'travelsName')]");
		 //List<WebElement>rowList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWraperLocator));
//		 System.out.println(rowList.size());
//		 
//		 for(WebElement row : rowList) {
//			 System.out.println(row.findElement(busesNameLocator).getText());
//			 }
//		 
//		 rowList.get(rowList.size()-1);//last bus 
//		 //how to scroll in selenium
		 
		 JavascriptExecutor js = (JavascriptExecutor)driver;
//		 js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size()-3));
//		 List<WebElement>newrowList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tupleWraperLocator, rowList.size()));
//		 System.out.println(newrowList.size());
//		 
		 
		 while(true) {//lazy loading
			 
			 List<WebElement>rowList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWraperLocator));
			 List<WebElement>endOfList = driver.findElements(By.xpath("//span[contains(text(),'End of list')]"));
			 
			 if(!endOfList.isEmpty()) {
				 break;
			 }
			 
			 js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size()-3));
			 
		 }
		 
		 List<WebElement>rowList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWraperLocator));
		 for(WebElement row:rowList) {
			 String busName = row.findElement(busesNameLocator).getText();
			 System.out.println(busName);
		 }
		 
		 System.out.println("Total number of buses after primo and evening filter "+rowList.size());
		 
		 
	}

	private static void selectLocation(WebDriver driver, WebDriverWait wait, String locationData) throws InterruptedException {
		WebElement searchInputBox=driver.switchTo().activeElement();//give me that input textbox 
		searchInputBox.sendKeys(locationData);
		Thread.sleep(7000);
		
		//take list
		
		By searchLocatoreCategory=By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement>searchList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchLocatoreCategory, 1));
		System.out.println("Search list size: "+searchList.size());
		
		WebElement locationSearchResult=searchList.get(0);
		//chaining of webelement
		By locationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");// it focuses  on specific area
		List<WebElement>locationList = locationSearchResult.findElements(locationNameLocator);
		System.out.println("Location list size: "+locationList.size());
		
		for(WebElement location:locationList) {
			String lname = location.getText();
			
			if(lname.equalsIgnoreCase(locationData)) {
				location.click();
				break;
			}
		}
	}

}
