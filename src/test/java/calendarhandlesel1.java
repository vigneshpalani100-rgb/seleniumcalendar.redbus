import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class calendarhandlesel1 {
    WebDriver driver=null;
    @BeforeMethod
    public void cals() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void setup() {
//        driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
        driver.get("https://www.redbus.in/");
        // Open calendar input
        driver.findElement(By.xpath("//div[contains(@aria-label,'Select Date of Journey')]")).click();

        String expectedMonth = "October";
        String expectedYear = "2027";
        String expectedDate = "21";

        while (true) {
            String actualmonthyear = driver.findElement(By.cssSelector(".monthYear___62118b")).getText();

            if (actualmonthyear.contains(expectedMonth) && actualmonthyear.contains(expectedYear)) {
                break;
            } else {
                driver.findElement(By.xpath("//i[contains(@aria-label,'Next month')]")).click();
            }
            System.out.println(actualmonthyear);
        }
        // Select date
        List<WebElement> days = driver.findElements(By.xpath("//span[text()='" + expectedDate + "']"));
        for (WebElement day : days) {
            if (day.isDisplayed()) {
                day.click();
                System.out.println(day);
                break;

            }

        }
        System.out.println("Date selected successfully");
    }

    @AfterMethod
    public void teardown(){
        driver.quit();
    }
}
