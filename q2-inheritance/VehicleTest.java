// Name: ADDY JULIEN OBOE
// Student ID: 22456759
// Question 2: Inheritance (test program)

public class VehicleTest {

    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-4521-22", 15, 3.00, "Madina - Circle"),
            new Taxi("GE-7788-23", 10.00, true),
            new Taxi("GN-3090-21", 10.00, false),
            new IntercityBus("AS-6102-24", 50, 40.00, "STC"),
            new VipBus("GW-9001-25", 30, 40.00, "VIP Jeoun", true)
        };

        System.out.println("Fares for a " + km + " km trip");
        for (Vehicle v : vehicles) {
            System.out.println();
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare: GHS %.2f%n", v.calculateFare(km));
        }

        // getRegistrationNumber() and getCompany() are inherited, not rewritten.
        VipBus vip = new VipBus("GW-9002-25", 30, 40.00, "VIP Jeoun", false);
        System.out.println();
        System.out.println("Inherited by VipBus: " + vip.getRegistrationNumber()
                + ", capacity " + vip.getCapacity() + ", " + vip.getCompany());
    }
}
