package com.orangehrm.utils;

import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.charset.StandardCharsets;

public class AllureUtils {
    /**
     * Allure步骤注解（用于在报告中显示步骤描述）
     */
    @Step("{stepDesc}")
    public static void logStep(String stepDesc) {
        // 仅作为Allure步骤标识，无实际逻辑
    }

    /**
     * 捕获截图并作为Allure附件（嵌入报告）
     * @param driver 当前浏览器Driver
     * @param screenshotName 截图名称（报告中显示）
     */
    @Attachment(value = "{screenshotName}", type = "image/png")
    public static byte[] captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            // 执行截图并返回字节数组（Allure自动处理）
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            logStep("截图失败：" + e.getMessage());
            // 直接返回错误信息的字节数组，因为方法需要返回byte[]
            return ("截图失败：" + e.getMessage()).getBytes(StandardCharsets.UTF_8);
        }
    }

    /**
     * 文本附件（如失败日志，嵌入Allure报告）
     */
    @Attachment(value = "{attachmentName}", type = "text/plain")
    public static String addTextAttachment(String attachmentName, String content) {
        return content;
    }
}