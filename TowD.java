import java.util.Scanner;

public class TowD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        double a[][] = new double[n][2*n];

        System.out.println("Enter matrix elements:");

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                a[i][j] = sc.nextDouble();
            }
            a[i][i+n] = 1;
        }

        for(int i=0; i<n; i++) {
            if(a[i][i] == 0) {
                System.out.println("Inverse does not exist");
                return;
            }

            double p = a[i][i];

            for(int j=0; j<2*n; j++)
                a[i][j] /= p;

            for(int k=0; k<n; k++) {
                if(k != i) {
                    double f = a[k][i];

                    for(int j=0; j<2*n; j++)
                        a[k][j] -= f * a[i][j];
                }
            }
        }

        System.out.println("Inverse Matrix:");

        for(int i=0; i<n; i++) {
            for(int j=n; j<2*n; j++) {
                System.out.printf("%.2f ", a[i][j]);
            }
            System.out.println();
        }
    }
}