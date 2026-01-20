package com.crm.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogOut {

	@FindBy(className = "oxd-userdropdown-tab")
	private WebElement profileClick;
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutBtn;
	
	
	public WebElement profileClick() {
		return profileClick;
	}
	public WebElement logoutBtn() {
		return logoutBtn;
	}
}
