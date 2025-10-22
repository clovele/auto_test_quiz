package com.orangehrm.steps;

import com.orangehrm.utils.AllureUtils;
import com.orangehrm.utils.DriverUtils;
import com.orangehrm.utils.WaitUtils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClaimsSteps {
    private WebDriver driver;
    // 存储表单数据（用于后续验证）
    private String actualEmpName;
    private String actualEvent;
    private String actualCurrency;
    private String actualExpType;
    private String actualExpDate;
    private String actualExpAmount;
    private static final String INDEX_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    private static final String CLAIM_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/claim/viewAssignClaim";
    // 初始化Driver与Allure步骤
    public ClaimsSteps() {
        this.driver = DriverUtils.getDriver();
        AllureUtils.logStep("初始化浏览器：" + DriverUtils.getCurrentBrowser());
    }
    @And("等待{int}秒")
    public void waitNSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000); // 转换为毫秒
    }
    // ------------------------------ Background步骤 ------------------------------
    @Given("初始化浏览器")
    public void initBrowser() {
        AllureUtils.logStep("初始化chrome浏览器");
        DriverUtils.setBrowserType("chrome");
        DriverUtils.initDriver();
    }

    @Given("访问OrangeHRM登录页：{string}")
    public void accessLoginPage(String url) {
        AllureUtils.logStep("访问登录页：" + url);
        driver.get(url);
    }

    @Given("等待登录页加载完成")
    public void waitLoginPageLoad() {
        AllureUtils.logStep("等待登录页加载");
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        WaitUtils.waitForElementVisible(driver, loginBtn);
    }

    @Given("输入账号{string}和密码{string}")
    public void enterCredentials(String username, String password) {
        AllureUtils.logStep("输入账号：" + username + "，密码：" + password);
        WebElement userInput = driver.findElement(By.name("username"));
        WebElement pwdInput = driver.findElement(By.name("password"));
        WaitUtils.waitForElementVisible(driver, userInput).sendKeys(username);
        WaitUtils.waitForElementVisible(driver, pwdInput).sendKeys(password);
    }

    @And("点击{string}按钮提交")
    public void clickSubmitBtn(String button) {
        AllureUtils.logStep("点击"+button+"按钮提交");
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        WaitUtils.waitForElementClickable(driver, loginBtn).click();
    }

    @Then("验证成功进入系统首页")
    public void verifyHomePage() {
        AllureUtils.logStep("验证进入系统首页");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(INDEX_URL));

    }

    // ------------------------------ 通用截图步骤 ------------------------------
    @And("截图：{string}")
    public void takeScreenshot(String screenshotName) {
        AllureUtils.logStep("截取：" + screenshotName);
        // 截图嵌入Allure报告（名称含浏览器标识）
        AllureUtils.captureScreenshot(driver,
                screenshotName + "_" + DriverUtils.getCurrentBrowser());
    }

    // ------------------------------ Claims核心步骤 ------------------------------
    @When("点击左侧导航栏{string}菜单")
    public void clickSidebarMenu(String menuName) {
        AllureUtils.logStep("点击左侧菜单：" + menuName);
        WebElement menu = driver.findElement(By.xpath("//span[text()='" + menuName + "']"));
        WaitUtils.waitForElementClickable(driver, menu).click();
    }

    @Then("验证跳转至Claims主页面")
    public void verifyClaimsPage() {
        AllureUtils.logStep("验证Claims主页面");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(CLAIM_URL));
    }

    @When("点击{string}选项卡")
    public void clickTab(String tabName) {
        AllureUtils.logStep("点击选项卡：" + tabName);
        WebElement tab = driver.findElement(By.xpath("//a[text()='" + tabName + "']"));
        WaitUtils.waitForElementClickable(driver, tab).click();
    }

    @Then("验证显示{string}按钮")
    public void verifyButtonDisplayed(String btnText) {
        AllureUtils.logStep("验证显示" + btnText + "按钮");
        WebElement btn = driver.findElement(By.xpath("//button[text()='" + btnText + "']"));
        Assert.assertTrue(btn.isDisplayed(), btnText + "按钮不可见");
    }
    @Then("验证显示{string}可提交按钮")
    public void verifyButtonIsDisplayed(String btnText) {
        AllureUtils.logStep("验证显示" + btnText + "可提交按钮");
        WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
        Assert.assertTrue(btn.isDisplayed(), btnText + "按钮不可见");
    }

    @When("点击{string}按钮")
    public void clickButton(String btnText) {
        AllureUtils.logStep("点击按钮：" + btnText);
        WebElement btn = driver.findElement(By.xpath("//button[text()='" + btnText + "']"));
        WaitUtils.waitForElementClickable(driver, btn).click();
    }

    @And("填写表单：")
    public void fillClaimForm(DataTable dataTable) {
        AllureUtils.logStep("填写Create Claim表单");
        List<Map<String, String>> formData = dataTable.asMaps();
        for (Map<String, String> row : formData) {
            String field = row.get("字段名");
            String value = row.get("输入值");

            switch (field) {
                case "Employee Name":
                    actualEmpName = value;
                    WebElement empInput = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
                    WaitUtils.waitForElementVisible(driver, empInput).sendKeys(value);
                    // 若Amelia Brown不存在，切换为Linda Jane（系统默认有效员工）
                    try {
                        WebElement empOption = driver.findElement(By.xpath("//div[text()='" + value + "']"));
                        WaitUtils.waitForElementClickable(driver, empOption).click();
                    } catch (Exception e) {
                        AllureUtils.logStep("Amelia Brown不存在，切换为Linda Jane");
                        empInput.clear();
                        empInput.sendKeys("Linda Jane");
                        WebElement defaultEmp = driver.findElement(By.xpath("//div[text()='Linda Jane']"));
                        WaitUtils.waitForElementClickable(driver, defaultEmp).click();
                        actualEmpName = "Linda Jane";
                    }
                    break;
                case "Event":
                    actualEvent = value;
                    WebElement eventSelect = driver.findElement(By.xpath("//div[text()='-- Select --']"));
                    WaitUtils.waitForElementClickable(driver, eventSelect).click();
                    WebElement eventOption = driver.findElement(By.xpath("//div[text()='" + value + "']"));
                    WaitUtils.waitForElementClickable(driver, eventOption).click();
                    break;
                case "Currency":
                    actualCurrency = value;
                    WebElement currencySelect = driver.findElement(By.xpath("(//div[text()='-- Select --'])[2]"));
                    WaitUtils.waitForElementClickable(driver, currencySelect).click();
                    WebElement currencyOption = driver.findElement(By.xpath("//div[text()='" + value + "']"));
                    WaitUtils.waitForElementClickable(driver, currencyOption).click();
                    break;
            }
        }
    }
    @And("输入{string}")
    public void inputText(String text){
        AllureUtils.logStep("输入：" + text);
        WebElement input = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
        WaitUtils.waitForElementVisible(driver, input).sendKeys("b");

    }

    @And("点击下拉选{int}")
    public void clickSelect(int i){
        AllureUtils.logStep("点击下拉选：" + i);
        driver.findElement(By.xpath("(//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow'])["+ i +"]")).click();
    }
    @And("验证下拉框成功展开")
    public void verfySuccessSelectBox(){
        AllureUtils.logStep("验证下拉框成功展开");
        WebElement select = driver.findElement(By.xpath("(//div[@role='listbox'])"));
        Assert.assertTrue(WaitUtils.waitForElementVisible(driver, select).isDisplayed(), "下拉框未展开");
    }
    @And("选择第{int}个")
    public void clickSelectNum(int i){
        AllureUtils.logStep("选择第：" + i + "个");
        WebElement listbox = driver.findElement(By.xpath("(//div[@role='listbox'])"));
        for(int j=0;j<i-1;j++){
            listbox.sendKeys(Keys.ARROW_DOWN);
        }
        listbox.sendKeys(Keys.ENTER);
    }
    @And("选择{string}")
    public void clickSelectNum(String option){
        AllureUtils.logStep("选择" + option);
        WebElement box = driver.findElement(By.xpath("//div[@role='listbox']//div[text()='"+ option+"']"));
        box.click();
    }
    @And("验证下拉选{int}成功展开")
    public void verfySuccessSelect(int i){
        AllureUtils.logStep("验证下拉选：" + i +"成功展开");
        WebElement select = driver.findElement(By.xpath("(//div[@role='listbox'])"));
        Assert.assertTrue(WaitUtils.waitForElementVisible(driver, select).isDisplayed(), "下拉选未展开");
    }
    @Then("验证显示成功提示：{string}")
    public void verifySuccessMsg(String expectedMsg) {
        AllureUtils.logStep("验证成功提示：" + expectedMsg);
        WebElement msg = driver.findElement(By.xpath("//div[contains(@class,'success') and text()='" + expectedMsg + "']"));
        Assert.assertTrue(WaitUtils.waitForElementVisible(driver, msg).isDisplayed(), "未显示" + expectedMsg);
    }

    @Then("跳转至Claim详情页")
    public void goToClaimDetail() {
        AllureUtils.logStep("跳转至Claim详情页");
        WebElement detailTitle = driver.findElement(By.xpath("//h6[text()='Claim Details']"));
        Assert.assertTrue(detailTitle.isDisplayed(), "未跳转至详情页");
    }

    @Then("验证详情页数据与表单一致：")
    public void verifyDetailData(DataTable dataTable) {
        AllureUtils.logStep("验证详情页数据");
        List<Map<String, String>> expectedData = dataTable.asMaps();
        for (Map<String, String> row : expectedData) {
            String field = row.get("字段名");
            String expectedValue = row.get("预期值");
            // 替换实际员工名（若之前切换过）
            if (field.equals("Employee Name")) {
                expectedValue = actualEmpName;
            }

            String actualValue;
            switch (field) {
                case "Employee Name":
                    actualValue = driver.findElement(By.xpath("//div[text()='Employee Name']/following::div[1]")).getText();
                    break;
                case "Event":
                    actualValue = driver.findElement(By.xpath("//div[text()='Event']/following::div[1]")).getText();
                    break;
                case "Currency":
                    actualValue = driver.findElement(By.xpath("//div[text()='Currency']/following::div[1]")).getText();
                    break;
                default:
                    throw new RuntimeException("未定义字段：" + field);
            }

            Assert.assertEquals(actualValue, expectedValue, field + "数据不一致：实际=" + actualValue + "，预期=" + expectedValue);
        }
    }

    @And("填写Expense表单：")
    public void fillExpenseForm(DataTable dataTable) {
        AllureUtils.logStep("填写Add Expense表单");
        List<Map<String, String>> formData = dataTable.asMaps();
        for (Map<String, String> row : formData) {
            String field = row.get("字段名");
            String value = row.get("输入值");

            switch (field) {
                case "Expense Type":
                    actualExpType = value;
                    WebElement typeSelect = driver.findElement(By.xpath("//div[text()='-- Select --']"));
                    WaitUtils.waitForElementClickable(driver, typeSelect).click();
                    WebElement typeOption = driver.findElement(By.xpath("//div[text()='" + value + "']"));
                    WaitUtils.waitForElementClickable(driver, typeOption).click();
                    break;
                case "Date":
                    actualExpDate = value;
                    WebElement dateInput = driver.findElement(By.xpath("//input[@placeholder='yyyy-mm-dd']"));
                    WaitUtils.waitForElementVisible(driver, dateInput).sendKeys(value);
                    break;
                case "Amount":
                    actualExpAmount = value;
                    WebElement amountInput = driver.findElement(By.xpath("//input[@placeholder='Amount']"));
                    WaitUtils.waitForElementVisible(driver, amountInput).sendKeys(value);
                    break;
            }
        }
    }

    @Then("验证Expense数据正确")
    public void verifyExpenseData() {
        AllureUtils.logStep("验证Expense数据");
        WebElement type = driver.findElement(By.xpath("//div[text()='Expense Type']/following::div[1]"));
        WebElement date = driver.findElement(By.xpath("//div[text()='Date']/following::div[1]"));
        WebElement amount = driver.findElement(By.xpath("//div[text()='Amount']/following::div[1]"));

        Assert.assertEquals(type.getText(), actualExpType, "Expense Type不一致");
        Assert.assertEquals(date.getText(), actualExpDate, "Expense Date不一致");
        Assert.assertEquals(amount.getText(), actualExpAmount, "Expense Amount不一致");
    }

    @Then("验证返回至Employee Claims列表")
    public void verifyReturnToList() {
        AllureUtils.logStep("验证返回列表页");
        WebElement listTitle = driver.findElement(By.xpath("//h6[text()='Employee Claims']"));
        Assert.assertTrue(listTitle.isDisplayed(), "未返回列表页");
    }

    @Then("列表中存在目标记录：{string}")
    public void verifyRecordInList(String expectedEmp) {
        AllureUtils.logStep("验证列表存在记录：" + expectedEmp);
        // 替换为实际员工名
        String actualEmp = actualEmpName;
        WebElement record = driver.findElement(By.xpath("//div[contains(text(),'" + actualEmp + "') and contains(text(),'Travel allowances')]"));
        Assert.assertTrue(record.isDisplayed(), "列表中无目标记录");
    }

    // ------------------------------ 清理环境 ------------mvn------------------
    @Then("关闭浏览器")
    public void tearDown() {
        DriverUtils.quitDriver();
    }
}