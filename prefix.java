public class prefix{
    public static void main(String[] args) {
        String str = "Water Bag Apple App";
        String[] arr = str.split(" ");
        String result = "";
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            String prefix = arr[i].substring(0, 2);
            for (int j = 0; j < arr.length; j++) {
                if (arr[j].startsWith(prefix)) {
                    count++;
                }
            }
            if (count > max) {
                max = count;
                result = prefix;
            }
        }
        System.out.println(result);
    }
}5
