package com.nt.main;


import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeens.WishMessageGenerator;




public class DependencyManagemnetTest 
{
	public static void main(String[] args) 
	{
		
		FileSystemXmlApplicationContext ctx =
			    new FileSystemXmlApplicationContext("src\\com\\nt\\sbeens\\NewFile.xml");
		  
		Object obj=ctx.getBean("wmg");
		    
		WishMessageGenerator generator=(WishMessageGenerator)obj;
		        
		String ee = generator.ShowwishMessage("sid");
		System.out.println(ee);
		ctx.close();


		 
		
	}

}
