package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import org.openqa.selenium.By;
import com.codeborne.selenide.WebDriverRunner;

/**
 * SelenideUserStoryTest1 - Selenide Version of Page Test Class
 * 
 * This JUnit test class is an alternative implementation of UserStoryTest1 using Selenide
 * instead of pure Selenium WebDriver. Selenide is a wrapper around Selenium that provides
 * a more fluent API and automatic handling of common web testing scenarios.
 * 
 * Scenario: User accesses istar.iscte-iul.pt to view José Reis' teaching information
 * 
 * Steps:
 * 1. Open browser and navigate to https://istar.iscte-iul.pt
 * 2. Click on the "People" menu item in the main navigation
 * 3. Select José Reis (40th employee) from the employee list
 * 4. Click on the "Ensino e Orientações" (Teaching and Guidance) tab
 * 
 * Expected Result:
 * The user should be able to successfully navigate to José Reis' profile page
 * and view his teaching and guidance information.
 * 
 * Advantages of Selenide over pure Selenium:
 * - Simpler and more readable syntax
 * - Automatic waits for elements (4 seconds by default)
 * - Less boilerplate code for common operations
 * - Built-in handling of stale elements
 * - Better error messages and screenshots on failure
 * - No need to manually manage WebDriver lifecycle
 * 
 * @author BlackBattleship Team
 * @version 1.0
 * @see UserStoryTest1 for the pure Selenium implementation
 */
public class SelenideUserStoryTest1 {
    
    /** Base URL for the istar.iscte-iul.pt website */
    private static final String BASE_URL = "https://istar.iscte-iul.pt";
    
    /** CSS selector for the People menu item */
    private static final String PEOPLE_MENU_SELECTOR = "#menu-item-51120 > .menu-item-link";
    
    /** CSS selector for José Reis in the employee list */
    private static final String JOSE_REIS_SELECTOR = "#box-11 .mk-employee-item:nth-child(40) .team-member-name > .team-member-name";
    
    /** XPath for the Teaching and Guidance tab */
    private static final String TEACHING_TAB_XPATH = "//a[contains(text(), 'Ensino e Orientações')]";

    /**
     * setUp method - Runs before each test.
     * 
     * This method performs the following initialization steps:
     * - Opens the base URL in the browser
     * 
     * The @BeforeEach annotation ensures this method runs before each test method.
     * 
     * In Selenide, WebDriver initialization and cleanup are handled automatically,
     * so we don't need explicit driver creation or teardown methods.
     */
    @BeforeEach
    public void setUp() {
        // Open the base URL
        // Selenide automatically creates a ChromeDriver if no driver is configured
        open(BASE_URL);
    }

    /**
     * tearDown method - Runs after each test.
     * 
     * The @AfterEach annotation ensures this method runs after each test method.
     * 
     * In Selenide, WebDriver cleanup is handled automatically by the framework,
     * so explicit teardown is not required.
     */
    @AfterEach
    public void tearDown() {
        // Selenide automatically closes the browser after each test
        closeWebDriver();
    }

    /**
     * Test: testNavigateToPeopleMenuSelenide - Validates navigation to the People section.
     * 
     * This test verifies that the user can successfully navigate to the People section
     * by clicking the "People" menu item in the main navigation bar.
     * 
     * Test Steps:
     * 1. Find the People menu link
     * 2. Click on it
     * 3. Verify that the current URL contains "people"
     * 
     * Expected Behavior:
     * - The People menu item becomes clickable
     * - Page redirects to the people/employees page
     * - URL changes to include "people" path
     * 
     * Selenide Benefits:
     * - Automatic waiting for element to be clickable (4 seconds default)
     * - Simpler syntax than Selenium WebDriver
     * - Better error messages if element is not found
     */
    @Test
    @DisplayName("Should navigate to People section by clicking menu (Selenide)")
    public void testNavigateToPeopleMenuSelenide() {
        // Act: Find and click the People menu
        $(PEOPLE_MENU_SELECTOR).shouldBe(visible).click();
        
        // Assert: Verify the current URL contains "people"
        String url = getUrl();
        assertTrue(url.contains("people"),
                   "Expected URL to contain 'people', but got: " + url);
    }

    /**
     * Test: testSelectJoseReisSelenide - Validates selection of José Reis.
     * 
     * This test verifies that the user can successfully select José Reis from the
     * employee list and navigate to his profile page.
     * 
     * Test Steps:
     * 1. Navigate to the People section
     * 2. Click on José Reis (40th employee in the list)
     * 3. Verify that the URL has changed to his profile page
     * 
     * Expected Behavior:
     * - José Reis link is found in the employee list
     * - Clicking the link navigates to his profile
     * - URL changes to include "authors"
     * 
     * Selenide Benefits:
     * - Automatic waits eliminate need for explicit waits
     * - shouldBe(visible) combines visibility check with automatic waiting
     * - Cleaner syntax for element interactions
     */
    @Test
    @DisplayName("Should select José Reis and navigate to his profile (Selenide)")
    public void testSelectJoseReisSelenide() {
        // Act: Step 1 - Navigate to People section
        $(PEOPLE_MENU_SELECTOR).click();
        
        // Store URL before selection
        String peoplePageUrl = getUrl();
        
        // Act: Step 2 - Select José Reis
        // shouldBe(visible) waits for element to be visible and clickable
        selectJoseReis();
        
        // Assert: Verify URL has changed to profile page
        String profilePageUrl = getUrl();
        assertNotEquals(peoplePageUrl, profilePageUrl,
                        "URL should change after selecting José Reis");
        
        assertTrue(profilePageUrl.contains("authors") || profilePageUrl.contains("jose-vicente"),
                   "Expected URL to contain 'authors' or 'jose-vicente', but got: " + profilePageUrl);
    }

    /**
     * Test: testViewTeachingAndGuidanceTabSelenide - Validates viewing of teaching info.
     * 
     * This test verifies that the user can successfully click on the "Ensino e Orientações"
     * (Teaching and Guidance) tab and view José Reis' teaching information.
     * 
     * Test Steps:
     * 1. Navigate to the People section
     * 2. Select José Reis from the employee list
     * 3. Click on the "Ensino e Orientações" tab
     * 4. Verify that the teaching tab content is visible
     * 
     * Expected Behavior:
     * - The "Ensino e Orientações" tab becomes clickable
     * - After clicking, the teaching information is displayed
     * - URL contains "teaching"
     * 
     * Selenide Benefits:
     * - XPath allows finding elements by text content
     * - shouldBe(visible) provides both waiting and assertion in one call
     */
    @Test
    @DisplayName("Should click Teaching and Guidance tab and display content (Selenide)")
    public void testViewTeachingAndGuidanceTabSelenide() {
        // Act: Step 1 - Navigate to People section
        $(PEOPLE_MENU_SELECTOR).click();
        
        // Act: Step 2 - Select José Reis
        selectJoseReis();
        
        // Act: Step 3 - Click on the "Ensino e Orientações" tab using XPath
        $(By.xpath(TEACHING_TAB_XPATH)).shouldBe(visible).click();
        
        // Assert: Verify that the teaching tab content is visible
        $(".supervision-container").shouldBe(visible);
        
        // Additional verification: Check URL contains teaching-related info
        String currentUrl = getUrl();
        assertTrue(currentUrl.contains("teaching") || currentUrl.contains("ensino"),
                   "Expected URL to contain teaching-related path, but got: " + currentUrl);
    }

    /**
     * Test: testCompleteUserStoryWorkflowSelenide - Comprehensive end-to-end test.
     * 
     * This is the main test that validates the complete UserStoryTest1 workflow using Selenide.
     * It mirrors exactly what the IstarIscte.side scenario does.
     * 
     * Scenario Steps:
     * 1. Navigate to base URL (done in setUp)
     * 2. Click People menu → navigateToPeople()
     * 3. Click José Reis → selectJoseReis()
     * 4. Click Ensino e Orientações → clickTeachingAndGuidanceTab()
     * 
     * This comprehensive test ensures all steps work together correctly
     * and validates the complete user journey.
     * 
     * Expected Result:
     * - User successfully navigates from home to José Reis' teaching page
     * - All page transitions occur without errors
     * - Final page displays teaching and guidance information
     * 
     * Selenide Benefits:
     * - No need for explicit waits - all handled automatically
     * - Shorter, more readable code
     * - Better error reporting
     */
    @Test
    @DisplayName("Should complete full UserStoryTest1 workflow successfully (Selenide)")
    public void testCompleteUserStoryWorkflowSelenide() {
        // Act & Assert: Step 1 - Navigate to People section
        $(PEOPLE_MENU_SELECTOR).shouldBe(clickable).click();
        
        String peoplePageUrl = getUrl();
        assertTrue(peoplePageUrl.contains("people"),
                   "Step 1 Failed: Navigation to People page unsuccessful. URL: " + peoplePageUrl);
        
        // Act & Assert: Step 2 - Select José Reis
        selectJoseReis();
        
        String joseReisProfileUrl = getUrl();
        assertNotEquals(peoplePageUrl, joseReisProfileUrl,
                        "Step 2 Failed: URL should change after selecting José Reis");
        assertTrue(joseReisProfileUrl.contains("authors"),
                   "Step 2 Failed: Expected URL to contain 'authors', but got: " + joseReisProfileUrl);
        
        // Act & Assert: Step 3 - Click Teaching and Guidance Tab
        $(By.xpath(TEACHING_TAB_XPATH)).shouldBe(clickable).click();
        
        String teachingPageUrl = getUrl();
        assertTrue(teachingPageUrl.contains("teaching"),
                   "Step 3 Failed: Expected URL to contain 'teaching', but got: " + teachingPageUrl);
        
        // Final verification: Confirm we're on the teaching page
        $(".supervision-container").shouldBe(visible);
    }

    /**
     * Test: testUserStoryNavigationSequenceSelenide - Tests navigation without deep assertions.
     * 
     * This test validates that all navigation steps complete without throwing exceptions,
     * ensuring the basic functionality of the workflow.
     * 
     * This is useful for smoke testing or quick validation of the workflow.
     * 
     * Expected Behavior:
     * - All clicks execute without errors
     * - No exceptions are thrown during navigation
     * - Page loads complete within reasonable time
     * 
     * Selenide Benefits:
     * - Automatic waits prevent timing issues
     * - Simpler syntax makes test more readable
     */
    @Test
    @DisplayName("Should execute full navigation sequence without errors (Selenide)")
    public void testUserStoryNavigationSequenceSelenide() {
        assertDoesNotThrow(() -> {
            $(PEOPLE_MENU_SELECTOR).click();
            selectJoseReis();
            $(By.xpath(TEACHING_TAB_XPATH)).click();
        }, "Navigation sequence should complete without exceptions");
    }

    /**
     * Test: testElementConditionsSelenide - Demonstrates Selenide condition methods.
     * 
     * This test showcases the powerful condition methods available in Selenide
     * that replace the need for explicit waits in most cases.
     * 
     * Selenide provides multiple condition methods:
     * - visible - element is displayed and can be interacted with
     * - clickable - element is clickable
     * - enabled - element is enabled
     * - exist - element exists in DOM
     */
    @Test
    @DisplayName("Should demonstrate Selenide condition methods (Selenide)")
    public void testElementConditionsSelenide() {
        // These conditions automatically wait for up to 4 seconds (default timeout)
        
        // Wait and verify People menu is visible
        $(PEOPLE_MENU_SELECTOR).shouldBe(visible);
        
        // Wait and verify People menu is clickable
        $(PEOPLE_MENU_SELECTOR).shouldBe(clickable);
        
        // Click and navigate
        $(PEOPLE_MENU_SELECTOR).click();
        
        // Verify José Reis link becomes visible (might not be visible initially)
        $(JOSE_REIS_SELECTOR).shouldBe(visible);
        
        // Verify it's clickable before clicking
        $(JOSE_REIS_SELECTOR).shouldBe(clickable);
        
        // Click on José Reis
        selectJoseReis();
        
        // Verify teaching tab becomes visible on the profile page
        $(By.xpath(TEACHING_TAB_XPATH)).shouldBe(visible);
    }

    /**
     * Test: testElementVisibilitySelenide - Demonstrates element visibility waiting.
     * 
     * This test demonstrates how Selenide handles waiting for elements to appear
     * during dynamic page loads.
     */
    @Test
    @DisplayName("Should handle element visibility with Selenide waiting (Selenide)")
    public void testElementVisibilitySelenide() {
        $(PEOPLE_MENU_SELECTOR).click();
        selectJoseReis();
        
        // Wait for tab to appear and be visible (with automatic retry)
        $(By.xpath(TEACHING_TAB_XPATH)).shouldBe(visible).click();
        
        // Wait for content to appear
        $(".supervision-container").shouldBe(visible);
        
        assertTrue(getUrl().contains("teaching"));
    }

    /**
     * Utility method: getUrl
     * 
     * Retrieves the current page URL using Selenide's executeJavaScript method.
     * This is a helper method for URL assertions in tests.
     * 
     * @return the current URL as a String
     */
    private String getUrl() {
        Object url = executeJavaScript("return window.location.href;");
        return url != null ? url.toString() : "";
    }

    private void selectJoseReis() {
        $(JOSE_REIS_SELECTOR).shouldBe(clickable).click();
        UserStory1.acceptAllCookiesIfPresent(WebDriverRunner.getWebDriver());
    }
}
