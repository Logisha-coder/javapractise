import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class Patient {

    static Node head = null;

    static void insertBeginning(int id) {

        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;

        System.out.println("Emergency Patient Registered Successfully");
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

        System.out.println("Patient Registered Successfully");
    }

    static void delete(int id) {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.data == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    static void search(int id) {

        Node temp = head;
        int position = 1;

        while (temp != null) {

            if (temp.data == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    static void display() {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
            System.out.println("1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Patient Queue");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    insertBeginning(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    insertEnd(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    delete(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    search(sc.nextInt());
                    break;

                case 5:
                    display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again");
            }
        }
    }
}