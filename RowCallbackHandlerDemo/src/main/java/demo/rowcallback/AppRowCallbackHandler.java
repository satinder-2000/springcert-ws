package demo.rowcallback;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import  org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Component;

/**
 *
 * @author user
 */
@Component
public class AppRowCallbackHandler {
    
    JdbcTemplate jdbcTemplate;
    List<RowCallback> callbacks = new ArrayList<>();
    
    public void processData(){
        jdbcTemplate.query("select id, name, description from RowCallback", new RowCallbackHandler() {
		public void processRow(ResultSet resultSet) throws SQLException {
                    while (resultSet.next()) {
                        RowCallback rc = new RowCallback();
                        rc.setId(resultSet.getInt("id"));
                        rc.setName(resultSet.getString("name"));
                        rc.setDescription(resultSet.getString("description"));
                        callbacks.add(rc);
                    }
                    System.out.println("Count of RowCallbacks : "+callbacks.size());
		}
	});
    }
    
}
