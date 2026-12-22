
class Subscription {
    String name, plan;
    int days, rate;

    Subscription(String name) {
        this.name = name;
        days = 7;
        rate = 100;
    }

    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        rate = 90;
    }

    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        this.plan = plan;

        if (plan.equalsIgnoreCase("Basic"))
            rate = 80;
        else
            rate = 120;
    }

    int calculateAmount() {
        int amount = days * rate;

        if (days > 15)
            amount = amount - (amount * 10 / 100);

        return amount;
    }
}

public class Main {
    public static void main(String[] args) {

        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");

        System.out.println(s1.name + ": " + s1.calculateAmount());
        System.out.println(s2.name + ": " + s2.calculateAmount());
        System.out.println(s3.name + ": " + s3.calculateAmount());

        int a = s1.calculateAmount();
        int b = s2.calculateAmount();
        int c = s3.calculateAmount();

        if (a >= b && a >= c)
            System.out.println("Highest Payer: " + s1.name);
        else if (b >= a && b >= c)
            System.out.println("Highest Payer: " + s2.name);
        else
            System.out.println("Highest Payer: " + s3.name);
    }
}
