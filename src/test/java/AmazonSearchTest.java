import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AmazonSearchTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testSearchComputer() throws InterruptedException {
        driver.get("https://www.amazon.com/");
        System.out.println(" S-a deschis Amazon.");


        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("twotabsearchtextbox")
        ));


        searchBox.sendKeys("computer");
        searchBox.sendKeys(Keys.ENTER);
        System.out.println(" A căutat 'computer'.");


        List<WebElement> results = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']")
        ));

        Assertions.assertFalse(results.isEmpty(), " Nu s-au găsit rezultate!");
        System.out.println(" Au fost afișate " + results.size() + " rezultate.");


        Thread.sleep(10000);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println(" Browserul a fost închis automat după 10 secunde.");
        }
    }
}
