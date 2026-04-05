package com.journaldev.spring.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.journaldev.model.Person;
import com.journaldev.model.PersonMapper;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

@Component
public class PersonDAOImpl implements PersonDAO {

	NamedParameterJdbcTemplate jdbcTemplate;

	private final String SQL_FIND_PERSON = "select * from Person where id = :id";
	private final String SQL_DELETE_PERSON = "delete from Person where id = :id";
	private final String SQL_UPDATE_PERSON = "update Person set firstName = :firstName, lastName = :lastName, age  = :age where id = :id";
	private final String SQL_GET_ALL = "select * from Person";
	private final String SQL_INSERT_PERSON = "insert into Person(firstName, lastName, age) values(:firstName, :lastName, :age)";

	@Autowired
	public PersonDAOImpl(DataSource dataSource) {
		jdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
	}

	public Person getPersonById(Integer id) {
		//String query = String.format(SQL_FIND_PERSON, new MapSqlParameterSource("id", id));
		//return jdbcTemplate.queryForObject(query, new PersonMapper());
                List<Person> persons = jdbcTemplate.query(SQL_FIND_PERSON,
                    new MapSqlParameterSource("id", id), (resultSet, i) -> {
                        return toPerson(resultSet);
                    });

            if (persons.size() == 1) {
                return persons.get(0);
            }
            return null;
	}

	public List<Person> getAllPersons() {
		return jdbcTemplate.query(SQL_GET_ALL, new PersonMapper());
	}

        
	public boolean deletePerson(Person person) {
		SqlParameterSource namedParameters = new MapSqlParameterSource("id", person.getId());
                // Delete
                return jdbcTemplate.update(SQL_DELETE_PERSON, namedParameters)>0;
	}

        @Override
	public boolean updatePerson(Person person) {
		//return jdbcTemplate.update(SQL_UPDATE_PERSON, person.getFirstName(), person.getLastName(), person.getAge(),person.getId());
                boolean toReturn =false;
                Map<String, Object> params= new HashMap<>();
                params.put("firstName", person.getFirstName());
                params.put("lastName", person.getLastName());
                params.put("age", person.getAge());
                params.put("id", person.getId());
                //SqlParameterSource namedParameters = new MapSqlParameterSource().addValue("firstName", person.getFirstName()).addValue("lastName", person.getLastName()).addValue("age", person.getAge()).addValue("id", person.getId());
                int status = jdbcTemplate.update(SQL_UPDATE_PERSON, params);
                if (status != 0) {
                    System.out.println("Person data updated for ID " + person.getId());
                    toReturn = true;
                } else {
                    System.out.println("No Person found with ID " + person.getId());
                }
                return toReturn;
	}

	public boolean createPerson(Person person) {
		int update = jdbcTemplate.update(SQL_INSERT_PERSON, new BeanPropertySqlParameterSource(person));
                System.out.println("Record Inserted Successfully : " + update);
                return update == 1;
	}
        
        private Person toPerson(ResultSet resultSet) throws SQLException {
        Person person = new Person();
        person.setId(resultSet.getInt("id"));
        person.setFirstName(resultSet.getString("firstName"));
        person.setLastName(resultSet.getString("lastName"));
        person.setAge(resultSet.getInt("age"));
        return person;
    }
}