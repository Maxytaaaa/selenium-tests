package com.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SeleniumUITests {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.firefoxdriver().setup();
    }

    @BeforeEach
    public void setupTest() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }


    @Test
    @DisplayName("Перевірка заголовка головної сторінки DemoQA")
    public void testHomePageTitle() {
        driver.get("https://demoqa.com");
        String title = driver.getTitle();
        assertEquals("DEMOQA", title);
    }


    @Test
    @DisplayName("Банер на головній сторінці відображається")
    public void testBannerIsVisible() {
        driver.get("https://demoqa.com");
        WebElement banner = driver.findElement(By.className("banner-image"));
        assertTrue(banner.isDisplayed());
    }


    @Test
    @DisplayName("На головній сторінці є 6 категорій")
    public void testCategoriesCount() {
        driver.get("https://demoqa.com");
        List<WebElement> cards = driver.findElements(By.className("card-body"));
        assertEquals(6, cards.size());
    }


    @Test
    @DisplayName("Перехід на сторінку Elements працює")
    public void testElementsPageNavigation() {
        driver.get("https://demoqa.com");

        WebElement elementsCard = driver.findElement(
                By.xpath("//h5[text()='Elements']")
        );


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementsCard);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        elementsCard.click();

        wait.until(ExpectedConditions.urlContains("elements"));
        assertTrue(driver.getCurrentUrl().contains("elements"));
    }


    @Test
    @DisplayName("Text Box приймає введення даних")
    public void testTextBoxInput() {
        driver.get("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.id("userName"));
        fullName.sendKeys("Test User");

        assertEquals("Test User", fullName.getAttribute("value"));
    }


    @Test
    @DisplayName("Кнопка Submit на сторінці Text Box працює")
    public void testSubmitButton() {
        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("John Doe");
        driver.findElement(By.id("userEmail")).sendKeys("john@example.com");

        WebElement submitBtn = driver.findElement(By.id("submit"));


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);

        submitBtn.click();

        WebElement output = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("output"))
        );
        assertTrue(output.isDisplayed());
    }


    @Test
    @DisplayName("Чекбокси можна відмічати")
    public void testCheckboxFunctionality() {
        driver.get("https://demoqa.com/checkbox");

        WebElement expandBtn = driver.findElement(
                By.cssSelector("button[title='Toggle']")
        );
        expandBtn.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='Desktop']")
        ));

        assertTrue(driver.findElement(
                By.xpath("//span[text()='Desktop']")
        ).isDisplayed());
    }


    @Test
    @DisplayName("Радіо кнопки можна вибирати")
    public void testRadioButtons() {
        driver.get("https://demoqa.com/radio-button");

        WebElement yesRadio = driver.findElement(By.xpath("//label[@for='yesRadio']"));
        yesRadio.click();

        WebElement result = driver.findElement(By.className("text-success"));
        assertEquals("Yes", result.getText());
    }


    @Test
    @DisplayName("Веб таблиця відображається з даними")
    public void testWebTable() {
        driver.get("https://demoqa.com/webtables");

        List<WebElement> rows = driver.findElements(
                By.cssSelector(".rt-tbody .rt-tr-group")
        );

        assertTrue(rows.size() > 0);
    }


    @Test
    @DisplayName("Сторінка Forms відкривається")
    public void testFormsPageLoads() {
        driver.get("https://demoqa.com/automation-practice-form");


        assertTrue(driver.getCurrentUrl().contains("automation-practice-form"));


        WebElement form = driver.findElement(By.id("userForm"));
        assertTrue(form.isDisplayed());
    }
}