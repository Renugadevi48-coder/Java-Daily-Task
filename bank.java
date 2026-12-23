
class BankAccount {
    private String name;
    private String accNo;
    private double balance;
    private String pin;

    BankAccount(String name, String accNo, double balance, String pin) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public boolean transfer(BankAccount receiver, String enteredPin, double amount) {
        if (!pin.equals(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            return false;
        }

        if (amount <= 0 || balance < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance or Invalid Amount");
            return false;
        }

        balance = balance - amount;
        receiver.balance = receiver.balance + amount;

        return true;
    }
}

class DebitCard {
    public void payment(BankAccount account, double amount) {
        if (amount > 0 && account.getBalance() >= amount) {
            System.out.println("Debit Card Payment Successful");
        } else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class bank {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Saran", "ACC101", 20000, "1111");
        BankAccount b2 = new BankAccount("Arun", "ACC102", 5000, "2222");

        String enteredPin = "1111";
        double amount = 3000;

        if (b1.transfer(b2, enteredPin, amount)) {
            System.out.println("UPI Transaction Successful");
            System.out.println();
            System.out.println("Sender: " + b1.getName());
            System.out.println("Receiver: " + b2.getName());
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Sender Balance: " + b1.getBalance());
            System.out.println("Receiver Balance: " + b2.getBalance());
        }
    }
}
 