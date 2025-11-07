package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Iframes {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		WebElement F1 = driver.findElement(By.xpath("/html/frameset/frame[1]"));
		driver.switchTo().frame(F1);
		driver.findElement(By.name("mytext1")).sendKeys("pavan");
		driver.switchTo().defaultContent();
		
		WebElement F2 = driver.findElement(By.xpath("/html/frameset/frameset/frame[1]"));
		driver.switchTo().frame(F2);
		driver.findElement(By.name("mytext2")).sendKeys("kalyan");
		driver.switchTo().defaultContent();
		
		WebElement F3 = driver.findElement(By.xpath("/html/frameset/frameset/frame[2]"));
		driver.switchTo().frame(F3);
		driver.findElement(By.name("mytext3")).sendKeys("yadav");
		driver.switchTo().defaultContent();
		
		WebElement F4 = driver.findElement(By.xpath("/html/frameset/frameset/frame[3]"));
		driver.switchTo().frame(F4);
		driver.findElement(By.name("mytext4")).sendKeys("poleboina");
		driver.switchTo().defaultContent();
		
		
			
	}

}
