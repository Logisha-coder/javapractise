import java.util.Scanner;
class Student {
    private int rollNumber;
    private String name;
    private int marks;
    void setDetails(int roll, String studentName, int studentMarks) {
        rollNumber = roll;
        name = studentName;
        setMarks(studentMarks);
    }
    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100)
            this.marks = marks;
    }
    int getMarks() {
        return marks;
    }
    void display() {
        String grade;
        if (marks >= 90) grade = "A";
        else if (marks >= 75) grade = "B";
        else if (marks >= 60) grade = "C";
        else grade = "Fail";
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();
        Student s = new Student();
        s.setDetails(roll, name, marks);
        s.display();
    }
}
