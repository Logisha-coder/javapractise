import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        boolean premium = sc.nextBoolean();
        int discount;
        if (amount < 1000) discount = 0;
        else if (amount < 5000) discount = 10;
        else if (amount < 10000) discount = 20;
        else discount = 30;
        double finalAmount = amount - amount * discount / 100;
        int premiumDiscount = premium ? 5 : 0;
        finalAmount = finalAmount - finalAmount * premiumDiscount / 100;
        System.out.println("Purchase Amount: " + (int)amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Premium Discount: " + premiumDiscount + "%");
        System.out.println("Final Amount: " + (int)finalAmount);
    }
}