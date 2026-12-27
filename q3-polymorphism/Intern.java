// Name: Owusu Kelvin Lawson
// Student ID: 22453052
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
