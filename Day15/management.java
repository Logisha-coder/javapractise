import java.util.Scanner;
class Employee {
    int id;
    String name;
    double basicSalary, bonus;
    void acceptDetails(Scanner sc) {
        id = sc.nextInt();
        sc.nextLine();
        name = sc.nextLine();
        basicSalary = sc.nextDouble();
        bonus = sc.nextDouble();
    }
    double calculateSalary() {
        return basicSalary + bonus;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + (int)basicSalary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateSalary());
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e = new Employee();
        e.acceptDetails(sc);
        e.display();
    }
}