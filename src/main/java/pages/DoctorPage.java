package pages;
import org.openqa.selenium.*;

public class DoctorPage {
    WebDriver driver;

    public DoctorPage(WebDriver driver) {
        this.driver = driver;
    }

    public void doctor(){
        driver.findElement(By.xpath("//h4[normalize-space(text())='Dr. Ananya Rao']/ancestor::div[contains(@class,'doctor')]")).click();
    }
    public void clicknext(){
        driver.findElement(By.id("doctornext")).click();
    }

}