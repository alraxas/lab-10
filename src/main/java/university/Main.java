import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("University name: ");
        University uni = new University(in.nextLine());

        System.out.print("Dean name: ");
        String deanName = in.nextLine();
        System.out.print("Dean e-mail: ");
        String deanMail = in.nextLine();
        AdministrativeEmployee dean = new AdministrativeEmployee(1, deanName, deanMail);
        uni.hire(dean);

        System.out.print("Faculty name: ");
        Faculty fac = uni.createFaculty(in.nextLine(), dean);

        System.out.print("Institute name: ");
        String instName = in.nextLine();
        System.out.print("Institute address: ");
        Institute inst = fac.createInstitute(instName, in.nextLine());

        System.out.print("Lecturer name: ");
        String lecName = in.nextLine();
        Lecturer lec = new Lecturer(2, lecName, lecName.toLowerCase().replace(' ', '.') + "@uni.example", "Databases");
        uni.hire(lec);
        lec.attachToInstitute(inst);

        System.out.print("Course name: ");
        Course course = new Course(101, in.nextLine(), 4f);
        lec.teach(course);

        System.out.print("Project name: ");
        Project pr = new Project(in.nextLine(), new Date(), new Date());
        System.out.print("Hours on project: ");
        lec.joinProject(pr, Integer.parseInt(in.nextLine().trim()));

        System.out.println();
        System.out.println("=== " + uni.getName() + " ===");
        for (Faculty f : uni.getFaculties()) {
            System.out.println("Faculty: " + f.getName() + ", dean: " + f.getDean());
            for (Institute i : f.getInstitutes()) {
                System.out.println("  Institute: " + i.getName() + ", " + i.getAddress());
                for (ResearchAssociate a : i.getAssociates()) {
                    System.out.println("    Researcher: " + a);
                    System.out.println("      Total project hours: " + a.totalHours());
                }
            }
        }
        System.out.println("Lecturer " + lec.getName() + " teaches " + lec.getCourses());
        System.out.println("Number of employees: " + uni.getNumberOfEmployees());
    }
}
