import java.util.Scanner;
public calss factorial{
    public static void main(String[] args){
        System.out.println("Enter a Number:");
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("Factorial of "+a+" is:"+factorial(a));
        sc.close();
    }
    public static int factorial(int n){
        if (n==0||n==1){
            return 1;
        }
        return n* factorial(n-1);
        
        }
    }
    
