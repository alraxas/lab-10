public abstract class Employee {
    private int ssNo;
    private String name;
    private String email;
    private static int counter = 0;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public static int getCounter() { return counter; }

    public String toString() {
        return name + " (SSN " + ssNo + ", " + email + ")";
    }
}
