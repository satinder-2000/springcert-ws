package com.journaldev.model;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class PersonMapper implements RowMapper<Person> {

	public Person mapRow(ResultSet resultSet, int i) throws SQLException {

		Person person = new Person();
		person.setId(resultSet.getInt("id"));
		person.setFirst_name(resultSet.getString("first_name"));
		person.setLast_name(resultSet.getString("last_name"));
		person.setAge(resultSet.getInt("age"));
		return person;
	}
}
