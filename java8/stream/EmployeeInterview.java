package java8.stream;

import java.util.*;
import java.util.stream.Collectors;

/**
 * EmployeeInterview Demo
 * Demonstration of Java 8 Stream API:
 * - grouping
 * - aggregation
 * - sorting
 * - summarization
 * - filtering
 *
 * This example showcases:
 * - Streams
 * - Collectors
 * - groupingBy, counting, averaging
 * - Comparator usage
 *
 * Perfect for interview practice & GitHub portfolio
 */

public class EmployeeInterview {

    public static void main(String[] args) {

        // Initialize Employee List (Sample Dataset)
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(111, "Ramu Naidu", 32, "Male", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Ravi Kumar", 25, "Male", "Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Laxman Reddy", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Hanu Prasad", 43, "Male", "Finance", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account", 2010, 27000.0));
        employeeList.add(new Employee(188, "Raju Verma", 31, "Male", "Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Lakshmi Priya", 24, "Female", "Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jagan Mohan", 38, "Male", "Finance", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account", 2013, 21300.0));
        employeeList.add(new Employee(244, "Ramesh Babu", 24, "Male", "Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Development", 2012, 35700.0));

        // =============================================
        // STREAM PRACTICE STARTS HERE
        // =============================================

        // 1️⃣ Count Male vs Female Employees
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()))
        );

        // 2️⃣ Count Male vs Female Employees ordered by gender (TreeMap ensures sorting)
        Map<String, Long> mapCount =
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getGender,
                                TreeMap::new,
                                Collectors.counting()
                        ));

        System.out.println(mapCount);

        // 3️⃣ Get List of Departments
        System.out.println(
                employeeList.stream()
                        .map(Employee::getDepartment)
                        .distinct()
                        .collect(Collectors.toList())
        );

        // 4️⃣ Get Sorted Departments
        System.out.println(
                employeeList.stream()
                        .map(Employee::getDepartment)
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList())
        );

        // 5️⃣ Average Age grouped by Gender
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getGender,
                                Collectors.averagingInt(Employee::getAge)
                        ))
        );

        // 6️⃣ Count Employees in Each Department
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        ))
        );

        // 7️⃣ Oldest Employee
        System.out.println(
                employeeList.stream()
                        .max(Comparator.comparing(Employee::getAge))
                        .get()
        );

        // 8️⃣ Employees Joined After 2015
        System.out.println(
                employeeList.stream()
                        .filter(emp -> emp.getYearOfJoining() > 2015)
                        .map(Employee::getName)
                        .collect(Collectors.toList())
        );

        // 9️⃣ Average Salary by Department
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        ))
        );

        // 🔟 Average Salary of Company
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.summarizingDouble(Employee::getSalary))
                        .getAverage()
        );

        // 💯 Total Salary of Company
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.summarizingDouble(Employee::getSalary))
                        .getSum()
        );

        // 1️⃣1️⃣ Employees grouped by Department
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment))
        );

        // 1️⃣2️⃣ Highest Experienced Employee (earliest joining year)
        System.out.println(
                employeeList.stream()
                        .min(Comparator.comparing(Employee::getYearOfJoining))
                        .get()
        );

        // 1️⃣3️⃣ Highest Salary in Each Department
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                        ))
        );

        // 1️⃣4️⃣ Total Salary by Department
        System.out.println(
                employeeList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.summingDouble(Employee::getSalary)
                        ))
        );
    }
}
