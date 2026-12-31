import java.util.Scanner;
class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Password");
        String str = sc.nextLine();
        if(str.matches(".*[A-Z].*") &&
           str.matches(".*[a-z].*") &&
           str.matches(".*[0-9].*")) {
            System.out.println("Strong Password");
        }
        else {
            System.out.println("Weak Password");
        }
    }
}

