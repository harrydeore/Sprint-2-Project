package scripts;

import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.HomePage;
import org.testng.Assert;

public class TestCase_08_ScrollToFooter extends BaseClass {

	@Test
	public void scrollToFooterNewsletterAndSubscribe() throws Exception {
	    HomePage home = new HomePage(driver);

	    home.scrollToNewslettermail();
	}

}
