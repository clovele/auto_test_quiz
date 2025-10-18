package com.test.factory;

import com.test.enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

/**
 * 浏览器工厂类：根据浏览器类型，生成对应的WebDriver实例（适配Chrome/Edge）
 */
public class BrowserFactory {

    /**
     * 创建WebDriver实例
     * @param browserType 浏览器类型（CHROME/EDGE）
     * @return 对应浏览器的WebDriver对象
     */
    public static WebDriver createDriver(BrowserType browserType) {
        WebDriver driver = null;

        // 根据浏览器类型，初始化对应的Driver和配置
        switch (browserType) {
            case CHROME:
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

            case EDGE:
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

            default:
                // 默认使用Chrome浏览器（避免传入无效类型导致报错）
                throw new IllegalArgumentException("不支持的浏览器类型：" + browserType);
        }

        // 通用配置：设置隐式等待（所有浏览器共用）
        return driver;
    }
}