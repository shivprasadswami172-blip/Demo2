 import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.android.dx.util.Output;

public class SeleniumPractice {

	@Test(priority = 1)
	public void TC_01() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:/Workspace/avn_automation_api/src/test/resources/WebDrivers/Win/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh4Hj8Y2fifRTJBc_I9sUoWho&gclid=CjwKCAjw-svEBhB6EiwAEzSdroLLS9hkWvgs3Z5H9SbccEkDokJ3QBkHva9-xsI7ru7Dz1nrOhG3CBoCF8sQAvD_BwE");

		driver.manage().window().maximize();
		Thread.sleep(3000);
	driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("Wall decor");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//span[@class='myntraweb-sprite desktop-iconSearch sprites-search']")).click();
	Thread.sleep(3000);
	Actions actions = new Actions(driver);
	WebElement ws=driver.findElement(By.xpath("//span[@class='myntraweb-sprite sort-downArrow sprites-downArrow']"));
	actions.moveToElement(ws).click().perform();
	Thread.sleep(3000);
	
	WebElement whatsNewOption = driver.findElement(By.xpath("//ul[@class='sort-list']//label[contains(.,\"What's New\")]"));
	actions.moveToElement(whatsNewOption).click().perform();
	Thread.sleep(3000);
		driver.close();
	//	WebElement whatsNewOption = driver.findElement(By.xpath("//ul[@class='sort-list']//label[contains(.,\"What's New\")]"));

	}

}

