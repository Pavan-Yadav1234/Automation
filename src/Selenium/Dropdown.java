package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		WebDriver driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		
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

		
			}

}
