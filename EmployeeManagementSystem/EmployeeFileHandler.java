import java.io.*;
import java.util.List;

public class EmployeeFileHandler {

    // Save ALL employees to file (overwrites to keep data consistent)
    public static void saveToFile(String filename, List<Employee> employees) {
        try (FileWriter fw = new FileWriter(filename)) { // overwrite mode
            for (Employee e : employees) {
                fw.write(e.getId() + "," + e.getName() + "," + e.getAge() + "," +
                         e.getDepartment() + "," + e.getSalary() + "\n");
            }
            System.out.println("✅ Employees saved to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving: " + e.getMessage());
        }
    }

    // Load employees from file
    public static void loadFromFile(String filename, List<Employee> employees) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            employees.clear(); // Clear existing list
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String department = data[3];
                    double salary = Double.parseDouble(data[4]);
                    employees.add(new Employee(id, name, age, department, salary));
                }
            }
            System.out.println("✅ Employees loaded from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No existing file found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("❌ Error loading: " + e.getMessage());
        }
    }
}