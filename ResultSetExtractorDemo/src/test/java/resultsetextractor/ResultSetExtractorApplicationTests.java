package resultsetextractor;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class ResultSetExtractorApplicationTests {
    
        @Autowired
        private StudentDAO studentDAO;

	@Test
	void testGetAllStudents() {
            List<Student> students= studentDAO.getAllStudents();
            assertFalse(students.isEmpty());
            students.forEach(System.out::println);
        }
}
