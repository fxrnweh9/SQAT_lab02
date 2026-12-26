import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginLogoutTest extends BaseTest {

    @Test
    public void loginAndLogout() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");

        driver.findElement(By.xpath("//input[@id='login-button']")).click();


        wait.until(ExpectedConditions.urlContains("inventory"));
        Assert.assertEquals(
                driver.findElement(By.cssSelector("span.title")).getText(), "Products");


        driver.findElement(By.id("react-burger-menu-btn")).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@id='logout_sidebar_link']"))).click();


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("login-button"))).isDisplayed());
    }
}