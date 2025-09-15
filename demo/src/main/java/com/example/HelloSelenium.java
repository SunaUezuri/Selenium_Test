package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HelloSelenium {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();

        driver.get("https://selenium.dev");
        // Thread.sleep(10000);
        driver.quit();

        System.err.println("Hello World!");

    }
}