package com.nt.sbeens;

import java.time.LocalTime;

public class WishMessageGenerator
{
	
private LocalTime time;

public  WishMessageGenerator()
{
	System.out.println(" WishMessageGenerator :: 0-Param constructor");
	
}

public void setTime(LocalTime time)
{
	System.out.println(" WishMessageGenerator.setTime(-)");
	this.time=time;
}
public String  ShowwishMessage(String user)
{
	int hour=time.getHour();
	
	if(hour<12)
	return "good morning"+user;
	else if(hour<16)
	return "good afternoon"+user;
	else if(hour<20)
	return "good evening"+user;
	else
	return "good night"+user;
	
	
}

 
}
