package com.fast.Automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class fastAutomation {

	public static void main(String[] args) {
		
		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeoptions);
		driver.get("https://fast.com/");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
         By speedValueLocator = By.id("speed-value");
		
		By speedUnitLocator = By.id("speed-units");
		String classname;
		while(true) {	
		WebElement speedValueElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedValueLocator));
		WebElement speedUnitElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedUnitLocator));
		
		System.out.println(speedValueElement.getText() + " " +  speedUnitElement.getText());
	
		classname = speedValueElement.getAttribute("class");
		
		if(classname!= null && classname.contains("succeeded")) {
			break;
		}
		}
		
		WebElement speedValueElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedValueLocator));
		WebElement speedUnitElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedUnitLocator));
		  System.out.println("-----final speed is -----");
		System.out.println(speedValueElement.getText() + " " +  speedUnitElement.getText());
	}

}
