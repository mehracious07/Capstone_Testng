package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base_package.Base;
import pages.HomePage;
import utils.TestListener;
@Listeners(TestListener.class)
public class HomeTest extends Base {

@Test(priority =1)
public void Search_Happy_flow() throws InterruptedException {
	HomePage homepage = new HomePage(driver);
	homepage.EnterDestination("Paris");
	homepage.Set_Checkin_CheckOut_Dates();
	homepage.Search();
}

@Test(priority =2)
public void Search_Invalid_flow() throws InterruptedException {
    HomePage homepage = new HomePage(driver);
    homepage.EnterDestination(" ");  // invalid input
    homepage.Set_Checkin_CheckOut_Dates();
    homepage.Search_Invalid();   // assertion for invalid case
}


}
