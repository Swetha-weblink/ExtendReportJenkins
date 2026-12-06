package PomUtility;





import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    // WebDriver reference
    WebDriver driver;

    // Username textbox
    @FindBy(name = "user_name")
    private WebElement usernameTextField;

    // Password textbox
    @FindBy(name = "user_password")
    private WebElement passwordTextField;

    // Login button
    @FindBy(id = "submitButton")
    private WebElement loginButton;


    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }


    // Enter username
    public void enterUsername(String username) {

        usernameTextField.sendKeys(username);
    }


    // Enter password
    public void enterPassword(String password) {

        passwordTextField.sendKeys(password);
    }


    // Click login button
    public void clickLoginButton() {

        loginButton.click();
    }


    // Login action
    public void loginToApplication(
            String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLoginButton();
    }

}
