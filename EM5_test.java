package em5_test;

import java.io.IOException;

import org.testng.annotations.Test;

import em5_base.EM5_base;
import em5_page.EM5_page;
public class EM5_test extends EM5_base{
	
	@Test
	public void test_check() throws InterruptedException, IOException
	{
		EM5_page ob=new EM5_page(driver);
		ob.title();
		ob.loginicon();
		ob.collchecks();
		//ob.dropdown();
		//ob.dropdownsort();
		ob.newarrv();
		ob.home();
		ob.scshort();
		
	}

}


