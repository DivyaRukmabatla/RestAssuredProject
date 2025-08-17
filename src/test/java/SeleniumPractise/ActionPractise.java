package SeleniumPractise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionPractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver wb = new ChromeDriver();
		wb.get("https://automationteststore.com/");
		wb.manage().window().maximize();
	    WebDriverWait wait = new WebDriverWait(wb,Duration.ofSeconds(15));
	    //I can't crreate object for By class becase 
	    //it is absract class methods inside it are static so use it with class name 
	    //Id is the method inisde by class
	    By filterTextBoxLocator = By.id("filter_keyword");
	    wb.findElement(filterTextBoxLocator);
	    WebElement filterTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(filterTextBoxLocator));
	    filterTextBox.sendKeys("Hello");
	    //Some browsers don't suppose send keys so use actions for composite key operations 
	    //filterTextBox.sendKeys(Keys.CONTROL,"a");
	    Actions act = new Actions(wb);
	    act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();//Select text
	    Thread.sleep(5000);
	    act.keyDown(Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL).perform();//Copy text 
	    Thread.sleep(5000);
	    act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();//paste text
        act.keyDown(Keys.SHIFT).sendKeys("DIvya").keyUp(Keys.SHIFT).perform();
        //hover my mouse on the element
        //once Ul found inside UL we found anchor tag a 
        By Apparel = By.xpath(" //ul[@class='nav-pills categorymenu']//a[contains(text(),\"Apparel\")]");
      
        act.moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(Apparel))).perform();
	}

}
