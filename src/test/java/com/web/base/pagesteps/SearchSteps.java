package com.web.base.pagesteps;

import com.thoughtworks.gauge.Step;
import com.web.base.pages.ExamplePage;
import com.web.base.utils.driver.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchSteps {
    @Step("Antalya için arama")
    public void searchCity() {

        Driver.webDriver.findElement(By.cssSelector("button[data-element-name='prominent-app-download-floating-button']")).click();
        // Şehri yaz
        Driver.webDriver.findElement(By.xpath("//input[@id='textInput']")).sendKeys("Antalya");

        // Dropdown dinamik geldiği için biraz bekle
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // İlk suggestion'a tıkla
        Driver.webDriver.findElement(By.xpath("//ul[contains(@class, 'AutocompleteList')]/li[1]")).click();
    }

    @Step("Tarihleri seç")
    public void searchCity2() {
        String month = "Temmuz 2026";
        //String dayone= "1";
        //String daytwo= "6";
        while (true) {
            String currentmonth = Driver.webDriver.findElement(By.xpath("//div[@class='DayPicker-Caption DayPicker-Caption-Wide']")).getText();
            if (currentmonth.equals(month)) {
                break;
            }
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Driver.webDriver.findElement(By.cssSelector("button[data-selenium='calendar-next-month-button']")).click();
        }
        Driver.webDriver.findElement(By.xpath("//span[@data-selenium-date='2026-07-01']")).click();
        Driver.webDriver.findElement(By.xpath("//span[@data-selenium-date='2026-07-06']")).click();
        //Driver.webDriver.findElement(By.xpath("//span[@class='PriceSurgePicker-Day__label PriceSurgePicker-Day__label--wide']"));
    }

}