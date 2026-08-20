package tests;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import pages.*;
public class HospitalAppointmentTest{
    WebDriver driver;

    DepartmentPage dept;
    DoctorPage doc;
    AppointmentPage app;
    PatientPage patient;

    @BeforeMethod
    public void setup() throws Exception{
        driver = new ChromeDriver();
        driver.get("https://gurupatil0003.github.io/Hospital_booking/");

        dept = new DepartmentPage(driver);
        doc = new DoctorPage(driver);
        app = new AppointmentPage(driver);
        patient = new PatientPage(driver);
    }

    @Test
    public void hos() throws Exception{
        dept.SelectCardiology();
        Thread.sleep(2000);

        doc.doctor();
        Thread.sleep(2000);

        doc.clicknext();
        Thread.sleep(2000);

        app.date();
        Thread.sleep(2000);

        app.time();
        Thread.sleep(2000);

        app.nextapp();
        Thread.sleep(2000);

        patient.details();
        Thread.sleep(2000);

        patient.nextReview();
        Thread.sleep(2000);

        patient.conf();
        Thread.sleep(2000);
    }

    @AfterMethod
    public void quit() throws Exception{
        driver.quit();
    }

}