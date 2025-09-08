package pages;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;



public class HomePage {
private WebDriver driver;
By CloseAdvertisment=By.xpath("//button[@aria-label='Dismiss sign-in info.']//span[@class='fc70cba028 ca6ff50764']//*[name()='svg']");
By DestinationInput=By.xpath("//input[@name='ss']");
By TripDuration=By.xpath("//span[@class='fc70cba028 e1f1de0f5d c2a70a5db2 bc7d708ceb']//*[name()='svg']");
By CheckInDate=By.xpath("//span[@aria-label='We 1 October 2025']");
By CheckOutDate=By.xpath("//span[@aria-label='Su 5 October 2025']");
By GuestToggle = By.xpath("//span[@class='fc70cba028 ac148ea56b eff0666279 ca6ff50764']//*[name()='svg']");


By SearchButton = By.xpath("//button[@type='submit']");
By ErrorMessage= By.xpath("//div[@class='b9b405fa52']");


public HomePage(WebDriver driver) {
this.driver=driver;
}



public void EnterDestination(String value) throws InterruptedException {
	Thread.sleep(2000);
	driver.findElement(DestinationInput).sendKeys(value);
}
public void Set_Checkin_CheckOut_Dates() {
	driver.findElement(TripDuration).click();
	driver.findElement(CheckInDate).click();
	driver.findElement(CheckOutDate).click();
}

//public void Set_Guest_Count() throws InterruptedException {
//	driver.findElement(GuestToggle).click();
//	Thread.sleep(2000);
//	int setGuestCount=5;
//	for(int i =2;i<=setGuestCount;i++) {
//		driver.findElement(AdultsCountIncrease).click();
//	}
//	
//	Thread.sleep(2000);
//	int setRoomCount=2;
//	for(int i =1;i<setRoomCount;i++) {
//		driver.findElement(RoomCountIncrease).click();
//	}
//}

public void Search() {
	 driver.findElement(SearchButton).click();
     String currentUrl = driver.getCurrentUrl();

   
     Assert.assertTrue(
         currentUrl.contains("checkin=2025-10-01") &&
         currentUrl.contains("checkout=2025-10-05"),
         "Search successful → " + currentUrl
     );
}

public void Search_Invalid() throws InterruptedException {
	Thread.sleep(2000);
	driver.findElement(SearchButton).click();

    String errorText=driver.findElement(ErrorMessage).getText();
    Assert.assertTrue(errorText.contains("SuccessFull"));
}

}