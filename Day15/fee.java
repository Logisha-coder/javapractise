import java.util.Scanner;
class Main {
    static int calculateParkingFee(int hours) {
        if (hours <= 2) return hours * 20;
        else if (hours <= 5) return 40 + (hours - 2) * 15;
        else return 40 + 3 * 15 + (hours - 5) * 10;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours = sc.nextInt();
        System.out.println("Parking Fee: " + calculateParkingFee(hours));
    }
}