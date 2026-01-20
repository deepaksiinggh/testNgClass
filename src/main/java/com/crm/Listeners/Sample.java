package com.crm.Listeners;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.baseClass.Base_Class;



public class Sample extends Base_Class implements ITestListener  {

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("on test start",true);
		System.out.println(result.getMethod().getMethodName());
		
		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("on test sucess",true);
		System.out.println(result.getMethod().getMethodName());
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("on test failure",true);
		String name =result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		
		File to=new File(".\\src\\test\\resources\\Screenshot\\"+name+".png");
		try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(" screenshot is taken");
		
		ITestListener.super.onTestFailure(result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("on test skipped",true);
		System.out.println(result.getMethod().getMethodName());
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("on test start",true);
		System.out.println(context.getName());
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		
		Reporter.log("on test finish",true);
		System.out.println(context.getName());
		ITestListener.super.onFinish(context);
	}

	
}
