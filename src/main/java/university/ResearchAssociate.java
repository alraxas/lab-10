import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes = new ArrayList<Institute>();
    private List<Participation> participations = new ArrayList<Participation>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public List<Institute> getInstitutes() { return institutes; }
    public List<Participation> getParticipations() { return participations; }

    public void attachToInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addAssociate(this);
        }
    }

    public Participation joinProject(Project project, int hours) {
        Participation p = new Participation(this, project, hours);
        participations.add(p);
        project.addParticipation(p);
        return p;
    }

    public int totalHours() {
        int sum = 0;
        for (Participation p : participations) sum += p.getHours();
        return sum;
    }
}
