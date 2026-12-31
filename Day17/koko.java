class koko {
    public static void main(String[] args) {
        int piles[] = {3, 6, 7, 11};
        int h = 8;
        int max = 0;
        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }
        int low = 1;
        int high = max;
        int ans = max;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hours = 0;
            for (int i = 0; i < piles.length; i++) {
                hours += (piles[i] + (long)mid - 1) / mid;
            }
            if (hours <= h) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        System.out.println(ans);
    }
}
