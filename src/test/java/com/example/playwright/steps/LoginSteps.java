package com.example.playwright.steps;

import com.example.playwright.hooks.Hooks;
import com.example.playwright.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(Hooks.getPage());
    }

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.navigate();
    }

    @When("I login with valid credentials {string} and {string}")
    public void i_login_with_valid_credentials_and(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the products page")
    public void i_should_see_the_products_page() {
        loginPage.verifyLoginSuccess();
    }
}
