package com.Bass_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Class {

	public static WebDriver driver;
	static WebDriverWait wait;

	public static WebDriver browserLaunch() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://d3qzibdl86czb.cloudfront.net/");

		return driver;
	}

	public static void browserlaunch() {
		driver.get("https://d3qzibdl86czb.cloudfront.net/login");

	}

	public static void maximize() {
		driver.manage().window().maximize();
	}

	// --------------------------------------------------------------------------------------------------------------

	public static void quit() {
		driver.quit();
	}

	// --------------------------------------------------------------------------------------------------------------

	// navigate back

	public static void back() {
		driver.navigate().back();
	}

	// --------------------------------------------------------------------------------------------------------------

	// click
	public static void click(WebElement element) {
		element.click();

	}

	// --------------------------------------------------------------------------------------------------------------

	public void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	// --------------------------------------------------------------------------------------------------------------

	// Send Keys
	public static void sendKey(WebElement element, String value) {
		element.clear();
		element.sendKeys(value);
	}
	public static void sendKey(WebElement element, int i) {
		element.clear();
		element.sendKeys();
	}
	// --------------------------------------------------------------------------------------------------------------

	// GetText
	public static void getText(WebElement element) {
		String text = element.getText();
		System.out.println(text);

	}

	// --------------------------------------------------------------------------------------------------------------

	// isDisplayed
	public static boolean isDisplayed(WebElement element) {
		return element.isDisplayed();
	}

	// --------------------------------------------------------------------------------------------------------------

	// singleSelectDropdown VisibleText
	public static void singleSelectDropdown(WebElement element, String option) {
		Select Select = new Select(element);
		Select.selectByVisibleText(option);
	}

	// singleSelectDropdown ByValue
	public static void singleSelectDropdownValue(WebElement element, String option) {
		Select Select = new Select(element);
		Select.selectByValue(option);
	}

	// --------------------------------------------------------------------------------------------------------------

	// List of elements count SIZE
	public int getElementCount(List<WebElement> elements) {
		return elements.size();
	}

	// --------------------------------------------------------------------------------------------------------------

	// scroll
	public static void scroll(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", element);

	}

	// --------------------------------------------------------------------------------------------------------------

	// Mouse Move
	public static void moveToElement(WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();

	}

	// --------------------------------------------------------------------------------------------------------------

	// Validation Pop-up which will not in DOM (this symbol will come !) Warning
	// message pop up

	public String getValidationMessage(WebElement element) {
		return element.getAttribute("validationMessage");
	}

	// --------------------------------------------------------------------------------------------------------------

	// Explicitly Wait
	public static WebElement visibilityOfElementLocated(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	// Single calendar
	public static void Jscalandar(WebDriver driver, int i, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='" + i + "'", element);
		}
	//EXP Wait------------------------------------------------------------------------------------------------------
	public void ExpWait(WebElement element) {
		 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOf(element));
		}
}

