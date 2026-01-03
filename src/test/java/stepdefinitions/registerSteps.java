package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class registerSteps {
    WebDriver driver;

    //Efter varje scenario ska sidan stängas ner.
    @After
    public void tearDown() {
        driver.quit();
    }

    //Hjälpmetod för områden som behöver mer tid att hittas.
    private void waitAndClick(String css){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(2000));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(css))).click();

    }

    //Switch för olika browsers.
    @Given("I open this browser {string}")
    public void iOpenThis(String browser) {
        switch (browser) {
            case "edge":
                driver = new EdgeDriver();
                break;
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
        }
        //Förstora webbsidan maximalt.
        driver.manage().window().maximize();
    }

    @And("I open registration website {string}")
    public void iAmOnRegistrationWebsite(String url) {
        driver.get(url);
    }

    @When("I register valid information")
    public void iRegisterValidInformation() {
        driver.findElement(By.id("dp")).sendKeys("30/11/1993");
        driver.findElement(By.id("member_firstname")).sendKeys("Sebastian");
        driver.findElement(By.id("member_lastname")).sendKeys("Avdic");

        //Skapar en variabel email så att (email och confirm email blir samma)
        String email = "Sebbschool@outlook.com";
        //String email = "Sebbschool+"+System.currentTimeMillis()+"@outlook.com";
        driver.findElement(By.id("member_emailaddress")).sendKeys(email);
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(email);

        //Skapar en variabel password så att (password och confirm password blir samma)
        String password = "Hej1234";
        driver.findElement(By.id("signupunlicenced_password")).sendKeys(password);
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(password);

        //Använder min hjälpmetod här.
        waitAndClick("label[for='sign_up_25']");
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        driver.findElement(By.name("join")).click();
    }

        @Then("my account is successfully registered")
        public void myAccountIsSuccessfullyRegistered() {

            assertTrue(driver.findElement(By.cssSelector("a[href*='membership.basketballengland.co.uk']")).isDisplayed());
        }

    @When("I enter values in {string} {string} {string}")
    public void iEnterValuesIn(String lastname, String confirmPass, String terms) {
        driver.findElement(By.id("dp")).sendKeys("30/11/1993");
        driver.findElement(By.id("member_firstname")).sendKeys("Sebb");
        driver.findElement(By.id("member_lastname")).sendKeys(lastname);

        String email = "Sebbschool@outlook.com";
        //String email = "Sebbschool+"+System.currentTimeMillis()+"@outlook.com";
        driver.findElement(By.id("member_emailaddress")).sendKeys(email);
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(email);

        String password = "Hej1234";
        driver.findElement(By.id("signupunlicenced_password")).sendKeys(password);
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(confirmPass);

        //Skapar if-sats till min scenario outline terms.
        if (terms.equals("Yes"))driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        driver.findElement(By.name("join")).click();

    }

    @Then("I will receive this error {string}")
    public void iWillReceiveThisError(String field) {

        assertTrue(driver.findElement(By.cssSelector("[data-valmsg-for='"+field+"']")).isDisplayed());
    }

}
