package com.example.nsw.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.ArrayList;

public class StampDutyPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public StampDutyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openStampDutyPage() {
        driver.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");
    }

    public void clickCheckOnline() {
        WebElement button = driver.findElement(By.xpath("//a[contains(.,'Check online')]"));
        button.click();

        // Switch to new tab if one opens
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    public void selectYesAndEnterAmount(String amount) {
        driver.findElement(By.xpath("//label[contains(.,'Yes')]")).click();

        WebElement input = driver.findElement(By.xpath(
                "//input[@id='purchasePrice' and @name='purchasePrice' and contains(@class, 'number-amount-positive') and @maxlength='13']"));
        input.clear();
        input.sendKeys(amount);
    }

    public void clickCalculate() {
        WebElement calc = driver
                .findElement(By.xpath("//button[normalize-space(.)='Calculate' or contains(.,'Calculate')]"));
        calc.click();
    }

    private void waitForCalculationModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h4[@class='modal-title' and normalize-space(.)='Calculation']")));
    }

    public String getPopupText() {
        waitForCalculationModal();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement popupRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[td[normalize-space(text())='Duty payable']]")));
        return popupRow.getText().trim();

    }

    public void assertCalculationModalValues() {
        waitForCalculationModal();

        WebElement Heading = driver
                .findElement(By.xpath("//h4[@class='modal-title' and normalize-space(.)='Calculation']"));
        WebElement CloseSign = driver.findElement(By.xpath("//span[@aria-hidden='true' and normalize-space(.)='×']"));
        WebElement SubHeading = driver
                .findElement(By.xpath("//h4[contains(normalize-space(.), 'Motor vehicle registration')]"));
        WebElement PrintSign = driver.findElement(By.xpath(
                "//i[contains(concat(' ', normalize-space(@class), ' '), ' fa-print ') and contains(concat(' ', normalize-space(@class), ' '), ' red ')]"));
        WebElement BlockHeading1 = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(concat(' ', normalize-space(@class), ' '), ' bold ') and normalize-space(.)='Details entered:']"));
        WebElement WhetherRegistered = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and normalize-space(.)='Is this registration for a passenger vehicle?']"));
        WebElement WhetherRegisteredResponse = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(concat(' ', normalize-space(@class), ' '), ' right ') and normalize-space(.)='Yes']"));
        WebElement PurchasePrice = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and normalize-space(.)='Purchase price or value']"));
        WebElement PurchasePriceResponse = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(concat(' ', normalize-space(@class), ' '), ' right ') and normalize-space(.)='$45,000.00']"));
        WebElement BlockHeading2 = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(concat(' ', normalize-space(@class), ' '), ' bold ') and normalize-space(.)='Result:']"));
        WebElement popup = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(normalize-space(.), 'Duty payable')]"));
        WebElement popup_amount = driver.findElement(By.xpath(
                "//td[contains(concat(' ', normalize-space(@class), ' '), ' focus ') and contains(concat(' ', normalize-space(@class), ' '), ' right ') and normalize-space(.)='$1,350.00']"));
        WebElement Note = driver.findElement(By.xpath(
                "//p[strong[contains(normalize-space(.) , 'Note:')] and contains(normalize-space(.), 'All amounts are in Australian dollars')]"));
        WebElement NoteStrong = driver.findElement(By.xpath("//strong[normalize-space(.)='Note:']"));
        WebElement ContactUs = driver.findElement(By.xpath(
                "//a[@href='https://www.revenue.nsw.gov.au/contact#accordion__link-428832-1' and normalize-space(.)='contact us']"));
        WebElement CloseButton = driver.findElement(
                By.xpath("//button[(@type='button' or contains(@class,'btn')) and normalize-space(.)='Close']"));

        assertTrue(Heading.isDisplayed(), "Calculation heading should be displayed");
        assertEquals("Calculation", Heading.getText().trim(), "Heading text mismatch");

        assertTrue(CloseSign.isDisplayed(), "Close sign should be visible");
        assertEquals("×", CloseSign.getText().trim(), "Close sign text mismatch");

        assertTrue(SubHeading.isDisplayed(), "Subheading should be displayed");
        assertTrue(SubHeading.getText().contains("Motor vehicle registration"), "Subheading text mismatch");

        assertTrue(PrintSign.isDisplayed(), "Print icon should be visible");

        assertTrue(BlockHeading1.isDisplayed(), "BlockHeading1 should be visible");
        assertEquals("Details entered:", BlockHeading1.getText().trim(), "BlockHeading1 text mismatch");

        assertTrue(WhetherRegistered.isDisplayed(), "WhetherRegistered label should be visible");
        assertEquals("Is this registration for a passenger vehicle?", WhetherRegistered.getText().trim(),
                "WhetherRegistered text mismatch");

        assertTrue(WhetherRegisteredResponse.isDisplayed(), "WhetherRegisteredResponse should be visible");
        assertEquals("Yes", WhetherRegisteredResponse.getText().trim(), "WhetherRegisteredResponse text mismatch");

        assertTrue(PurchasePrice.isDisplayed(), "PurchasePrice label should be visible");
        assertEquals("Purchase price or value", PurchasePrice.getText().trim(), "PurchasePrice text mismatch");

        assertTrue(PurchasePriceResponse.isDisplayed(), "PurchasePriceResponse should be visible");
        assertEquals("$45,000.00", PurchasePriceResponse.getText().trim(), "PurchasePriceResponse text mismatch");

        assertTrue(BlockHeading2.isDisplayed(), "BlockHeading2 should be visible");
        assertEquals("Result:", BlockHeading2.getText().trim(), "BlockHeading2 text mismatch");

        assertTrue(popup.isDisplayed(), "Result label (Duty payable) should be visible");
        assertTrue(popup.getText().contains("Duty payable"), "Duty payable label mismatch");

        assertTrue(popup_amount.isDisplayed(), "Popup amount should be visible");
        assertEquals("$1,350.00", popup_amount.getText().trim(), "Popup amount mismatch");

        assertTrue(Note.isDisplayed(), "Note paragraph should be visible");
        assertTrue(Note.getText().contains("All amounts are in Australian dollars"), "Note paragraph mismatch");

        assertTrue(NoteStrong.isDisplayed(), "Note strong element should be visible");
        assertEquals("Note:", NoteStrong.getText().trim(), "Note strong text mismatch");

        assertTrue(ContactUs.isDisplayed(), "Contact us link should be visible");
        assertEquals("contact us", ContactUs.getText().trim(), "Contact us text mismatch");

        assertTrue(CloseButton.isDisplayed(), "Close button should be visible");
        assertEquals("Close", CloseButton.getText().trim(), "Close button text mismatch");
    }
}