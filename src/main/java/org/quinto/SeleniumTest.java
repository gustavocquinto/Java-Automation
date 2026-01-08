package org.quinto;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.security.Key;
import java.time.Duration;


public class SeleniumTest {

    @Test
    public void teste(){
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.google.com/");

        WebElement input = driver.findElement((By.cssSelector("textarea")));
        input.sendKeys("teste");
        input.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.titleIs("teste - Pesquisa Google"));

        String tituloPagina = driver.getTitle();
        assert tituloPagina.equals("teste - Pesquisa Google");
    }
}
