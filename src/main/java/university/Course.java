import java.util.ArrayList;
import java.util.List;

public class Course {
    private String name;
    private int id;
    private float hours;
    private List<Lecturer> lecturers = new ArrayList<Lecturer>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public float getHours() { return hours; }
    public List<Lecturer> getLecturers() { return lecturers; }

    void addLecturer(Lecturer lecturer) {
        if (!lecturers.contains(lecturer)) lecturers.add(lecturer);
    }

    public String toString() {
        return "#" + id + " " + name + " (" + hours + " h/week)";
    }
}
