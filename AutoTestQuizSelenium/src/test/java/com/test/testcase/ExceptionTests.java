package com.test.testcase;
import com.test.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

import static java.lang.Thread.sleep;

public class ExceptionTests extends BaseTest {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofMillis(1000));


    // -------------------------- 测试用例1：NoSuchElementException --------------------------
    // 场景：点击Add后未等待Row2加载，直接查找Row2输入框 → 元素不存在
    @Test(expectedExceptions = NoSuchElementException.class,
            description = "未等待Row2加载，查找元素抛出NoSuchElementException")
    public void testNoSuchElementException() {
        driver.get(EXCEPTION_URL);
        // 1. 定位并点击"Add"按钮（Add按钮定位器：文本为"Add"的按钮）
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add']"));
        addButton.click();
        // 2. 直接查找Row2的输入框（不等待）→ 此时Row2未加载，抛出NoSuchElementException
        driver.findElement(By.xpath("//div[@id='row2']"));

    }

    // -------------------------- 测试用例2：ElementNotInteractableException --------------------------
    // 场景：Row2加载后输入文本，点击name="Save"的不可见按钮 → 元素不可交互
    @Test(expectedExceptions = ElementNotInteractableException.class,
            description = "点击不可见的Save按钮，抛出ElementNotInteractableException")
    public void testElementNotInteractableException() throws InterruptedException {
        driver.get(EXCEPTION_URL);
        // 1. 点击Add按钮（同测试用例1）
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add']"));
        addButton.click();
        sleep(5000);
        // 2. 等待Row2输入框加载完成（确保Row2已显示，避免NoSuchElementException干扰）
        WebElement row2Input = driver.findElement(By.xpath("//div[@id='row2']/input[@class='input-field']"));
        // 3. 向Row2输入框输入文本（例如"Pasta"）
        row2Input.sendKeys("Pasta");
        // 4. 定位name="Save"的按钮（页面有2个该按钮，第一个不可见）
        WebElement invisibleSaveButton = driver.findElement(By.name("Save"));
        // 5. 点击不可见的Save按钮 → 抛出ElementNotInteractableException
        invisibleSaveButton.click();
    }

    // -------------------------- 测试用例3：InvalidElementStateException --------------------------
    // 场景：未点击Edit按钮，直接清空禁用的Row1输入框 → 元素状态无效
    @Test(expectedExceptions = InvalidElementStateException.class,
            description = "清空禁用的Row1输入框，抛出InvalidElementStateException")
    public void testInvalidElementStateException() {
        driver.get(EXCEPTION_URL);
        // 1. 定位Row1的输入框（Row1文本的兄弟节点，默认禁用）
        WebElement row1Input = driver.findElement(By.xpath("//div[@id='row1']/input[@class='input-field']"));

        // 2. 直接清空禁用的输入框 → 抛出InvalidElementStateException
        // （若尝试输入文本，会抛出ElementNotInteractableException，符合文档描述）
        row1Input.clear();

        // 3. （可选）若未抛异常则断言失败
        Assert.fail("禁用的输入框被清空，未抛出InvalidElementStateException");
    }

    // -------------------------- 测试用例4：StaleElementReferenceException --------------------------
    // 场景：先获取指令文本元素，点击Add后元素被移除，再操作该元素 → 元素引用失效
    @Test(expectedExceptions = StaleElementReferenceException.class,
            description = "元素被移除后操作，抛出StaleElementReferenceException")
    public void testStaleElementReferenceException() throws InterruptedException {
        driver.get(EXCEPTION_URL);
        // 1. 定位文本"Push “Add” button to add another row"
        WebElement instructionElement = driver.findElement(By.xpath("//p[@id='instructions']"));

        // 验证元素初始状态（确保已获取有效引用）
        Assert.assertTrue(instructionElement.isDisplayed(), "初始时说明文本应显示");
        // 2. 点击Add按钮（触发页面DOM更新：指令文本被移除）
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add']"));
        addButton.click();
        // 3. 等待Row2加载（确保DOM已更新，指令文本已被移除）
        sleep(5000);
        driver.findElement(By.xpath("//div[@id='row2']/input[@class='input-field']"));
        // 4. 操作已失效的元素引用→ 抛出StaleElementReferenceException
        instructionElement.getText();
    }

    // -------------------------- 测试用例5：TimeoutException --------------------------
    // 场景：点击Add后仅等待3秒（实际需5秒），超时未找到Row2输入框 → 等待超时
    @Test(expectedExceptions = TimeoutException.class,
            description = "等待时间不足，查找元素抛出TimeoutException")
    public void testTimeoutException() {
        driver.get(EXCEPTION_URL);
        // 1. 点击Add按钮
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add']"));
        addButton.click();

        // 2. 显式等待3秒，等待Row2输入框显示 → 3秒内未出现，抛出TimeoutException
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        shortWait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='row2']/input[@class='input-field']")
        ));

        // 3. （可选）若等待成功则断言失败
        Assert.fail("3秒内找到Row2输入框，未抛出TimeoutException");
    }
}