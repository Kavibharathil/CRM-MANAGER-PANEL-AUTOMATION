package com.Pom_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_Class {

	WebDriver driver;

	public Pom_Class(WebDriver driver1) {
		this.driver = driver1;
		PageFactory.initElements(driver1, this);
	} 
	@FindBy(xpath = "//input[@placeholder='Enter email']")   
	public WebElement loginEmailBox;
 
	@FindBy(xpath = "(//*[contains(@class,'w-full pl-4 ')])[2]")
	public WebElement loginPasswordBox;

	@FindBy(xpath = "//button[text()='Log In']")
	public WebElement loginButton;
	
	@FindBy(xpath = "//span[normalize-space()='Payments']")  
	public WebElement paymentoption;
	
	@FindBy(xpath = "//input[@placeholder='Search by invoice ID or Customer']")
	public WebElement searchoption;
	
	@FindBy(xpath = "(//div[@class='flex gap-3'])[2]/button")   
	public WebElement iconbutton;
	
	@FindBy(xpath = "//h1[text()='Invoice Details']")
	public WebElement icontext;
	
	@FindBy(xpath = "(//div[@class='flex justify-end mt-5']/button)[1]")
	public WebElement addflowbutton;
	
	@FindBy(xpath = "//input[@name='date']")////button[text()='Cancel'] 
	public WebElement calendar;
	
	@FindBy(xpath = "//input[@name='notes']")
	public WebElement notes;
	
	@FindBy(xpath = "//button[text()='Cancel'] ") //  //select[@class='bg-white/20 w-35 p-2 mt-7 rounded-lg appearance-none']
	public WebElement cancel;
	
	@FindBy(xpath = "//select[contains(@class,'bg-white/20 w-35 p-2 mt-7 rounded-lg appearance-none')]")
	public WebElement dropdown;
	
	@FindBy(xpath = "//option[@class='bg-gray-700'][3]")
	public WebElement dropdown1;
	
	@FindBy(xpath = "//select[contains(@class,'bg-white/20 w-35 p-2 mt-7 rounded-lg appearance-none')]")
	public WebElement allstatus;
	
	@FindBy(xpath = "//option[@value='Partial']")
	public WebElement partial;
	
	@FindBy(xpath = "//option[@value='Paid']")  
	public WebElement paid;
	//
	@FindBy(xpath = "(//div[@class='flex items-center justify-between'])[1]")
	public WebElement opencart;
	
	@FindBy(xpath = "(//div[@class='flex items-center justify-between'])[2]")
	public WebElement inprogress;
	
	@FindBy(xpath = "(//div[@class='flex items-center justify-between'])[3]")
	public WebElement resolved;
	
	@FindBy(xpath = "(//div[@class='flex items-center justify-between'])[4]") // //span[text()='Supports']
	public WebElement highprioritycart;
	
	@FindBy(xpath = "//input[@class='outline-none w-full text-white ']")
	public WebElement search;
	
	@FindBy(xpath = "//option[text()='All Status']")
	public WebElement dropdown2;
	
	@FindBy(xpath = "//button[normalize-space()='Close']")
	public WebElement close;
 
	@FindBy(xpath = "//span[text()='Supports']")
	public WebElement supportbutton;
}

