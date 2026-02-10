
import java.util.List;

public class StreamOperations {
    public static void main(String[] args) {
        List<Employee> employeeList = EmployeeRepository.employees;
        System.out.println("Initial Employee List: " + employeeList);

        // UC 2.1: Stream forEach iteration
        System.out.println("-------------------------------------------------");
        System.out.println("UC 2.1: Employees using forEach:");
        employeeList.stream().forEach(System.out::println);

        // UC 2.2: Stream map transformation
        System.out.println("-------------------------------------------------");
        System.out.println("UC 2.2: Employee Names using map:");
        employeeList.stream().map(employee -> employee.getName()).forEach(System.out::println);
    }
}
