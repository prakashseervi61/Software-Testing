package pages;
import org.openqa.selenium.*;

public class AppointmentPage {
    WebDriver driver;

    public AppointmentPage(WebDriver driver){
        this.driver=driver;
    }

    public void date(){
        driver.findElement(By.cssSelector(".date")).click();
    }
    public void time(){
        driver.findElement(By.cssSelector(".time:not(.booked")).click();
    }
    public void nextapp(){
        driver.findElement(By.id("dateNext")).click();
    }

}