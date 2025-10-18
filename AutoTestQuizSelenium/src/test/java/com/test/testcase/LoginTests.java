package com.test.testcase;

import com.test.base.BaseTest;
import com.test.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * 登录测试用例：实现3个场景，继承BaseTest获取浏览器配置
 */
public class LoginTests extends BaseTest {
    // 测试数据（统一配置，便于修改）
    private final String VALID_USER = "student";
    private final String VALID_PWD = "Password123";
    private final String INVALID_USER = "incorrectUser";
    private final String INVALID_PWD = "incorrectPassword";
    private final String EXPECTED_USER_ERROR = "Your username is invalid!";
    private final String EXPECTED_PWD_ERROR = "Your password is invalid!";

    private LoginPage loginPage; // 页面对象实例

    /**
     * 用例1：正向登录（正确用户名+正确密码）
     */
    @Test(groups = "positiveLogin",description = "Positive Login: Valid User + Valid Password")
    public void positiveLoginTest() {
        // 打开登录页
        driver.get(LOGIN_URL);
        loginPage = new LoginPage(driver, WAIT_TIMEOUT);
        loginPage.login(VALID_USER, VALID_PWD);

        // 断言：登录成功后显示成功文本和退出按钮
        Assert.assertTrue(loginPage.isSuccessTextDisplayed(), "登录成功文本未显示");
        Assert.assertTrue(loginPage.isLogoutBtnDisplayed(), "退出按钮未显示");
    }

    /**
     * 用例2：负向登录（错误用户名+正确密码）
     */
    @Test(groups = "negativeLogin", description = "Negative Login: Invalid User + Valid Password")
    public void negativeUserLoginTest() {
        // 打开登录页
        driver.get(LOGIN_URL);
        loginPage = new LoginPage(driver, WAIT_TIMEOUT);
        loginPage.login(INVALID_USER, VALID_PWD);

        // 断言：显示正确的用户名错误提示
        Assert.assertEquals(loginPage.getErrorMsgText(), EXPECTED_USER_ERROR, "用户名错误提示不正确");
    }

    /**
     * 用例3：负向登录（正确用户名+错误密码）
     */
    @Test(groups = "negativeLogin", description = "Negative Login: Valid User + Invalid Password")
    public void negativePwdLoginTest() {
        // 打开登录页
        driver.get(LOGIN_URL);
        loginPage = new LoginPage(driver, WAIT_TIMEOUT);
        loginPage.login(VALID_USER, INVALID_PWD);

        // 断言：显示正确的密码错误提示
        Assert.assertEquals(loginPage.getErrorMsgText(), EXPECTED_PWD_ERROR, "密码错误提示不正确");
    }
}