package com.test.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * 登录页面对象（POM模式）：封装页面元素和操作，与测试用例解耦
 */
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // 页面元素定位器（统一管理，便于维护）
    private By usernameInput = By.id("username");       // 用户名输入框
    private By passwordInput = By.id("password");       // 密码输入框
    private By submitBtn = By.id("submit");             // 提交按钮
    private By errorMsg = By.cssSelector("#error");     // 错误提示
    private By successText = By.xpath("//h1[contains(text(), 'Logged In Successfully')]"); // 登录成功文本
    private By logoutBtn = By.linkText("Log out");      // 退出按钮

    // 构造方法：注入WebDriver和等待时间
    public LoginPage(WebDriver driver, int waitTimeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeout));
    }

    // 页面操作方法
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameInput)).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordInput)).sendKeys(password);
    }

    public void clickSubmitBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
    }

    // 组合登录操作（输入用户名+密码+点击提交）
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSubmitBtn();
    }

    // 结果验证方法（供测试用例断言）
    public String getErrorMsgText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText().trim();
    }

    public boolean isSuccessTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successText)).isDisplayed();
    }

    public boolean isLogoutBtnDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutBtn)).isDisplayed();
    }
}