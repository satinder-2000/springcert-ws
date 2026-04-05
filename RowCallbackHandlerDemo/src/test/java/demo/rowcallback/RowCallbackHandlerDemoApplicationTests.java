package demo.rowcallback;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;

@SpringBootTest
class RowCallbackHandlerDemoApplicationTests {

    @Autowired
    JdbcTemplate jdbcTemplate;
    List<RowCallback> callbacks = new ArrayList<>();

    @Test
    public void processData() {
        jdbcTemplate.query("select id, name, description from RowCallback", new RowCallbackHandler() {
            public void processRow(ResultSet resultSet) throws SQLException {
                while (resultSet.next()) {
                    RowCallback rc = new RowCallback();
                    rc.setId(resultSet.getInt("id"));
                    rc.setName(resultSet.getString("name"));
                    rc.setDescription(resultSet.getString("description"));
                    callbacks.add(rc);
                }
                System.out.println("Count of RowCallbacks : " + callbacks.size());
            }
        });
    }
}
