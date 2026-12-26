// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 3: Polymorphism (test program)

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "S001", 4500.00),
            new HourlyEmployee("Yaw Darko", "H001", 20.00, 170),
            new CommissionEmployee("Efua Asante", "C001", 2000.00, 30000.00, 0.05),
            new Intern("Kwame Tetteh", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus at 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("\n--- Overtime check at GHS 20.00 per hour ---");
        Employee exact = new HourlyEmployee("Akosua Badu", "H002", 20.00, 160);
        Employee extra = new HourlyEmployee("Akosua Badu", "H002", 20.00, 161);
        System.out.printf("160 hours: GHS %.2f%n", exact.calculatePay());
        System.out.printf("161 hours: GHS %.2f%n", extra.calculatePay());
    }
}
