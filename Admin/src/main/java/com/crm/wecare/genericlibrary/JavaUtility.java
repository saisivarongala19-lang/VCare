package com.crm.wecare.genericlibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * 
 */
public class JavaUtility {
	/**
	 * This is a generic method created to get the random number
	 * @return
	 */
	public int generateRandom() {
		Random r=new Random();
		int value = r.nextInt(50); //generates random number everytime we use this concept coz everytime we have to create same data when we run testscripts .for example creating organisation in vtiger
		return value;
	}
	
	/**
	 * This is a generic method created to get date and time
	 * @param pattern
	 * @return
	 */
	public String getDateAndTime(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat s=new SimpleDateFormat(pattern);
		String date = s.format(d);
		return date;
	}

	public String getDateAndTime1(String pattern) {
		// TODO Auto-generated method stub
		return null;
	}

}