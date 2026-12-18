public class Main {
    public static void main(String[] args) {

        int a[] = {3, 0, 2, 0, 4};

        int sum = 0;

        for (int i = 0; i < a.length; i++) {

            int left = a[i];
            int right = a[i];

            for (int j = 0; j <= i; j++) {
                if (a[j] > left) {
                    left = a[j];
                }
            }

            for (int j = i; j < a.length; j++) {
                if (a[j] > right) {
                    right = a[j];
                }
            }

            int min = Math.min(left, right);

            sum = sum + (min - a[i]);
        }

        System.out.println("Rain Water = " + sum);
    }
}

           