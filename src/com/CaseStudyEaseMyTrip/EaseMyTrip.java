package com.CaseStudyEaseMyTrip;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.testng.annotations.Test;

import com.Utilites.Helper;

public class EaseMyTrip {
	public WebDriver driver;
	int total =0;
	
	@Test
	public void DropdownAndRadioButtons() throws InterruptedException {
		driver=Helper.startBrowser("FF");
		driver.navigate().to("https://www.easemytrip.com/");
		driver.findElement(By.xpath(" //div[@class='lang_cnt_view']")).click();
		List<WebElement> langList = driver.findElements(By.xpath("//div[@class='lang_slect']//label"));
		int langsize=langList.size();
		System.out.println("Number of RadioButton in Languages section: "+langsize);
		List<WebElement> SpFareList = driver.findElements(By.xpath("//nav[@id='divFamilyFare']//ul//li"));
		int faresize=SpFareList.size();
		System.out.println("Number of RadioButton in Special Fare: "+faresize);

		System.out.println("Total Number of RadioButton on Homepage: "+langsize+faresize);
		driver.quit();	
		}
	
}
	



