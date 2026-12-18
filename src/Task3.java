
import java.util.Scanner;

public class Task3 {
    static int calls = 0;

    static long power1(long a, int n, long m) {
        calls++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * power1(a, n - 1, m)) % m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        int n = sc.nextInt();
        long m = sc.nextLong();

        System.out.println(power1(a, n, m));
        System.out.println("Calls = " + calls);
    }
}

