import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties = new ArrayList<Faculty>();
    private List<Employee> employees = new ArrayList<Employee>();

    public University(String name) { this.name = name; }

    public String getName() { return name; }
    public List<Faculty> getFaculties() { return faculties; }
    public List<Employee> getEmployees() { return employees; }

    // композиция: факультет создаётся внутри университета
    public Faculty createFaculty(String name, Employee dean) {
        Faculty f = new Faculty(name, dean);
        faculties.add(f);
        return f;
    }

    public void hire(Employee e) { employees.add(e); }

    public int getNumberOfEmployees() { return Employee.getCounter(); }
}
