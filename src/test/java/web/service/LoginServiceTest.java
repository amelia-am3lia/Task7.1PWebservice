package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {
	private void sleep(long sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void testLoginSuccess() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.click();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: success");
		driver.quit();
	}
	
	@Test
	public void testBelowMinUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("No username entered.")
			);
		driver.quit();
	}
	
	@Test
	public void testMinlUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("a");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testAboveMinUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("am");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMiddleUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("user");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testBelowMaxUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrs");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMaxUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrst");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("Entered username exceeds limit")
			);
		driver.quit();
	}
	
	@Test
	public void testAboveMaxUserFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrstu");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("Entered username exceeds limit")
			);
		driver.quit();
	}
	
	@Test
	public void testBelowMinPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
//		ele.sendKeys(null);		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("No password entered.")
			);		driver.quit();
	}
	
	@Test
	public void testMinPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("a");
//		ele.sendKeys(null);		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testAboveMinPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("am");	
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMiddlePasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testBelowMaxPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrs");	
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMaxPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrst");	
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("Entered password exceeds limit")
			);		
		driver.quit();
	}
	
	@Test
	public void testAboveMaxPasswordFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");	
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("abcdefghijklmnopqrstu");	
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("24-12-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("Entered password exceeds limit")
			);	
		driver.quit();
	}
	
	@Test
	public void testBelowMinDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("01-01-1900");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("With the entered DOB, you must be Dracula.")
			);	
		driver.quit();
	}
	
	@Test
	public void testMinDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("05-01-1900");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testAboveMinDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("06-01-1900");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMiddleDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("21-06-2000");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testBelowMaxDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("31-12-2025");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testMaxDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("01-01-2026");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertEquals(login_status_returned, "Login status: fail");
		driver.quit();
	}
	
	@Test
	public void testAboveMaxDOBFail() {
		System.setProperty(
				"webdriver.chrome.driver", 
				"C:/Users/Amelia/Downloads/chromedriver_148/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		System.out.println("Driver info: " + driver);	
		driver.navigate().to("file:///C:/Users/Amelia/Documents/code/SIT333/task7_1P/pages/login.html");
		sleep(5);		
		// Find username element
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("amelia");		
		// Find password element
		ele = driver.findElement(By.id("passwd"));
		ele.clear();
		ele.sendKeys("amelia_pass");		
		// Find dob element
		ele = driver.findElement(By.id("dob"));
		ele.clear();
		ele.sendKeys("02-01-2026");		
		// Find Submit button, and click on button.
		ele = driver.findElement(By.cssSelector("[type=submit]"));
		ele.submit();		
		sleep(5);
		String login_status_returned = driver.findElement(By.id("login_status")).getText();
		System.out.println("Login status: " + login_status_returned);
		Assert.assertTrue(
			    login_status_returned.contains("The date of birth entered is illogical. Please try again.")
			);	
		driver.quit();
	}
		
}