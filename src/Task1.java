import java.util.Scanner;

public class Task1 {
    public static long sumDigitsBase(long n, int base, int[] calls) {
        calls[0]++;
        if (base < 2) {
            throw new IllegalArgumentException("Base must be >= 2");
        }
        if (n < 0) {
            n = -n;
        }
        if (n < base) {
            return n;
        }
        return (n % base) + sumDigitsBase(n / base, base, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int base = sc.nextInt();

        int[] calls = new int[1];
        long res = sumDigitsBase(n, base, calls);
        System.out.println(res + " (calls: " + calls[0] + ")");
    }
}
