package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;
import com.nt.sbeens.*;

public class Dpmstest2
{
	public static void main(String[] args)
	{
		
		FileSystemXmlApplicationContext ctx =
			    new FileSystemXmlApplicationContext("src\\com\\nt\\sbeens\\NewFile2.xml");
		Object obj=ctx.getBean("tmon1");
		Seasonfinder generator=(Seasonfinder)obj;
		          String ss=generator.showSeason("sid");
		          System.out.println(ss);
		          ctx.close();
		
	}

}
