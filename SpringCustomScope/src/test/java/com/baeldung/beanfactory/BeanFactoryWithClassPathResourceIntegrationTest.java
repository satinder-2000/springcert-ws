package com.baeldung.beanfactory;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BeanFactoryWithClassPathResourceIntegrationTest {

    @Test
    public void createBeanFactoryAndCheckEmployeeBean() {
        ApplicationContext context = new ClassPathXmlApplicationContext("beanfactory-example.xml");
        //Employee emp = (Employee) context.getBean("employee");

        assertTrue(context.isSingleton("employee"));
        assertTrue(context.getBean("employee") instanceof Employee);
        assertTrue(context.isTypeMatch("employee", Employee.class));
        assertTrue(context.getAliases("employee").length > 0);
        
       
        
    }
}