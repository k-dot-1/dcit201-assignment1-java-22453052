// Name: Owusu Kelvin Lawson
// Student ID: 22453052
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Efua Darko", "C003", 2000, 30000, 0.05),
            new Intern("Kwame Ofori", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Extra check: under 160 hours, so no overtime
        Employee partTime = new HourlyEmployee("Adwoa Sarpong", "H005", 20, 100);
        System.out.println(partTime);
    }
}
