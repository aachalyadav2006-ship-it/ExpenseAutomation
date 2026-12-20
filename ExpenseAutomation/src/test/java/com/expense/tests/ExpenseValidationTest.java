package com.expense.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

import org.testng.Assert;
import org.testng.annotations.*;

public class ExpenseValidationTest {

    WebDriver driver;

    String websiteURL =
        "file:///C:/Users/Admin/eclipse-workspace/ExpenseManagementSystem/Web/index.html";

    @BeforeMethod
    public void openWebsite() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(websiteURL);
    }

    // Helper method to fill valid details
    public void fillValidDetails() {

        driver.findElement(By.id("expenseName"))
              .sendKeys("Lunch");

        driver.findElement(By.id("amount"))
              .sendKeys("100");

        driver.findElement(By.id("category"))
              .sendKeys("Food");

        driver.findElement(By.id("date"))
              .sendKeys("2026-12-20");

        driver.findElement(By.id("payment"))
              .sendKeys("UPI");
    }

    // Test 1: Expense Name Validation
    @Test
    public void expenseNameValidationTest() {

        driver.findElement(By.id("amount")).sendKeys("100");

        driver.findElement(By.id("category")).sendKeys("Food");

        driver.findElement(By.id("date")).sendKeys("2026-12-20");

        driver.findElement(By.id("payment")).sendKeys("UPI");

        driver.findElement(By.id("submitBtn")).click();

        Boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript(
                    "return document.getElementById('expenseForm').checkValidity();"
                );

        Assert.assertFalse(valid,
                "Empty expense name should be rejected.");

        System.out.println("Expense name validation passed.");
    }

    // Test 2: Amount Validation
    @Test
    public void amountValidationTest() {

        driver.findElement(By.id("expenseName"))
              .sendKeys("Lunch");

        driver.findElement(By.id("amount"))
              .sendKeys("0");

        driver.findElement(By.id("category"))
              .sendKeys("Food");

        driver.findElement(By.id("date"))
              .sendKeys("2026-12-20");

        driver.findElement(By.id("payment"))
              .sendKeys("UPI");

        driver.findElement(By.id("submitBtn")).click();

        Boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript(
                    "return document.getElementById('expenseForm').checkValidity();"
                );

        Assert.assertFalse(valid,
                "Zero amount should be rejected.");

        System.out.println("Amount validation passed.");
    }

    // Test 3: Date Field Validation
    @Test
    public void dateValidationTest() {

        driver.findElement(By.id("expenseName"))
              .sendKeys("Lunch");

        driver.findElement(By.id("amount"))
              .sendKeys("100");

        driver.findElement(By.id("category"))
              .sendKeys("Food");

        driver.findElement(By.id("payment"))
              .sendKeys("UPI");

        driver.findElement(By.id("submitBtn")).click();

        Boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript(
                    "return document.getElementById('expenseForm').checkValidity();"
                );

        Assert.assertFalse(valid,
                "Empty date should be rejected.");

        System.out.println("Date validation passed.");
    }

    // Test 4: Incomplete Form Submission
    @Test
    public void incompleteFormTest() {

        driver.findElement(By.id("expenseName"))
              .sendKeys("Lunch");

        driver.findElement(By.id("amount"))
              .sendKeys("100");

        driver.findElement(By.id("submitBtn")).click();

        int rows = driver.findElements(
                By.cssSelector("#expenseList tr")).size();

        Assert.assertEquals(rows, 0,
                "Incomplete expense should not be added.");

        System.out.println("Incomplete form validation passed.");
    }

    // Test 5: Success Message Verification
    @Test
    public void successMessageTest() {

        fillValidDetails();

        driver.findElement(By.id("submitBtn")).click();

        String message = driver.findElement(
                By.id("message")).getText();

        Assert.assertEquals(message,
                "Expense added successfully!");

        System.out.println("Success message verification passed.");
    }

    @AfterMethod
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}
