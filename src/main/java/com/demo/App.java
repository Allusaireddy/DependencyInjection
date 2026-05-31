package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        
    	ApplicationContext context = new ClassPathXmlApplicationContext("springConfig.xml");
    	
//    	Order order = (Order)context.getBean("order");
//    	order.displayOrderDetails();
    	
    	Employee emp = (Employee)context.getBean("emp");
    	System.out.println(emp);
    	
    }
}
