package com.orangehrm.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverUtils {
    // 线程安全存储Driver（支持并行执行）
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    // 浏览器类型（默认Chrome，通过testng.xml传入）
    private static String browserType = "chrome";

    // 私有构造，禁止实例化
    private DriverUtils() {}

    /**
     * 设置浏览器类型（从testng.xml获取）
     */
    public static void setBrowserType(String type) {
        if (type != null && (type.equalsIgnoreCase("chrome") || type.equalsIgnoreCase("edge"))) {
            browserType = type.toLowerCase();
        } else {
            throw new RuntimeException("不支持的浏览器：" + type + "，仅支持chrome/edge");
        }
    }

    /**
     * 初始化浏览器驱动（根据browserType创建）
     */
    public static void initDriver() {
        WebDriver driver = null;
        // 浏览器通用配置（最大化、禁用通知）
        switch (browserType) {
            case "chrome":
                // 1. 自动下载并配置Chrome驱动
                WebDriverManager.chromedriver().setup();
                // 2. Chrome浏览器配置（最大化、禁用通知、无痕模式）
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--incognito");
                // 3. 创建ChromeDriver实例
                driver = new ChromeDriver(chromeOptions);
                break;

            case "edge":
                // 1. 自动下载并配置Edge驱动（WebDriverManager支持Edge Chromium内核）
                WebDriverManager.edgedriver().setup();
                // 2. Edge浏览器配置（与Chrome一致，因内核相同）
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                edgeOptions.addArguments("--disable-notifications");
                edgeOptions.addArguments("--incognito");
                // 3. 创建EdgeDriver实例
                driver = new EdgeDriver(edgeOptions);
                break;

        }

        // 全局隐式等待（5秒，减少元素定位失败）
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        DRIVER.set(driver);
    }

    /**
     * 获取当前Driver实例
     */
    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            initDriver();
        }
        return DRIVER.get();
    }

    /**
     * 关闭Driver，清除线程缓存
     */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    /**
     * 获取当前浏览器类型（用于Allure报告标识）
     */
    public static String getCurrentBrowser() {
        return browserType.toUpperCase();
    }
}