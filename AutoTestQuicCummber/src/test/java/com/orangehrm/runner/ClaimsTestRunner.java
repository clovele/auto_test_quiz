package com.orangehrm.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import com.orangehrm.utils.AllureUtils;
import com.orangehrm.utils.DriverUtils;
import org.testng.ITestContext;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/AssignClaims.feature", // Feature文件路径
        glue = "com.orangehrm.steps", // Step Definition包路径
        tags = "@AssignClaims", // 执行带@AssignClaims标签的场景
        plugin = {
                "pretty", // 控制台打印步骤
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Allure报告插件（生成json数据）
        },
        monochrome = true, // 控制台输出格式化
        dryRun = false // 实际执行（false=执行，true=仅检查步骤映射）
)
public class ClaimsTestRunner extends AbstractTestNGCucumberTests {
    private static String browser;
    // 从testng.xml获取浏览器参数
    @BeforeSuite
    public void setupBrowser() {
        // 从 TestNG 上下文获取参数（替代直接注入 ITestContext）
        ITestContext context = Reporter.getCurrentTestResult().getTestContext();
        browser = context.getCurrentXmlTest().getParameter("browser");
        browser = (browser != null && !browser.trim().isEmpty()) ? browser.trim() : "chrome";

        DriverUtils.setBrowserType(browser);
        AllureUtils.addTextAttachment("执行环境", "浏览器：" + DriverUtils.getCurrentBrowser() + "\n测试地址：https://opensource-demo.orangehrmlive.com");
    }

    // 支持并行执行（可选，单线程可注释）
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}