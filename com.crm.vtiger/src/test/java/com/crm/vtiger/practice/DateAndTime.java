package com.crm.vtiger.practice;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.testng.annotations.Test;

public class DateAndTime {
	
	@Test
	public void getdata() {
		Calendar Cal = Calendar.getInstance();
		Date date = Cal.getTime();
//		System.out.println(date);
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyy hh-mm-ss");
		String value = sdf.format(date);
		System.out.println(value);
	}
	
}