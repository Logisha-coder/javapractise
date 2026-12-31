import java.util.Scanner;
class Node {
    int data;
    Node prev;
    Node next;
    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class doublelinkedlist {
    static Node head = null;
    static Node tail = null;
    static void insertBeginning(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        System.out.println("Inserted Successfully");
    }
    static void insertEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("Inserted Successfully");
    }
    static void search(int data) {
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.data == data) {
                System.out.println("Element Found");
                System.out.println("Position: " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Element Not Found");
    }
    static void forward() {
        if (head == null) {
            System.out.println("List is Empty");
        } else {
            Node temp = head;
            System.out.println("Forward Traversal:");
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }
    static void backward() {
        if (tail == null) {
            System.out.println("List is Empty");
        } else {
            Node temp = tail;
            System.out.println("Backward Traversal:");
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.prev;
            }
            System.out.println("NULL");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Search");
            System.out.println("4. Forward Traversal");
            System.out.println("5. Backward Traversal");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter Data: ");
                insertBeginning(sc.nextInt());
            } else if (choice == 2) {
                System.out.print("Enter Data: ");
                insertEnd(sc.nextInt());
            } else if (choice == 3) {
                System.out.print("Enter Data: ");
                search(sc.nextInt());
            } else if (choice == 4) {
                forward();
            } else if (choice == 5) {
                backward();
            } else if (choice == 6) {
                System.out.println("Thank You!");
                sc.close();
                return;
            } else {
                System.out.println("Invalid Choice! Try Again");
            }
        }
    }
}
  
