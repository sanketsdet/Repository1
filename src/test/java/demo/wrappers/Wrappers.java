package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void enterText(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void radioButton(WebDriver driver, String experienceRange) {
        try {
            List<WebElement> experiencesRadioButtons = driver.findElements(By.xpath("//*[@class='nWQGrd zwllIb']"));
            for (WebElement experience : experiencesRadioButtons) {
                if (experience.getText().equals(experienceRange)) {
                    experience.click();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkBoxes(WebDriver driver, String text) {
        try {
            List<WebElement> languageElements = driver
                    .findElements(By.xpath("//*[@class='aDTYNe snByac n5vBHf OIC90c']"));
            for (WebElement language : languageElements) {
                String languageText = language.getText().trim();
                if (languageText.equalsIgnoreCase(text.trim())) {
                    language.click();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void dropDownClick(WebDriver driver, String dropDownValue) {
        try {
            Thread.sleep(2000);
            List<WebElement> prefixNameElements = driver
                    .findElements(By.xpath("//div[@role='option']//span[not(contains(text(),'Choose'))]"));
            for (WebElement prefixName : prefixNameElements) {
                String prefixText = prefixName.getText().trim();
                if (prefixText.equalsIgnoreCase(dropDownValue.trim())) {
                    prefixName.click();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getDaysSevenDaysAgo(int days) {
        LocalDate date = LocalDate.now().minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = date.format(formatter);
        return formattedDate;
    }

    public static String getEpochTimeAsString() {
        long epochTime = System.currentTimeMillis() / 1000;
        String epochTimeString = String.valueOf(epochTime);
        return epochTimeString;
    }

    public static void clickOnElement(ChromeDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click()", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
