import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void searchArticle() {
        driver.get("https://www.wikipedia.org/");

        driver.findElement(By.id("searchInput")).sendKeys("Selenium (software)");

        driver.findElement(By.cssSelector("button[type='submit']")).click();


        String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[@id='firstHeading']"))).getText();

        Assert.assertTrue(heading.contains("Selenium"), "Заголовок: " + heading);
    }
}