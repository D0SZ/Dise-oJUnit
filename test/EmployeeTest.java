import static org.junit.Assert.*;
import org.junit.Test;

public class EmployeeTest {

    @Test
    public void testEmployeeCreation() {
        Employee e = new Employee("Juan", EmployeeType.FULL_TIME, 1000);
        assertNotNull(e);
    }

    @Test
    public void testSalaryCalculation() {
        Employee e = new Employee("Ana", EmployeeType.FULL_TIME, 1000);
        assertTrue(e.calculateSalary() > 0);
    }
}
