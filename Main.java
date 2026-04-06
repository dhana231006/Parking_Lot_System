import java.util.*;

class Vehicle {
    String number;
    String type;

    Vehicle(String number, String type) {
        this.number = number;
        this.type = type;
    }
}

class ParkingLot {
    int capacity = 20;
    int waitingCapacity = 5;

    Map<String, Vehicle> parked = new HashMap<>();
    Queue<Vehicle> waiting = new LinkedList<>();

    public void park(Vehicle v) {
        if (parked.size() < capacity) {
            parked.put(v.number, v);
            System.out.println(v.type + " parked: " + v.number);
        } else if (waiting.size() < waitingCapacity) {
            waiting.add(v);
            System.out.println(v.type + " added to waiting: " + v.number);
        } else {
            System.out.println("Parking Full! Rejected: " + v.number);
        }
    }

    public boolean remove(String number) {
        if (parked.containsKey(number)) {
            Vehicle removed = parked.remove(number);
            System.out.println(removed.type + " removed: " + number);

            if (!waiting.isEmpty()) {
                Vehicle next = waiting.poll();
                parked.put(next.number, next);
                System.out.println(next.type + " moved from waiting: " + next.number);
            }
            return true;
        }
        return false;
    }

    public void status(String type) {
        System.out.println(type + " -> Occupied: " + parked.size() +
                ", Waiting: " + waiting.size());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, ParkingLot> system = new HashMap<>();
        system.put("BIKE", new ParkingLot());
        system.put("CAR", new ParkingLot());
        system.put("TRUCK", new ParkingLot());

        // 🔥 Track vehicle → type
        Map<String, String> vehicleTypeMap = new HashMap<>();

        while (true) {
            String command = sc.next();

            if (command.equals("PARK")) {
                String type = sc.next();
                String number = sc.next();

                Vehicle v = new Vehicle(number, type);
                system.get(type).park(v);
                vehicleTypeMap.put(number, type);

            } else if (command.equals("REMOVE")) {
                String number = sc.next();

                if (!vehicleTypeMap.containsKey(number)) {
                    System.out.println("Vehicle not found");
                    continue;
                }

                String type = vehicleTypeMap.get(number);
                boolean removed = system.get(type).remove(number);

                if (removed) {
                    vehicleTypeMap.remove(number);
                }

            } else if (command.equals("STATUS")) {
                for (String key : system.keySet()) {
                    system.get(key).status(key);
                }

            } else if (command.equals("EXIT")) {
                System.out.println("Exiting system...");
                break;
            }
        }
        sc.close();
    }
}