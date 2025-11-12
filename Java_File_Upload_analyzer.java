import java.io.*;
import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class FileUploadAnalyzer {
    public static void main(String[] args) {
        String fileName = "../data/employees.txt"; // Path to file
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String dept = parts[2].trim();
                    double salary = Double.parseDouble(parts[3].trim());
                    employees.add(new Employee(id, name, dept, salary));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Total Employees: " + employees.size());
        System.out.println();

        Map<String, List<Double>> deptSalaries = new HashMap<>();
        for (Employee emp : employees) {
            deptSalaries.putIfAbsent(emp.department, new ArrayList<>());
            deptSalaries.get(emp.department).add(emp.salary);
        }

        System.out.println("Average Salary by Department:");
        for (String dept : deptSalaries.keySet()) {
            List<Double> salaries = deptSalaries.get(dept);
            double avg = salaries.stream().mapToDouble(Double::doubleValue).average().orElse(0);
            System.out.println(dept + ": " + avg);
        }

        System.out.println();

        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(emp -> emp.salary))
                .orElse(null);

        if (highest != null) {
            System.out.println("Highest Paid Employee:");
            System.out.println(highest.name + " from " + highest.department + " with salary " + highest.salary);
        }
    }
}
