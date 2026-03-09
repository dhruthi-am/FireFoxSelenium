package com.example;

import org.openqa.selenium.By;          // <-- ADD THIS
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class App {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.gecko.driver", "/usr/local/bin/geckodriver");

        WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();

        driver.get("https://practicetestautomation.com/practice-test-login/");

        Thread.sleep(5000);

        driver.findElement(By.id("username")).sendKeys("student");
        Thread.sleep(5000);

        driver.findElement(By.id("password")).sendKeys("Password123");
        Thread.sleep(5000);

        driver.findElement(By.id("submit")).click();

        Thread.sleep(5000);

        driver.quit();
    }
}
