package com.nt.sbeens;

import java.time.LocalDate;

public class Seasonfinder
{
	private LocalDate date;
	
	public Seasonfinder()
	{
		System.out.println("finding season heree ");
	}
	//setter method 
	public void setDate(LocalDate date)
	{
		System.out.println("setting date ");
		this.date=date;
	}
	
	//bussines method
	public String showSeason(String user)
	{
		int month=date.getMonthValue();
		if(month >=3 && month <=5)
			return (user+"its a summer ");
		else if(month >=6 && month <= 10)
			return (user+"its rainy");
		
		else 
			return (user+"its winter");
		
	}

}
