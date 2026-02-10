
import java.util.List;

public class StreamOperations {
    public static void main(String[] args) {
        List<Employee> employeeList = EmployeeRepository.employees;
        System.out.println("Initial Employee List: " + employeeList);
    }
}
