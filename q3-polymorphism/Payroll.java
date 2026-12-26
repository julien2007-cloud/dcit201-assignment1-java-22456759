// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 3: Polymorphism (Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overloaded methods: same name, different parameters.

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold goods worth GHS %.2f", c.getName(), c.getSales());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
