
class Passenger {
    String name, travelClass;
    int weight;

    Passenger(String name) {
        this.name = name;
        weight = 15;
        travelClass = "Economy";
    }

    Passenger(String name, int weight) {
        this.name = name;
        this.weight = weight;
        travelClass = "Economy";
    }

    Passenger(String name, int weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    int calculateFee() {
        if (travelClass.equalsIgnoreCase("Economy")) {
            if (weight > 15)
                return (weight - 15) * 200;
        } else if (travelClass.equalsIgnoreCase("Business")) {
            if (weight > 25)
                return (weight - 25) * 100;
        }
        return 0;
    }

    void display() {
        System.out.println(name + ": " + calculateFee());
    }
}

public class Main {
    public static void main(String[] args) {
        Passenger p1 = new Passenger("Arun");
        Passenger p2 = new Passenger("Meera", 20);
        Passenger p3 = new Passenger("Ravi", 30, "Business");

        p1.display();
        p2.display();
        p3.display();
    }
}
