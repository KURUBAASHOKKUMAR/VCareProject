package com.crm.VCare.practice;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Vcare.GanaricLibrary.BaseClass;
import com.crm.Vcare.GanaricLibrary.ListenerImplementation;

import ObjectRepostry.Homepage;
@Listeners(ListenerImplementation.class)
public class Demo extends BaseClass{
	
	@Test
	public void create() {
		Homepage hp = new Homepage(driver);
		hp.getOrgelement().click();
		
				
		
	}
	

}
