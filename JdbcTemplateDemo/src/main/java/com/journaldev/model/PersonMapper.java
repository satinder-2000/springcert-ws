package com.journaldev.model;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class PersonMapper implements RowMapper<Person> {

	public Person mapRow(ResultSet resultSet, int i) throws SQLException {

		Person person = new Person();
		person.setId(resultSet.getInt("id"));
		person.setFirstName(resultSet.getString("firstName"));
		person.setLastName(resultSet.getString("lastName"));
		person.setAge(resultSet.getInt("age"));
		return person;
	}
}