package com.test.base;

import com.test.enums.BrowserType;
import com.test.factory.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * 基础测试类：适配Chrome/Edge，通过BrowserFactory创建浏览器
 */
public class BaseTest {
    protected WebDriver driver; // 全局WebDriver对象（子类共用）
    // 1. 配置：浏览器类型（可直接改为BrowserType.EDGE切换到Edge）
    protected static final BrowserType CURRENT_BROWSER = BrowserType.CHROME;
    // 2. 固定配置：登录页URL、隐式等待时间
    protected static final String LOGIN_URL = "https://practicetestautomation.com/practice-test-login/";
    protected static final String EXCEPTION_URL = "https://practicetestautomation.com/practice-test-exceptions/"; // 测试页面URL
    protected static final int WAIT_TIMEOUT = 10;

    /**
     * 测试前初始化：通过工厂类创建浏览器，打开登录页
     */
    @BeforeMethod
    public void setupBrowser() {
        // 调用工厂类，创建当前配置的浏览器实例
        driver = BrowserFactory.createDriver(CURRENT_BROWSER);
    }

    /**
     * 测试后清理：关闭浏览器
     */
    @AfterMethod
    public void teardownBrowser() {
        if (driver != null) {
            driver.quit(); // 关闭所有窗口（Chrome/Edge通用）
        }
    }
}