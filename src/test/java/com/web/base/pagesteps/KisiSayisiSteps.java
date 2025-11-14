package com.web.base.pagesteps;

import com.thoughtworks.gauge.Step;
import com.web.base.utils.driver.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class KisiSayisiSteps {

    @Step("Oda ve yolcu bilgilerini seç, yaş belirle ve ara")
    public void configureSearchAndExecute() {

        WebDriverWait wait = new WebDriverWait(Driver.webDriver, Duration.ofSeconds(10));

        // === ADIM 8: Oda sayısını 2 yap ===
        By roomCountLocator = By.xpath("//*[@id='FocusTrap']/div/div[1]/div[2]/div[2]/div");
        By addRoomLocator = By.xpath("//*[@id='FocusTrap']/div/div[1]/div[2]/div[2]/button[2]");
        setValue(wait, roomCountLocator, addRoomLocator, "2");

        // === ADIM 9: Yetişkin sayısını 1 yap ===
        By adultCountLocator = By.xpath("//*[@id='FocusTrap']/div/div[1]/div[3]/div[2]/div");
        By addAdultLocator = By.xpath("//*[@id='FocusTrap']/div/div[1]/div[3]/div[2]/button[2]");
        setValue(wait, adultCountLocator, addAdultLocator, "1");


        // === ADIM 10: Yaş seçme dropdown'ını aç ===
        By ageDropdownLocator = By.xpath("//*[@id='FocusTrap']/div/div[2]/div[2]/ul/div/div/div/div/div/div/div/div/div/button");
        wait.until(ExpectedConditions.elementToBeClickable(ageDropdownLocator)).click();


        // === ADIM 11: Yaşı seç (GÜNCELLENDİ) ===
        // Önceki dinamik ID yerine 'data-testid' kullanarak stabil hale getirdik.
        // Bu, 6 yaş seçeneğini güvenilir bir şekilde bulur.
        By ageOptionLocator = By.xpath("//li[@data-testid='child-ages-dropdown-0-6']");

        // Açılır menüdeki 6 yaş elementinin tıklanabilir olmasını bekle
        wait.until(ExpectedConditions.elementToBeClickable(ageOptionLocator)).click();


        // === ADIM 12: Ara ve sonuçların yüklenmesini bekle ===
        By searchButtonLocator = By.xpath("//*[@id='Tabs-Container']/button");
        Driver.webDriver.findElement(searchButtonLocator).click();

        System.out.println("Arama butonuna tıklandı. Sonuç sayfası bekleniyor...");

        // !!! DEĞİŞTİR: "hotel-list-container" bir örnektir.
        // Arama sonuç sayfasında GÖRÜNEN bir elementin ID'sini veya XPath'ini buraya yazın.
        By resultsLocator = By.id("hotel-list-container"); // <- KENDİ SİTENİZE GÖRE DEĞİŞTİRİN

        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsLocator));
        System.out.println("Sonuç sayfası başarıyla yüklendi.");
    }

    /**
     * Bir değeri, hedef sayıya gelene kadar artırma butonuna basan yardımcı metot.
     */
    private void setValue(WebDriverWait wait, By countLocator, By buttonLocator, String targetValue) {
        int maxAttempts = 10;
        int attempts = 0;

        while (attempts < maxAttempts) {
            WebElement countElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countLocator));
            String currentCount = countElement.getText().trim();

            if (currentCount.equals(targetValue)) {
                System.out.println("Hedef değere ulaşıldı: " + targetValue);
                break;
            }

            Driver.webDriver.findElement(buttonLocator).click();
            attempts++;

            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        if (attempts == maxAttempts) {
            System.err.println("UYARI: " + countLocator + " elementi " + maxAttempts + " denemede " + targetValue + " değerine ulaşamadı.");
        }
    }
}