import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<Institute>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public String getName() { return name; }
    public Employee getDean() { return dean; }
    public List<Institute> getInstitutes() { return institutes; }

    // композиция: кафедра создаётся внутри факультета
    public Institute createInstitute(String name, String address) {
        Institute i = new Institute(name, address);
        institutes.add(i);
        return i;
    }
}
