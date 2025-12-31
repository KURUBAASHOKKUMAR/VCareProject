package com.crm.Vcare.GanaricLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
/**
 * this Random  class is used to execute the all random numbers
 */
public class JavaUtility {
	/**
	 *  the return type of the nextInt method is integer
	 * @return
	 */
	public int generateRandom() {
		Random r= new Random();
		int value = r.nextInt(10);
		return value;
	}
	
	public String getDateAndTime(String pattern) {
	Calendar cal = Calendar.getInstance();
	Date d = cal.getTime();
	SimpleDateFormat sdf= new SimpleDateFormat(pattern);
	String value = sdf.format(d);
	return value;
	}

}
