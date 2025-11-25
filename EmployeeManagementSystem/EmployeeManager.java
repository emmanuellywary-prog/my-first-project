import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
    private List<Employee> employeeList = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public void displayEmployees() {
        for (Employee e : employeeList) {
            System.out.println(e);
        }
    }

    public Employee findEmployeeById(int id) {
        for (Employee e : employeeList) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public boolean removeEmployee(int id) {
        Employee e = findEmployeeById(id);
        if (e != null) {
            employeeList.remove(e);
            return true;
        }
        return false;
    }

    public boolean updateEmployee(int id, String name, int age, String department, double salary) {
        Employee e = findEmployeeById(id);
        if (e != null) {
            e.setName(name);
            e.setAge(age);
            e.setDepartment(department);
            e.setSalary(salary);
            return true;
        }
        return false;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    // ================== Save and Load Methods ==================

    public void saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Employee e : employeeList) {
                bw.write(e.getId() + "," + e.getName() + "," + e.getAge() + "," +
                         e.getDepartment() + "," + e.getSalary());
                bw.newLine();
            }
            System.out.println("✅ Employee data saved to " + filename);
        } catch (IOException ex) {
            System.out.println("❌ Error saving to file: " + ex.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        employeeList.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String department = parts[3];
                    double salary = Double.parseDouble(parts[4]);
                    employeeList.add(new Employee(id, name, age, department, salary));
                }
            }
            System.out.println("✅ Employee data loaded from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("⚠ File not found — starting with an empty list.");
        } catch (IOException ex) {
            System.out.println("❌ Error reading file: " + ex.getMessage());
        }
    }
}
