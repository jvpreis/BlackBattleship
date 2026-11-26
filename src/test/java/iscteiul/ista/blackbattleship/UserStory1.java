package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

/**
 * UserStory1 - Page Object Class
 * 
 * This class represents the Page Object Model (POM) for the UserStoryTest1 scenario.
 * It encapsulates all web element locators and interactions related to navigating the 
 * istar.iscte-iul.pt website to find a collaborator (José Reis) and view their teaching 
 * and guidance (Ensino e Orientações) information.
 * 
 * The class follows the Page Object Model design pattern by:
 * - Centralizing all element locators using @FindBy annotations
 * - Providing high-level methods that represent user actions
 * - Abstracting the underlying WebDriver implementation details from test classes
 * - Using explicit WebDriverWait for reliable element interactions
 * 
 * Scenario Flow:
 * 1. Navigate to the istar.iscte-iul.pt website
 * 2. Access the People section from main menu
 * 3. Select José Reis (40th employee) from the employee list
 * 4. View the collaborator's Teaching and Guidance (Ensino e Orientações) information
 * 
 * @author BlackBattleship Team
 * @version 1.0
 */
public class UserStory1 {
    
    /** WebDriver instance for browser automation */
    private WebDriver driver;
    
    /** WebDriverWait instance for explicit waits (10 seconds timeout) */
    private WebDriverWait wait;
    
    /**
     * Locator for the "People" menu item in the main navigation bar.
     * This element links to the page displaying all collaborators/employees.
     * 
     * CSS Selector: #menu-item-51120 > .menu-item-link
     * Alternative XPath: //a[contains(text(),'People')]
     */
    @FindBy(css = "#menu-item-51120 > .menu-item-link")
    private WebElement peopleMenuLink;
    
    /**
     * Locator for José Reis in the employee list.
     * This element represents the link to the 40th employee (José Vicente Pereira dos Reis)
     * in the employee list container (box-11).
     * 
     * CSS Selector: #box-11 .mk-employee-item:nth-child(40) .team-member-name > .team-member-name
     * Alternative XPath: //div[@id='box-11']/ul/li[34]/div[2]/div[2]/a/span
     */
    @FindBy(css = "#box-11 .mk-employee-item:nth-child(40) .team-member-name > .team-member-name")
    private WebElement joseReisLink;
    
    /**
     * Locator for the "Ensino e Orientações" (Teaching and Guidance) tab.
     * This element displays the teaching activities, courses, and mentoring information
     * of the selected collaborator.
     * 
     * LinkText: Ensino e Orientações
     * Alternative CSS: .nav-tabs > li:nth-child(2) > a
     */
    @FindBy(linkText = "Ensino e Orientações")
    private WebElement teachingAndGuidanceTab;

    /**
     * Constructor for UserStory1 Page Object.
     * 
     * Initializes the WebDriver instance and sets up the PageFactory for element injection.
     * Also creates a WebDriverWait instance for explicit waits with a 10-second timeout.
     * 
     * @param driver the WebDriver instance to be used for browser automation
     * @throws IllegalArgumentException if driver is null
     */
    public UserStory1(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver cannot be null");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigates to the People section of the istar.iscte-iul.pt website.
     * 
     * This method clicks on the "People" menu item in the main navigation bar,
     * allowing the user to view the complete list of collaborators and employees.
     * 
     * The method uses an explicit wait to ensure the element is clickable before
     * performing the click action.
     * 
     * @throws org.openqa.selenium.TimeoutException if the element is not clickable within 10 seconds
     * @throws org.openqa.selenium.NoSuchElementException if the People menu link is not found
     * @throws org.openqa.selenium.StaleElementReferenceException if element is no longer attached to DOM
     */
    public void navigateToPeople() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(peopleMenuLink)).click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to People section: " + e.getMessage(), e);
        }
    }

    /**
     * Selects José Reis from the employee list.
     * 
     * This method locates and clicks on José Vicente Pereira dos Reis (the 40th employee)
     * in the employee list, navigating to his profile page.
     * 
     * The method uses an explicit wait to ensure the element is clickable and visible
     * before attempting to interact with it.
     * 
     * @throws org.openqa.selenium.TimeoutException if the element is not clickable within 10 seconds
     * @throws org.openqa.selenium.NoSuchElementException if José Reis link is not found
     * @throws org.openqa.selenium.StaleElementReferenceException if element is no longer attached to DOM
     */
    public void selectJoseReis() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(joseReisLink)).click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to select José Reis: " + e.getMessage(), e);
        }
        acceptAllCookiesIfPresent(driver);
    }

    static void acceptAllCookiesIfPresent(WebDriver driver) {
        WebDriverWait consentWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        consentWait.until(ExpectedConditions.urlContains("ciencia.iscte-iul.pt/authors/"));

        List<WebElement> buttons = driver.findElements(
                By.cssSelector(".bootbox-modal button[data-bb-handler='accept']"));
        if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {
            consentWait.until(ExpectedConditions.elementToBeClickable(buttons.get(0))).click();
        }
    }

    /**
     * Clicks on the "Ensino e Orientações" (Teaching and Guidance) tab.
     * 
     * This method navigates to the teaching information section of José Reis' profile,
     * displaying his courses, teaching activities, and mentoring information.
     * 
     * The method uses an explicit wait to ensure the tab is clickable before
     * performing the click action.
     * 
     * @throws org.openqa.selenium.TimeoutException if the element is not clickable within 10 seconds
     * @throws org.openqa.selenium.NoSuchElementException if the teaching tab is not found
     * @throws org.openqa.selenium.StaleElementReferenceException if element is no longer attached to DOM
     */
    public void clickTeachingAndGuidanceTab() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(teachingAndGuidanceTab)).click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Teaching and Guidance tab: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves the current page title.
     * 
     * This utility method returns the page title, which can be used in test assertions
     * to verify that navigation has occurred successfully.
     * 
     * @return the page title as a String
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Retrieves the current page URL.
     * 
     * This utility method returns the current URL, allowing test classes to verify
     * that the correct page has been navigated to after performing user actions.
     * 
     * @return the current URL as a String
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Waits for a specific element to become visible on the page.
     * 
     * This utility method uses explicit waits to ensure that asynchronous loading
     * has completed before making assertions or performing additional actions.
     * 
     * @param locator the By locator strategy for the element to wait for
     * @return true if the element becomes visible within 10 seconds, false otherwise
     * @throws org.openqa.selenium.TimeoutException if the element is not visible within the timeout period
     */
    public boolean waitForElementVisibility(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Waits for a specific element to be present in the DOM.
     * 
     * This utility method ensures that an element exists in the DOM, even if not visible.
     * Useful for checking page structure before making other interactions.
     * 
     * @param locator the By locator strategy for the element to wait for
     * @return true if the element is present within 10 seconds, false otherwise
     */
    public boolean waitForElementPresence(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Retrieves a specific web element using the provided locator.
     * 
     * This utility method allows test classes to access elements when necessary
     * for additional assertions or interactions not covered by the main methods.
     * 
     * @param locator the By locator strategy for the element
     * @return the WebElement if found
     * @throws org.openqa.selenium.NoSuchElementException if the element is not found
     */
    public WebElement getElement(By locator) {
        return driver.findElement(locator);
    }
}
