// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 3: Polymorphism (Intern)

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // calculatePay() is inherited: it returns the stipend that was passed to super.

    @Override
    public String getRole() {
        return "Intern";
    }
}
