import java.util.Scanner;

class editor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        str = str.trim();

        int pos = str.lastIndexOf(' ');

        if (pos != -1) {
            str = str.substring(0, pos);
        } else {
            str = "";
        }

        System.out.println("After removing last word:");
        System.out.println(str);
    }
}

