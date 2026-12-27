// Name: Owusu Kelvin Lawson
// Student ID: 22453052
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 5, 5.00),
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-2222-23", 10.00, true),
            new Taxi("GT-3333-23", 10.00, false),
            new IntercityBus("AS-4444-22", 45, 20.00, "STC"),
            new VipBus("GW-5555-25", 30, 20.00, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}
