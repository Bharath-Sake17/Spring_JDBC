package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class TestClass {
	
	public static void main(String[] args) {
		
		ApplicationContext container = new ClassPathXmlApplicationContext("Beans.xml");
		JdbcTemplate object = container.getBean("jdbcTemplate",JdbcTemplate.class);
		//object.update("insert into employee values(?,?,?)",50,"email@gamil.com",25000);
		object.update("insert into employee values(?,?,?)",25,"newemail@gmail.com",50000);
		
		
	}

}
