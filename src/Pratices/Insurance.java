package Pratices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Insurance {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		//For Title
		Select Title = new Select(driver.findElement(By.id("user_title")));
		//index
		Title.selectByIndex(1);
		Thread.sleep(2000);
		driver.findElement(By.name("firstname")).sendKeys("pavanyadav");
		driver.findElement(By.name("lastname")).sendKeys("poleboina");
		driver.findElement(By.name("phone")).sendKeys("9014299682");
			
		//year
		Select year = new Select(driver.findElement(By.name("year")));
		//value
		year.selectByValue("1995");
		//month
		Select month = new Select(driver.findElement(By.name("month")));
	    //value
		month.selectByValue("7");
		//date
		Select date = new Select(driver.findElement(By.name("date")));
		//value
		date.selectByValue("10");
		driver.findElement(By.name("licencetype")).click();
		//licenceperiod
		Select licenceperoid = new Select(driver.findElement(By.id("user_licenceperiod")));
		//value
		licenceperoid.selectByValue("11");
		//occupation
		Select occupation = new Select(driver.findElement(By.name("occupation")));
		//value
		occupation.selectByValue("12");
		driver.findElement(By.name("street")).sendKeys("palvoncha");
		driver.findElement(By.name("city")).sendKeys("kothagudem");
		driver.findElement(By.name("county")).sendKeys("india");
		driver.findElement(By.name("post_code")).sendKeys("507115");
		driver.findElement(By.name("email")).sendKeys("Pa2@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Pavan123");
		driver.findElement(By.name("c_password")).sendKeys("Pavan123");
		driver.findElement(By.name("submit")).click();
		
		driver.findElement(By.id("email")).sendKeys("pa2@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Pavan123");
		driver.findElement(By.name("submit")).click();
		
		driver.findElement(By.id("ui-id-2")).click();
	}

}
