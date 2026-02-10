
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    public static List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Jeff Bezos", 45, 100000));
        employees.add(new Employee(2, "Bill Gates", 65, 200000));
        employees.add(new Employee(3, "Mark Zuckerberg", 35, 300000));
        employees.add(new Employee(4, "Elon Musk", 45, 400000));
        employees.add(new Employee(5, "Tim Cook", 60, 500000));
        return employees;
    }

    public static final List<Employee> employees = getEmployees();
}
