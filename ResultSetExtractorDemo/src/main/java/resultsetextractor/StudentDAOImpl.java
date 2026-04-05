package resultsetextractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

/**
 *
 * @author user
 */
@Repository
public class StudentDAOImpl implements StudentDAO {
    
    private final JdbcTemplate jdbcTemplate;

    public StudentDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    @Override
    public List<Student> getAllStudents() {
        String sql ="select * from Student";
        return jdbcTemplate.query(sql, new StudentResultSetExtractor());
    }
    
    private static class StudentResultSetExtractor implements ResultSetExtractor<List<Student>>{

        @Override
        public List<Student> extractData(ResultSet rs) throws SQLException, DataAccessException {
            List<Student> students = new ArrayList<>();
            while(rs.next()){
                int id =rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
                Student s =new Student(id, name, department);
                students.add(s);
            }
            return students;
        }
        
    }
    
}
