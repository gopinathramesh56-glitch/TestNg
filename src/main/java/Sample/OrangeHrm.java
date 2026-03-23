package Sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHrm {

	 @Test
	    public void openGoogle() {

	        WebDriver driver = new ChromeDriver();

	        driver.get("https://orangehrm.net/web/index.php/auth/login");

	        System.out.println("Title of the page is: " + driver.getTitle());

//	        driver.quit();
	    }
	}

