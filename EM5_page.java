package em5_page;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class EM5_page {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement login;
	
	@FindBy(xpath="//*[@id=\"CustomerEmail\"]")
	WebElement email;
	
	@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
	WebElement pass;
	
	@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement signin;
	
	@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]")
	WebElement coll;
	
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	WebElement firstcoll;
	
	@FindBy(xpath="//*[@id=\"GNIp_g0Z0O/themes/prestige/main__0__liquid-5f2863a3-c60f-273f-3e00-97a20eebf5ff\"]/div/div[2]/div/div[2]/div/div/div[1]/div/button")
	WebElement sort;
	
	@FindBy(xpath="//*[@id=\"sort-option-3\"]/button")
	WebElement drop;
	
	@FindBy(xpath="//*[@id=\"7937247019062\"]/div[1]/div[2]/div/div/div[2]/button")
	WebElement addcart;
	
	@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[2]/a")
	WebElement sub;
	
	@FindBy(xpath="//*[@id=\"shopify-section-private-em5-category\"]/div/div/div[1]/div[2]/div[2]/form/input[2]")
	WebElement cart;
	
	
	
	public EM5_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);	}
	
	
	
	public void title()
	{
		String curr=driver.getTitle();
		String act="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		Assert.assertEquals(act, curr);
				
	}
	
	public void loginicon()
	{
		login.click();
		email.sendKeys("Demouserbot07@gmail.com");
		pass.sendKeys("123123");
		signin.click();
		String cururl=driver.getCurrentUrl();
		String act="https://www.houseofem5.com/";
		Assert.assertTrue(cururl!=act, "login success");
		
		Assert.assertFalse(cururl==act, "Credentials invalid");
		
	}
	
	
	
	public void collchecks()
	{
		Actions ob=new Actions(driver);
		ob.moveToElement(coll).perform();
		firstcoll.click();
	}
	
	public void dropdown()
	{
		Select obj=new Select(drop);
		obj.selectByVisibleText("Price descending");
		drop.click();
		
	}
	
	public void dropdownsort()
	{
		sort.click();
		drop.click();
		
	}
	
	public void newarrv() throws InterruptedException
	{
		//driver.navigate().back();
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		addcart.click();
	}
	
	public void subscr()
	{
		
	}
	
	public void home() throws InterruptedException
	{
		driver.navigate().to("https://www.houseofem5.com/");
		sub.click();
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		cart.click();
		
	}	
	
	public void scshort() throws IOException
	{
		File page=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(page, new File("./screenshort/cart.png"));
	}

}
	

