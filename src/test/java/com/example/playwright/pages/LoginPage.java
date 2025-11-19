package com.example.playwright.pages;

import com.example.playwright.config.ConfigManager;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);
    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator title;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameInput = page.locator("#user-name");
        this.passwordInput = page.locator("#password");
        this.loginButton = page.locator("#login-button");
        this.title = page.locator(".title");
    }

    public void navigate() {
        String url = ConfigManager.getInstance().getConfig().getBaseUrl();
        logger.info("Navigating to login page: {}", url);
        page.navigate(url);
    }

    public void login(String username, String password) {
        logger.info("Logging in with username: {}", username);
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }

    public void verifyLoginSuccess() {
        logger.info("Verifying login success");
        assertThat(title).hasText("Products");
    }
}
