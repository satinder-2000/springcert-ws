package com.tutorialspoint;

import javax.sql.DataSource;

/**
 *
 * @author user
 */
public interface StudentDAO {
    
    public void setDataSource(DataSource ds);
    public Student getStudent(Integer id);
    
}
