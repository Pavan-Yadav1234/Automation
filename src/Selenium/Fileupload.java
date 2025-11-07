package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Fileupload {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/\r\n");
		driver.manage().window().maximize();
		
		WebElement SingleFileInput = driver.findElement(By.id("singleFileInput"));
		String Filepath = "D:\\Q A Testing\\demo guru.txt";
		SingleFileInput.sendKeys(Filepath);
		
		WebElement MultipleFilesInput = driver.findElement(By.id("multipleFilesInput"));
		String Filepath1 = "D:\\Q A Testing\\demo guru.txt";
		String Filepath2 = "D:\\Q A Testing\\Test Cases.txt";
		MultipleFilesInput.sendKeys(Filepath1);
		MultipleFilesInput.sendKeys(Filepath2);
		

		

	}

}
