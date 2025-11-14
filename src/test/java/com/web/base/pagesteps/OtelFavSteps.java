package com.web.base.pagesteps;

import com.thoughtworks.gauge.Step;
import com.web.base.utils.driver.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class OtelFavSteps {

    /**
     * Bu step, "KisiSayisiSteps" deki "Ara" butonuna tıklandıktan sonra çalışır.
     * Önce "Süper Teklifler" butonuna basar, listenin yenilenmesini bekler,
     * en üstteki oteli seçer ve onaylama adımlarına devam eder.
     */
    @Step("Süper Teklifler'i seç, ilk oteli seç ve onayla")
    public void filterAndSelectHotel() {

        // === ADIM 1: "Süper Teklifler" Butonuna Tıkla ===
        // Not: Butonun yüklenmesi için 2 saniye bekleme
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        // "Süper Teklifler!" butonunu data-element-name kimliği ile buluyoruz.
        By superTekliflerButton = By.xpath("//button[@data-element-name='search-sort-secret-deals']");
        Driver.webDriver.findElement(superTekliflerButton).click();
        System.out.println("'Süper Teklifler' butonuna tıklandı.");


        // === ADIM 2: 10 Saniye Bekle ===
        // İsteğiniz üzerine 10 saniye kör bekleme.
        System.out.println("Listenin yeniden sıralanması 10 saniye bekleniyor...");
        try { Thread.sleep(10000); } catch (InterruptedException e) {}


        // === ADIM 3: En Üstteki Otele Tıkla (YENİ ADIM) ===
        // 10 saniye beklendi, şimdi en üstteki otele (verdiğiniz HTML) tıklanıyor.
        System.out.println("Sıralama tamamlandı. En üstteki otel seçiliyor...");

        // Bu XPath, listenin en üstündeki (li[1]) otel kartını temsil eder.
        By firstHotelLocator = By.xpath("//*[@id='contentContainer']/ol/li[1]");

        String originalWindowHandle = Driver.webDriver.getWindowHandle();

        WebElement firstHotel = Driver.webDriver.findElement(firstHotelLocator);
        firstHotel.click();
        System.out.println("En üstteki otele tıklandı.");


        // === ADIM 4: Yeni Sekmeye Geçiş ===
        // Yeni sekmenin açılması için 2 saniye kör bekleme
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        for (String windowHandle : Driver.webDriver.getWindowHandles()) {
            if (!originalWindowHandle.equals(windowHandle)) {
                Driver.webDriver.switchTo().window(windowHandle);
                System.out.println("Yeni otel detay sekmesine geçildi.");
                break;
            }
        }

        // === ADIM 5: Son Butonu Onayla ===
        // Yeni sekmedeki butonun yüklenmesi için 3 saniye kör bekleme
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        // Not: Bu XPath'in (property-critical-root...) kırılgan olduğunu unutmayın.
        By finalButtonLocator = By.xpath("//*[@id='property-critical-root']/div/div[4]/div[1]/div[1]/div[2]/button");
        WebElement finalButton = Driver.webDriver.findElement(finalButtonLocator);
        finalButton.click();

        System.out.println("BAŞARILI: Test tamamlandı, son buton bulundu ve tıklandı.");
    }
}