package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogIn {

	@FindBy(name = "username")
	private	WebElement userName;
	@FindBy(name="password")
	private	WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
    private	WebElement loginBtn;

	public LogIn(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	public WebElement userName() {
		return userName;
	}
	public WebElement password() {
		return password;
	}
	public WebElement loginBtn() {
		return loginBtn;
	}
}
