import java.util.Scanner;
class lock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 6 digit number: ");
        String str = sc.nextLine();
        int sum1 = 0, sum2 = 0;
        if (str.length() == 6 &&
            str.charAt(0) != str.charAt(1) &&
            str.charAt(1) != str.charAt(2) &&
            str.charAt(3) != str.charAt(4) &&
            str.charAt(4) != str.charAt(5)) {
            sum1 = str.charAt(0)-'0' + str.charAt(1)-'0' + str.charAt(2)-'0';
            sum2 = str.charAt(3)-'0' + str.charAt(4)-'0' + str.charAt(5)-'0';
            if (sum1 == sum2)
                System.out.println("Valid Lock");
            else
                System.out.println("Invalid Lock");
             } else {
               System.out.println("Invalid Lock");
            }
    }
}