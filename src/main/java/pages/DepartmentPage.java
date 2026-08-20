package pages;
import org.openqa.selenium.*;

public class DepartmentPage {
    WebDriver driver;

    public DepartmentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void SelectCardiology(){
        driver.findElement(By.cssSelector(".department[data-dept='Cardiology']")).click();
    }
}