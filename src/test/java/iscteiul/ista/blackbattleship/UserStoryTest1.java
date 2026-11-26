package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

import java.time.Duration;

/**
 * UserStoryTest1 - Page Test Class
 * 
 * This JUnit test class validates the UserStoryTest1 scenario which tests the following user workflow:
 * 
 * Scenario: User accesses istar.iscte-iul.pt to view José Reis' teaching information
 * 
 * Steps:
 * 1. Open browser and navigate to https://istar.iscte-iul.pt
 * 2. Set window size to 1282x693
 * 3. Click on the "People" menu item in the main navigation
 * 4. Select José Reis (40th employee) from the employee list
 * 5. Click on the "Ensino e Orientações" (Teaching and Guidance) tab
 * 
 * Expected Result:
 * The user should be able to successfully navigate to José Reis' profile page
 * and view his teaching and guidance information.
 * 
 * The test class follows best practices by:
 * - Using the Page Object Model (POM) pattern via the UserStory1 class
 * - Encapsulating all web element interactions through high-level methods
 * - Separating test logic from element locators and implementation details
 * - Using JUnit 5 (Jupiter) annotations for test lifecycle management
 * - Implementing proper setUp() and tearDown() methods for WebDriver management
 * - Adding comprehensive assertions to validate expected behavior
 * - Using @DisplayName for clear, readable test names
 * 
 * @author BlackBattleship Team
 * @version 1.0
 */
public class UserStoryTest1 {
    
    /** WebDriver instance for browser automation */
    private WebDriver driver;
    
    /** UserStory1 Page Object instance */
    private UserStory1 userStory1;
    
    /** Base URL for the istar.iscte-iul.pt website */
    private static final String BASE_URL = "https://istar.iscte-iul.pt";
    
    /** Expected window size width */
    private static final int WINDOW_WIDTH = 1282;
    
    /** Expected window size height */
    private static final int WINDOW_HEIGHT = 693;

    /**
     * setUp method - Runs before each test.
     * 
     * This method performs the following initialization steps:
     * - Creates a new ChromeDriver instance for browser automation
     * - Maximizes the browser window to ensure all page elements are visible
     * - Sets implicit wait timeout to 10 seconds for WebDriver element searches
     * - Navigates to the base URL (https://istar.iscte-iul.pt)
     * - Instantiates the UserStory1 Page Object with the WebDriver
     * 
     * The @BeforeEach annotation ensures this method runs before each test method,
     * providing a fresh browser instance for each test.
     * 
     * This setup mirrors the first steps in the IstarIscte.side scenario:
     * - "open /" command
     * - "setWindowSize 1282x693" command
     */
    @BeforeEach
    public void setUp() {
        // Initialize ChromeDriver instance
        driver = new ChromeDriver();
        
        // Maximize browser window to ensure all elements are visible
        driver.manage().window().maximize();
        
        // Set implicit wait timeout to 10 seconds for element searches
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Navigate to the base URL
        driver.get(BASE_URL);
        
        // Initialize the Page Object with the WebDriver instance
        userStory1 = new UserStory1(driver);
    }

    /**
     * tearDown method - Runs after each test.
     * 
     * This method performs cleanup operations:
     * - Closes the WebDriver and all associated browser windows
     * - Releases resources to prevent memory leaks
     * 
     * The @AfterEach annotation ensures this method runs after each test method,
     * regardless of whether the test passed or failed.
     * 
     * Proper cleanup is essential for:
     * - Test isolation (no state carries over between tests)
     * - Resource management (preventing resource exhaustion)
     * - Reproducibility (each test starts with a clean state)
     */
    @AfterEach
    public void tearDown() {
        // Quit the WebDriver and close all browser windows
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Test: testNavigateToPeopleMenu - Validates navigation to the People section.
     * 
     * This test verifies that the user can successfully navigate to the People section
     * by clicking the "People" menu item in the main navigation bar.
     * 
     * Test Steps:
     * 1. Click on the "People" menu link
     * 2. Wait for page load (allow 2 seconds for navigation)
     * 3. Verify that the current URL contains "people"
     * 
     * Expected Behavior:
     * - The People menu item becomes clickable
     * - Page redirects to the people/employees page
     * - URL changes to include "people" path
     * 
     * Test Data:
     * - URL: https://istar.iscte-iul.pt/people/
     * - Expected URL pattern: Contains "people"
     * 
     * @throws org.openqa.selenium.TimeoutException if People link is not clickable
     */
    @Test
    @DisplayName("Should navigate to People section by clicking menu")
    public void testNavigateToPeopleMenu() {
        // Act: Navigate to the People section
        userStory1.navigateToPeople();
        
        // Allow page to load
        sleepThread(2000);
        
        // Assert: Verify the current URL contains "people"
        String currentUrl = userStory1.getCurrentUrl();
        assertTrue(currentUrl.contains("people"), 
                   "Expected URL to contain 'people', but got: " + currentUrl);
    }

    /**
     * Test: testSelectJoseReis - Validates selection of José Reis from the employee list.
     * 
     * This test verifies that the user can successfully select José Reis from the
     * employee list and navigate to his profile page.
     * 
     * Test Steps:
     * 1. Navigate to the People section
     * 2. Wait for the employee list to load (2 seconds)
     * 3. Click on José Reis (40th employee in the list)
     * 4. Wait for his profile page to load (2 seconds)
     * 5. Verify that the URL has changed to his profile page
     * 
     * Expected Behavior:
     * - José Reis link is found in the employee list
     * - Clicking the link navigates to his profile
     * - URL contains "authors" or "jose-vicente-pereira-dos-reis"
     * 
     * Test Data:
     * - Employee: José Vicente Pereira dos Reis (40th in list)
     * - Expected URL pattern: Contains "authors"
     * 
     * @throws org.openqa.selenium.TimeoutException if José Reis link is not clickable
     */
    @Test
    @DisplayName("Should select José Reis and navigate to his profile")
    public void testSelectJoseReis() {
        // Act: Step 1 - Navigate to People section
        userStory1.navigateToPeople();
        sleepThread(2000);
        
        // Store URL before selection
        String peoplePageUrl = userStory1.getCurrentUrl();
        
        // Act: Step 2 - Select José Reis
        userStory1.selectJoseReis();
        sleepThread(2000);
        
        // Assert: Verify URL has changed to profile page
        String profilePageUrl = userStory1.getCurrentUrl();
        assertNotEquals(peoplePageUrl, profilePageUrl,
                        "URL should change after selecting José Reis");
        
        assertTrue(profilePageUrl.contains("authors") || profilePageUrl.contains("jose-vicente"),
                   "Expected URL to contain 'authors' or 'jose-vicente', but got: " + profilePageUrl);
    }

    /**
     * Test: testViewTeachingAndGuidanceTab - Validates viewing of teaching information.
     * 
     * This test verifies that the user can successfully click on the "Ensino e Orientações"
     * (Teaching and Guidance) tab and view José Reis' teaching information.
     * 
     * Test Steps:
     * 1. Navigate to the People section
     * 2. Select José Reis from the employee list
     * 3. Click on the "Ensino e Orientações" tab
     * 4. Wait for the teaching content to load
     * 5. Verify that the teaching tab content is visible
     * 
     * Expected Behavior:
     * - The "Ensino e Orientações" tab becomes clickable
     * - After clicking, the teaching information is displayed
     * - Page shows José Reis' courses, teaching activities, and mentoring information
     * 
     * Test Data:
     * - Tab: Ensino e Orientações (Teaching and Guidance)
     * - Expected element: teaching supervision container
     * 
     * @throws org.openqa.selenium.TimeoutException if teaching tab is not clickable
     */
    @Test
    @DisplayName("Should click Teaching and Guidance tab and display content")
    public void testViewTeachingAndGuidanceTab() {
        // Act: Step 1 - Navigate to People section
        userStory1.navigateToPeople();
        sleepThread(2000);
        
        // Act: Step 2 - Select José Reis
        userStory1.selectJoseReis();
        sleepThread(2000);
        
        // Act: Step 3 - Click on the "Ensino e Orientações" tab
        userStory1.clickTeachingAndGuidanceTab();
        sleepThread(2000);
        
        // Assert: Verify that the teaching tab content is visible
        By teachingTabContent = By.cssSelector(".supervision-container");
        boolean isTeachingTabVisible = userStory1.waitForElementVisibility(teachingTabContent);
        
        assertTrue(isTeachingTabVisible,
                   "Expected the Teaching and Guidance tab content to be visible");
        
        // Additional verification: Check that page title or URL contains teaching-related info
        String currentUrl = userStory1.getCurrentUrl();
        assertTrue(currentUrl.contains("teaching") || currentUrl.contains("ensino"),
                   "Expected URL to contain teaching-related path, but got: " + currentUrl);
    }

    /**
     * Test: testCompleteUserStoryWorkflow - Comprehensive end-to-end test.
     * 
     * This is the main test that validates the complete UserStoryTest1 workflow.
     * It mirrors exactly what the IstarIscte.side scenario does:
     * 
     * Scenario Steps:
     * 1. open / → Navigates to base URL (done in setUp)
     * 2. setWindowSize 1282x693 → Window is maximized in setUp
     * 3. click People menu → navigateToPeople()
     * 4. click José Reis → selectJoseReis()
     * 5. click Ensino e Orientações → clickTeachingAndGuidanceTab()
     * 
     * This comprehensive test ensures all steps work together correctly
     * and validates the complete user journey.
     * 
     * Expected Result:
     * - User successfully navigates from home to José Reis' teaching page
     * - All page transitions occur without errors
     * - Final page displays teaching and guidance information
     * 
     * @throws org.openqa.selenium.TimeoutException if any element interaction times out
     */
    @Test
    @DisplayName("Should complete full UserStoryTest1 workflow successfully")
    public void testCompleteUserStoryWorkflow() {
        // Act & Assert: Step 1 - Navigate to People section
        userStory1.navigateToPeople();
        sleepThread(2000);
        
        String peoplePageUrl = userStory1.getCurrentUrl();
        assertTrue(peoplePageUrl.contains("people"),
                   "Step 1 Failed: Navigation to People page unsuccessful. URL: " + peoplePageUrl);
        
        // Act & Assert: Step 2 - Select José Reis
        userStory1.selectJoseReis();
        sleepThread(2000);
        
        String joseReisProfileUrl = userStory1.getCurrentUrl();
        assertNotEquals(peoplePageUrl, joseReisProfileUrl,
                        "Step 2 Failed: URL should change after selecting José Reis");
        assertTrue(joseReisProfileUrl.contains("authors"),
                   "Step 2 Failed: Expected URL to contain 'authors', but got: " + joseReisProfileUrl);
        
        // Act & Assert: Step 3 - Click Teaching and Guidance Tab
        userStory1.clickTeachingAndGuidanceTab();
        sleepThread(2000);
        
        String teachingPageUrl = userStory1.getCurrentUrl();
        assertTrue(teachingPageUrl.contains("teaching"),
                   "Step 3 Failed: Expected URL to contain 'teaching', but got: " + teachingPageUrl);
        
        // Final verification: Confirm we're on the teaching page
        By teachingContent = By.cssSelector(".supervision-container");
        boolean teachingContentExists = userStory1.waitForElementPresence(teachingContent);
        assertTrue(teachingContentExists,
                   "Final Step Failed: Teaching content should be present on page");
    }

    /**
     * Test: testUserStoryNavigationSequence - Tests the navigation without deep assertions.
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
     */
    @Test
    @DisplayName("Should execute full navigation sequence without errors")
    public void testUserStoryNavigationSequence() {
        assertDoesNotThrow(() -> {
            userStory1.navigateToPeople();
            sleepThread(2000);
            
            userStory1.selectJoseReis();
            sleepThread(2000);
            
            userStory1.clickTeachingAndGuidanceTab();
            sleepThread(2000);
        }, "Navigation sequence should complete without exceptions");
    }

    /**
     * Utility method: sleepThread
     * 
     * Pauses test execution for a specified duration.
     * This is used to allow page loads and animations to complete.
     * 
     * Note: In production code, explicit waits (WebDriverWait) should be preferred
     * over thread sleep. However, this is acceptable in test code for simple timing.
     * 
     * The explicit waits are already used in the UserStory1 class methods,
     * but this additional sleep ensures that JavaScript rendering and transitions are complete.
     * 
     * @param milliseconds the number of milliseconds to sleep
     */
    private void sleepThread(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            // Restore the interrupted status
            Thread.currentThread().interrupt();
        }
    }
}
