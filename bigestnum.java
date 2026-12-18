import java.util.Scanner;
public class bigestnum{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
System.out.print ("Enter a num:");
int a=sc.nextInt();
System.out.print ("Enter a :");
int b=sc.nextInt();
System.out.print ("Enter b :");
int c=sc.nextInt();
System.out.print ("Enter c :");
if(a>b && a>c)
System.out.print (a+"is greater");
else if(b>a && b>c)
     System.out.print (b+"is greater");   
     else
System.out.print (c+"is greater");
        
    }
}