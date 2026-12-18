
import java.util.*;
public class sum{
static int fact(int n) {
        if(n <= 1) return 1;
        return n * fact(n-1);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(), temp = num;
        int sum = 0, rev = 0, count = 0, arm = 0;
        while(temp > 0) {
            int d = temp % 10;
            sum += d;
            rev = rev * 10 + d;
            arm += d * d * d;
            count++;
            temp /= 10;
        }
        System.out.println("Original: " + num);
        System.out.println("Sum: " + sum);
        System.out.println("Reverse: " + rev);
        System.out.println("Count: " + count);
        System.out.println("Palindrome: " + (num == rev ? "Yes" : "No"));
        System.out.println("Armstrong: " + (num == arm ? "Yes" : "No"));
        int flag = 0;
        if(num <= 1) flag = 1;
         for(int i = 2; i <= num/2; i++) {


            if(num % i == 0) {


                flag = 1;


                break;
            }
        }

        System.out.println("Prime: " + (flag == 0 ? "Yes" : "No"));
        System.out.println("Factorial: " + fact(sum));
    }
}
