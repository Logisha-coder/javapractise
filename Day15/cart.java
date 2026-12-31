import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> prices = new ArrayList<>();
        int total = 0;
        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            prices.add(price);
            total += price;
        }
        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + Collections.max(prices));
        System.out.println("Lowest Price: " + Collections.min(prices));
    }
}