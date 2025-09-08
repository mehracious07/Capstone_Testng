package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


import org.testng.Assert;

public class SearchResultPage {
private WebDriver driver;

By DestinationInput=By.xpath("//input[@name='ss']");
By Duration=By.xpath("//button[@class='de576f5064 dc15842869 e84058595b f1f96fdf10 d10abb4e59']");
By CheckInDate=By.xpath("//span[@aria-label='We 1 October 2025']");
By CheckOutDate=By.xpath("//span[@aria-label='Su 5 October 2025']");

By SearchButton = By.xpath("//button[@type='submit']");
By ErrorMessage= By.xpath("//div[@class='b9b405fa52']");

By SearchLocationValidation = By.cssSelector(".cacb5ff522");
By FilterButton =By.xpath("//span[@class='a9918d47bf']");
By FilterOptions=By.xpath("//button[@role='option']");
By MultipleFilter=By.xpath("//div[contains(@data-filters-item, 'popular')]");

public SearchResultPage(WebDriver driver) {
	this.driver=driver;
}
public void EnterDestination(String value) throws InterruptedException {
	driver.findElement(DestinationInput).sendKeys(value);
}
public void Set_Checkin_CheckOut_Dates() {
	driver.findElement(Duration).click();
	driver.findElement(CheckInDate).click();
	driver.findElement(CheckOutDate).click();
}

public void Search() {
	 driver.findElement(SearchButton).click();
    String currentUrl = driver.getCurrentUrl();

  
    Assert.assertTrue(
        currentUrl.contains("checkin=2025-10-01") &&
        currentUrl.contains("checkout=2025-10-05"),
        "Search Unsuccessful → " + currentUrl
    );
    System.out.println("Succesfully Navigated to the Expected HotelDetails page");
}

public void Search_Validation(String Location) {
    String actualText = driver.findElement(SearchLocationValidation).getText();

    if (actualText.contains(Location)) {
        System.out.println("✅ Search location and result location matched → " 
                           + Location + " = " + actualText);
    } else {
        Assert.fail("❌ Expected location '" + Location + 
                    "' not found in search results. Actual: " + actualText);
    }
}

public void SortAndFilterValidation() throws InterruptedException {
	
    WebElement filter=driver.findElement(FilterButton);
    filter.click();
    List<WebElement> option = driver.findElements(FilterOptions);
    option.get(3).click();
    
}

public void MultipleFilter() throws InterruptedException {
   
    List<WebElement> filterOptions = driver.findElements(MultipleFilter);

    for (WebElement f : filterOptions) {
        String filterName = f.getText(); 
        System.out.println("Applying filter: " + filterName);

        
        if (f.isDisplayed()) {
            f.click();
            Thread.sleep(1000); 
        }
    }
}


}
