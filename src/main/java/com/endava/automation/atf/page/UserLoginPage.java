package com.endava.automation.atf.page;

import com.endava.automation.atf.constant.Users;
import io.qameta.allure.Step;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Getter
@Log4j2
public class UserLoginPage extends AbstractPage {

    private LoginErrorComponent errorComponent;

    @FindBy(id = "user-name")
    private WebElement userNameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    public UserLoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify login page is loaded")
    public boolean isPageLoaded() {
        try {
            // Wait for page to fully load (including AJAX)
            waitForPageFullyLoaded();

            // Then verify elements
            wait.until(ExpectedConditions.visibilityOf(loginButton));
            wait.until(ExpectedConditions.visibilityOf(userNameField));
            wait.until(ExpectedConditions.visibilityOf(passwordField));
            log.debug("Login page verified as loaded");
            return true;
        } catch (TimeoutException e) {
            log.warn("Login page not fully loaded", e);
            return false;
        }
    }

    @Step("Verify username field is visible")
    public boolean isUsernameFieldVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(userNameField)) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Verify password field is visible")
    public boolean isPasswordFieldVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(passwordField)) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Verify login button is enabled")
    public boolean isLoginButtonEnabled() {
        try {
            WebElement button = wait.until(ExpectedConditions.visibilityOf(loginButton));
            return button.isEnabled();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public LoginErrorComponent getErrorComponent() {
        if (errorComponent == null) {
            errorComponent = new LoginErrorComponent(driver);
        }
        return errorComponent;
    }

    @Step("Enter username: {username}")
    public UserLoginPage enterUsername(String username) {
        userNameField.clear();
        userNameField.sendKeys(username);
        return this;
    }

    @Step("Enter password")
    public UserLoginPage enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
        return this;
    }

    @Step("Click Login button")
    public UserLoginPage clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    @Step("Login with user: {user}")
    public UserLoginPage login(Users user) {
        enterUsername(user.getUsername());
        enterPassword(user.getPassword());
        clickLogin();
        takeFullPageScreenshot("After_Login");
        return this;
    }
}