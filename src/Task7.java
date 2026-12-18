import java.util.Scanner;

public class Task7 {
    static int calls = 0;

    static void genStrings(int n, String current, boolean prevWasB) {
        calls++;
        if (n == 0) {
            System.out.print(current + " ");
            return;
        }

        genStrings(n - 1, current + "a", false);
        if (!prevWasB) {
            genStrings(n - 1, current + "b", true);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid n");
            return;
        }

        calls = 0;
        genStrings(n, "", false);
        System.out.println("\nCalls = " + calls);
    }
}
