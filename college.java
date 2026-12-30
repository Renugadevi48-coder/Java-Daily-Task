
import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        next = null;
    }
}

public class college {
    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    static void insertBeginning(int id) {
        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;
        System.out.println("Registration added");
    }

    static void insertEnd(int id) {
        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Registration added");
    }

    static void delete(int id) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Registration deleted");
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("ID not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration deleted");
        }
    }

    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Registration found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Registration not found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No registrations");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        int choice, id;

        do {
            System.out.println("\n1.Insert Beginning");
            System.out.println("2.Insert End");
            System.out.println("3.Delete");
            System.out.println("4.Search");
            System.out.println("5.Display");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    insertBeginning(id);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    insertEnd(id);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    delete(id);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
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
