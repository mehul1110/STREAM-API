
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

                // UC 2.3: Stream collect to list
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.3: Collected Employee Names:");
                List<String> employeeNames = employeeList.stream().map(employee -> employee.getName())
                                .collect(java.util.stream.Collectors.toList());
                System.out.println(employeeNames);

                // UC 2.4: Stream filter operation
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.4: Employees with salary > 300000:");
                employeeList.stream().filter(e -> e.getSalary() > 300000).forEach(System.out::println);

                // UC 2.5: Stream findFirst operation
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.5: First Employee with salary > 300000:");
                Employee firstEmployee = employeeList.stream().filter(e -> e.getSalary() > 300000).findFirst()
                                .orElse(null);
                System.out.println(firstEmployee);

                // UC 2.6: Stream min and max
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.6: Min and Max Salary:");
                Employee minSalaryEmployee = employeeList.stream()
                                .min(java.util.Comparator.comparing(Employee::getSalary))
                                .orElse(null);
                System.out.println("Min Salary: " + minSalaryEmployee);

                Employee maxSalaryEmployee = employeeList.stream()
                                .max(java.util.Comparator.comparing(Employee::getSalary))
                                .orElse(null);
                System.out.println("Max Salary: " + maxSalaryEmployee);

                // UC 2.7: Stream sum and average
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.7: Sum and Average Salary:");
                double totalSalary = employeeList.stream().mapToDouble(Employee::getSalary).sum();
                System.out.println("Total Salary: " + totalSalary);

                double averageSalary = employeeList.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
                System.out.println("Average Salary: " + averageSalary);

                // UC 2.8: Stream match operations
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.8: All Match and Any Match:");
                boolean allMatch = employeeList.stream().allMatch(e -> e.getAge() > 30);
                System.out.println("All employees > 30 years old: " + allMatch);

                boolean anyMatch = employeeList.stream().anyMatch(e -> e.getAge() > 60);
                System.out.println("Any employee > 60 years old: " + anyMatch);

                // UC 2.9: Stream sorting operation
                System.out.println("-------------------------------------------------");
                System.out.println("UC 2.9: Sorted Employees by Age:");
                employeeList.stream().sorted(java.util.Comparator.comparingInt(Employee::getAge))
                                .forEach(System.out::println);
        }
}
