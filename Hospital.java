
import java.util.Scanner;

class Patient {
    int id;
    Patient next;

    Patient(int id) {
        this.id = id;
        next = null;
    }
}

public class Hospital {
    static Patient front = null;
    static Patient rear = null;
    static Scanner sc = new Scanner(System.in);

    static void emergency(int id) {
        Patient newPatient = new Patient(id);

        if (front == null) {
            front = rear = newPatient;
        } else {
            newPatient.next = front;
            front = newPatient;
        }

        System.out.println("Emergency patient added");
    }

    static void normal(int id) {
        Patient newPatient = new Patient(id);

        if (rear == null) {
            front = rear = newPatient;
        } else {
            rear.next = newPatient;
            rear = newPatient;
        }

        System.out.println("Normal patient added");
    }

    static void discharge() {
        if (front == null) {
            System.out.println("No patients available");
            return;
        }

        System.out.println("Discharged Patient ID: " + front.id);
        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    static void search(int id) {
        Patient temp = front;
        int position = 1;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Patient found");
                System.out.println("Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient not found");
    }

    static void display() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Patient temp = front;

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        int choice, id;

        do {
            System.out.println("\n1.Emergency Registration");
            System.out.println("2.Normal Registration");
            System.out.println("3.Patient Discharge");
            System.out.println("4.Search Patient");
            System.out.println("5.Display Queue");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    emergency(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    normal(id);
                    break;

                case 3:
                    discharge();
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    search(id);
                    break;

                case 5:
                    display();
                    break;

                case 6:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
