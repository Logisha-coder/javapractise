public calss lcm{
    public static void main(String[] args){
     
     System.out.println("emter a first num:");
       int a =sc.nextInt();
     System.out.println("emter b second num:");
     int b =sc.nextInt();
     math.max(a,b);
     int temp=b;
     b=a%b;
     a=temp;
     int lcm=((a*b)/a);


     
