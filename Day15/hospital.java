import java.util.Scanner;
import java.util.ArrayList;
class Patient {
    private int id, age;
    private String name;
    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    int getId() { return id; }
    int getAge() { return age; }
    String getName() { return name; }
    void setAge(int age) { this.age = age; }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<Patient> patients = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();
            patients.add(new Patient(id, name, age));
        }
        int searchId = sc.nextInt();
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();
        int removeId = sc.nextInt();

        boolean found = false;
        for (Patient p : patients) {
            if (p.getId() == searchId) {
                System.out.println("Patient Found: " + p.getId() + " " + p.getName() + " " + p.getAge());
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Patient Not Found: " + searchId);

        for (Patient p : patients) {
            if (p.getId() == updateId) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                break;
            }
        }

        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == removeId) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        System.out.println("Final Patient List:");
        for (Patient p : patients)
            System.out.println(p.getId() + " " + p.getName() + " " + p.getAge());
    }
}