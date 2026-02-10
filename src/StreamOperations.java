
import java.util.List;

public class StreamOperations {
    public static void main(String[] args) {
        List<Employee> employeeList = EmployeeRepository.employees;
        System.out.println("Initial Employee List: " + employeeList);

        // UC 2.1: Stream forEach iteration
        System.out.println("-------------------------------------------------");
        System.out.println("UC 2.1: Employees using forEach:");
        employeeList.stream().forEach(System.out::println);
    }
}
