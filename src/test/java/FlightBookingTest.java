import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlight() {
        driver.get("https://blazedemo.com/");
        Assert.assertEquals(driver.getTitle(), "BlazeDemo");

        new Select(driver.findElement(By.name("fromPort"))).selectByVisibleText("Boston");
        new Select(driver.findElement(By.name("toPort"))).selectByVisibleText("London");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        wait.until(ExpectedConditions.titleIs("BlazeDemo - reserve"));

        driver.findElement(By.xpath("//table/tbody/tr[1]//input[@type='submit']")).click();

        wait.until(ExpectedConditions.titleIs("BlazeDemo Purchase"));

        driver.findElement(By.id("inputName")).sendKeys("Olzhas");
        driver.findElement(By.id("address")).sendKeys("Mangilik El 55");
        driver.findElement(By.id("city")).sendKeys("Astana");
        driver.findElement(By.id("state")).sendKeys("Astana");
        driver.findElement(By.cssSelector("#zipCode")).sendKeys("010000");
        driver.findElement(By.cssSelector("#creditCardNumber")).sendKeys("4111111111111111");
        driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("Olzhas");
        driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();

        wait.until(ExpectedConditions.titleIs("BlazeDemo Confirmation"));
        Assert.assertEquals(driver.findElement(By.cssSelector("h1")).getText(),
                "Thank you for your purchase today!");
    }
}