package com.tutorialspoint;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PreparedStatementSetterDemoApplication {

    public static void main(String[] args) {
        // Create the application context by reading Beans.xml   
        ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
        // Create the JDBCTemplate instance from spring context
        StudentJDBCTemplate studentJDBCTemplate = (StudentJDBCTemplate) context.getBean("studentJDBCTemplate");
        // get the student
        Student student = studentJDBCTemplate.getStudent(1);
        // print the student details
        System.out.print("ID : " + student.getId());
        System.out.println(", Name : " + student.getName());

    }

}
