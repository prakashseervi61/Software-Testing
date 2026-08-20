package pages;
import org.openqa.selenium.*;

public class PatientPage {
    WebDriver driver;

    public PatientPage(WebDriver driver){
        this.driver=driver;
    }
    public void details(){
        driver.findElement(By.id("patientName")).sendKeys("Prakash");
        driver.findElement(By.id("phone")).sendKeys("7894561230");
        driver.findElement(By.id("email")).sendKeys("prakash@gmail.com");
        driver.findElement(By.id("dob")).sendKeys("20/01/2012");
        driver.findElement(By.id("gender")).sendKeys("Male");
        driver.findElement(By.id("patientType")).sendKeys("New patient");
        driver.findElement(By.id("reason")).sendKeys("fever");

    }
    public void nextReview(){
        driver.findElement(By.id("patientNext")).click();
    }

    public void conf(){
        driver.findElement(By.id("patientConf")).click();
    }
}
