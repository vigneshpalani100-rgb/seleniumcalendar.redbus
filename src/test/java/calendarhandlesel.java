import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class calendarhandlesel {

    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

//        driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
        driver.get("https://www.redbus.in/");
        // Open calendar input
        driver.findElement(By.xpath("//div[contains(@aria-label,'Select Date of Journey')]")).click();

        String expectedMonth = "October";
        String expectedYear="2027";
        String expectedDate="21";

        while(true){
            String actualmonthyear=driver.findElement(By.cssSelector(".monthYear___62118b")).getText();

            if(actualmonthyear.contains(expectedMonth) && actualmonthyear.contains(expectedYear))
            {
                break;
            } else {
                driver.findElement(By.xpath("//i[contains(@aria-label,'Next month')]")).click();
            }
            System.out.println(actualmonthyear);
        }
        // Select date
        List<WebElement> days = driver.findElements(By.xpath("//span[text()='" + expectedDate + "']"));
        for(WebElement day :days){
            if(day.isDisplayed()){
                day.click();
                System.out.println(day);
                break;

            }

        }
        System.out.println("Date selected successfully");

    }
}
