
class Passenger {
    String name, travelClass;
    double weight, fee;

    Passenger(String name) {
        this.name = name;
        weight = 15;
        travelClass = "Economy";
        calculate();
    }

    Passenger(String name, double weight) {
        this.name = name;
        this.weight = weight;
        travelClass = "Economy";
        calculate();
    }

    Passenger(String name, double weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
        calculate();
    }

    void calculate() {
        fee = 0;

        if (travelClass.equalsIgnoreCase("Economy")) {
            if (weight > 15) {
                fee = (weight - 15) * 200;
            }
        }
        else if (travelClass.equalsIgnoreCase("Business")) {
            if (weight > 25) {
                fee = (weight - 25) * 100;
            }
        }
    }

    void display() {
        System.out.println(name + ": " + (int)fee);
    }
}

class Main {
    public static void main(String[] args) {

        Passenger p1 = new Passenger("Arun");
        Passenger p2 = new Passenger("Meera", 20);
        Passenger p3 = new Passenger("Ravi", 30, "Business");

        p1.display();
        p2.display();
        p3.display();
    }
}
