package tests;


import org.testng.annotations.Test;

import Base_package.Base;
import pages.SearchResultPage;

public class SearchResultTest extends Base{
	String Location="Paris";

	@Test(priority=1,groups = {"positive"})
	public void searchResult_Automation() throws InterruptedException {
		SearchResultPage searchResult = new SearchResultPage(driver);
		searchResult.EnterDestination(Location);
		searchResult.Set_Checkin_CheckOut_Dates();
//		searchResult.Set_Guest_Count();
		searchResult.Search();
	}
	
	
//	o	Search Results:
//			Automate the process of filtering results by price, star rating, property type, and more.
//			Validate the sorting of results by various criteria like price, rating, and distance from landmarks.

	
	@Test(priority=2 , dependsOnMethods="searchResult_Automation",groups = {"positive"})
	public void searchResult_Validation() {
	    SearchResultPage searchResult = new SearchResultPage(driver);
	    searchResult.Search_Validation(Location); // no try/catch
	}

	@Test(priority=3,dependsOnMethods="searchResult_Automation",groups = {"positive"})
	public void SortAndFilter() throws InterruptedException {
	    SearchResultPage searchResult = new SearchResultPage(driver);
		searchResult.SortAndFilterValidation();
	}
	
	@Test(priority=4,dependsOnMethods="searchResult_Automation",groups = {"positive"})
	public void multipleFilter() throws InterruptedException {
	    SearchResultPage searchResult = new SearchResultPage(driver);
		searchResult.MultipleFilter();
	}
		
}
