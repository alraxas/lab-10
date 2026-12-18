import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    private String name;
    private Date start;
    private Date end;
    private List<Participation> participations = new ArrayList<Participation>();

    public Project(String name, Date start, Date end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() { return name; }
    public Date getStart() { return start; }
    public Date getEnd() { return end; }
    public List<Participation> getParticipations() { return participations; }

    void addParticipation(Participation p) { participations.add(p); }
}
