
import java.util.Scanner;
class Palindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String username = email.substring(0, email.indexOf("@"));

        System.out.println("Username: " + username);
    }
}
