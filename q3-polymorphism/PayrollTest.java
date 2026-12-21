// Name: Kingsley Mawuli Torkuebu
// Student ID: 22442654
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Frimpong", "E001", 4000),
            new HourlyEmployee("Kwame Asante", "E002", 20, 170),
            new CommissionEmployee("Efua Quaye", "E003", 2000, 15000, 0.05),
            new Intern("Yaw Darko", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
