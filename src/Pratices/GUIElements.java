package Pratices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class GUIElements {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/\r\n");
		driver.manage().window().maximize();
		driver.findElement(By.id("name")).sendKeys("pavan");
		driver.findElement(By.id("email")).sendKeys("pa2000@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9014299682");
		driver.findElement(By.id("textarea")).sendKeys("Danthelabora(V),H-N=1-115,Palvanca(M),Kothagudem(D)");
		driver.findElement(By.name("gender")).click();
		//Country
		Select Country = new Select(driver.findElement(By.id("country")));
		//visible 	
		Country.selectByVisibleText("India");
		//colors
		Select Colors =  new Select(driver.findElement(By.id("colors")));
		//visible
		Colors.selectByVisibleText("Blue");
		//Shortlist
		Select Shortlist = new Select(driver.findElement(By.id("animals")));
		//visible
		Shortlist.selectByVisibleText("Lion");
		
		driver.findElement(By.id("sunday")).click();
		
		
	
		}

}
