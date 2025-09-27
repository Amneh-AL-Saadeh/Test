package day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LunchBrowser {
    public static void main(String[] args) {
        // إعداد WebDriver لمتصفح Edge
        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();

        // فتح موقع معين (مثال: Google)
        driver.get("https://www.google.com");

        // طباعة عنوان الصفحة
        System.out.println("Page title is: " + driver.getTitle());

        // إغلاق المتصفح
        driver.quit();
    }
}
