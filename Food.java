
class Subscription {
    String name, plan;
    int days;
    double amount;

    Subscription(String name) {
        this.name = name;
        days = 7;
        plan = "Basic";
        calculate(100);
    }

    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        plan = "Basic";
        calculate(90);
    }

    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        this.plan = plan;

        if (plan.equalsIgnoreCase("Basic")) {
            calculate(80);
        }
        else if (plan.equalsIgnoreCase("Premium")) {
            calculate(120);
        }
    }

    void calculate(int rate) {
        amount = days * rate;

        if (days > 15) {
            amount = amount - (amount * 10 / 100);
        }
    }

    void display() {
        System.out.println(name + ": " + (int)amount);
    }
}

class Main {
    public static void main(String[] args) {

        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");

        s1.display();
        s2.display();
        s3.display();

        Subscription highest = s1;

        if (s2.amount > highest.amount) {
            highest = s2;
        }

        if (s3.amount > highest.amount) {
            highest = s3;
        }

        System.out.println("Highest Payer: " + highest.name);
    }
}
