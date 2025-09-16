package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Wrapper;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    @Test
    public void testCase01() throws InterruptedException {


        WebElement name = driver.findElement(By.xpath("//input[@aria-describedby='i2 i3']"));
        String text = "Crio Learner";
        System.out.println("wait1 for 3 sec");
        Thread.sleep(3000);
        Wrappers.enterText(name, text);

        WebElement practicingAuomation = driver.findElement(By.xpath("//*[@aria-describedby='i7 i8']"));
        String practiceAutomationText = "I want to be the best QA Engineer! ";
        String epochTimeStr = Wrappers.getEpochTimeAsString();
        System.out.println("wait2 for 3 sec");
        Thread.sleep(3000);
        Wrappers.enterText(practicingAuomation, practiceAutomationText + " " + epochTimeStr);

        System.out.println("wait3 for 3 sec");
        Thread.sleep(3000);
        Wrappers.radioButton(driver, "0 - 2");

        System.out.println("wait4 for 3 sec");
        Thread.sleep(3000);
        Wrappers.checkBoxes(driver, "Java");
        Wrappers.checkBoxes(driver, "Selenium");
        Wrappers.checkBoxes(driver, "TestNG");

        WebElement dropDownElement = driver.findElement(By.xpath("//div[contains(@class,'DEh1R')]"));
        System.out.println("wait5 for 3 sec");
        Thread.sleep(3000);
        Wrappers.clickOnElement(driver, dropDownElement);
        Wrappers.dropDownClick(driver, "Mr");

        WebElement dateField = driver.findElement(By.xpath("//*[@type='date']"));
        System.out.println("wait6 for 3 sec");
        Thread.sleep(3000);
        String dateSevenDaysAgo = Wrappers.getDaysSevenDaysAgo(7);
        Wrappers.enterText(dateField, dateSevenDaysAgo);

        WebElement hour = driver.findElement(By.xpath("//*[@aria-label='Hour']"));
        Wrappers.enterText(hour, "07");

        WebElement minutes = driver.findElement(By.xpath("//*[@aria-label='Minute']"));
        Wrappers.enterText(minutes, "30");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement submit  = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Submit']")));
        Wrappers.clickOnElement(driver, submit);

        System.out.println("wait7 for 3 sec");
        Thread.sleep(3000);

        
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='vHW8K']")));
        System.out.println(successMessage.getText());

    }

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        ;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }

}