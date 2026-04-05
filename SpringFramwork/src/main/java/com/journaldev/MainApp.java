package com.journaldev;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		/*HelloWorld  helloWorld= context.getBean(HelloWorld.class);
		System.out.println("helloWorld Message1 is : "+helloWorld.getMessage1());
		System.out.println("helloWorld Message2 is : "+helloWorld.getMessage2());
		System.out.println();
		HelloIndia  helloIndia = context.getBean(HelloIndia.class);
		System.out.println("helloIndia Message1 is : "+helloIndia.getMessage1());
		System.out.println("helloIndia Message2 is : "+helloIndia.getMessage2());
		System.out.println("helloIndia Message3 is : "+helloIndia.getMessage3());
		TextEditor te = (TextEditor) context.getBean("textEditor");
	    te.spellCheck();*/
		JavaCollection jc=(JavaCollection)context.getBean("javaCollection");
		jc.getAddressList();
	    jc.getAddressSet();
	    jc.getAddressMap();
	    jc.getAddressProp();
		//context.registerShutdownHook();
		context.close();

	}

}
