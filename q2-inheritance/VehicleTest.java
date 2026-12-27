// Name: Agboku Patience
// Student ID: 22481920
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GW-8911-26", 15, 10.0, "Ashiaman-Nungua"),
                new Taxi("GR-2345-26", 20.0, true),
                new IntercityBus("GT-1236-26", 45, 50.0, "STC"),
                new VipBus("GV-6785-26", 30, 80.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));

            System.out.println("--------------------");
        }
     }

    }


