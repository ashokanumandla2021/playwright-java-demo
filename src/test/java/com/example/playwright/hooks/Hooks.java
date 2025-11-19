package com.example.playwright.hooks;

import com.example.playwright.config.ConfigManager;
import com.example.playwright.config.Configuration;
import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.nio.file.Paths;

public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    @Before
    public void setUp() {
        Configuration config = ConfigManager.getInstance().getConfig();
        logger.info("Initializing Playwright with browser: {}", config.getBrowser());

        playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions().setHeadless(config.isHeadless());

        switch (config.getBrowser().toLowerCase()) {
            case "firefox":
                browser = playwright.firefox().launch(launchOptions);
                break;
            case "webkit":
                browser = playwright.webkit().launch(launchOptions);
                break;
            case "chromium":
            default:
                browser = playwright.chromium().launch(launchOptions);
                break;
        }

        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(config.getTimeout());
        logger.info("Browser context and page created");
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Scenario failed: {}", scenario.getName());
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("target/screenshots/" + scenario.getName() + ".png"))
                    .setFullPage(true));
            Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
        } else {
            logger.info("Scenario passed: {}", scenario.getName());
        }
        
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        logger.info("Playwright resources closed");
    }

    public static Page getPage() {
        return page;
    }
}
