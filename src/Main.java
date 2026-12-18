import java.util.Scanner;

public class Main {
    static int calls = 0;

    static long power2(long a, int n, long m) {
        calls++;

        if (n == 0) {
            return 1 % m;
        }

        long half = power2(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        int n = sc.nextInt();
        long m = sc.nextLong();

        System.out.println(power2(a, n, m));
        System.out.println("Calls = " + calls);
    }
}

