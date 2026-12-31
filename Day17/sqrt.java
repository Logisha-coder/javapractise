import java.util.Scanner;
public class Sqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int x = sc.nextInt();
        int i = 0;
        while ((long)i * i <= x) {
            i++;
        }
        System.out.println("Square Root: " + (i - 1));
    }
}
