package com.test.listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;

public class ConditionalCloseListener implements ITestListener {
    @Override
    public void onTestSuccess(ITestResult result) {
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");
        if (driver != null) {
            driver.quit();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 失败时不关闭浏览器
        System.out.println("测试失败，浏览器保持打开");
        takeScreenshot(result);
    }


    private void takeScreenshot(ITestResult result) {
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // 保存截图到指定路径...
    }
}
